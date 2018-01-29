/*******************************************************************************
 * Copyright (c) 2012, 2013 University of Mannheim: Chair for Software Engineering
 * All rights reserved. This program and the accompanying materials
 * are made available under the terms of the Eclipse Public License v1.0
 * which accompanies this distribution, and is available at
 * http://www.eclipse.org/legal/epl-v10.html
 *
 * Contributors:
 *    Ralph Gerbig - initial API and implementation and initial documentation
 *******************************************************************************/
package org.melanee.textdsl.modeleditor.contentassist.proposals;

import java.io.IOException;
import java.util.Collections;

import org.eclipse.core.runtime.Assert;
import org.eclipse.emf.common.command.Command;
import org.eclipse.emf.common.command.CompoundCommand;
import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.EObject;
import org.eclipse.emf.ecore.util.EcoreUtil;
import org.eclipse.emf.edit.command.AddCommand;
import org.eclipse.emf.transaction.TransactionalEditingDomain;
import org.eclipse.emf.transaction.util.TransactionUtil;
import org.eclipse.jface.text.IRegion;
import org.eclipse.jface.text.ITextViewer;
import org.eclipse.jface.text.templates.Template;
import org.eclipse.jface.text.templates.TemplateContext;
import org.eclipse.jface.text.templates.TemplateProposal;
import org.eclipse.swt.graphics.Image;
import org.melanee.core.models.plm.PLM.Attribute;
import org.melanee.core.models.plm.PLM.Clabject;
import org.melanee.core.models.plm.PLM.Classification;
import org.melanee.core.models.plm.PLM.ClassificationKind;
import org.melanee.core.models.plm.PLM.Connection;
import org.melanee.core.models.plm.PLM.ConnectionEnd;
import org.melanee.core.models.plm.PLM.Element;
import org.melanee.core.models.plm.PLM.Entity;
import org.melanee.core.models.plm.PLM.Feature;
import org.melanee.core.models.plm.PLM.Inheritance;
import org.melanee.core.models.plm.PLM.Level;
import org.melanee.core.models.plm.PLM.Method;
import org.melanee.core.models.plm.PLM.OwnedElement;
import org.melanee.core.models.plm.PLM.PLMFactory;
import org.melanee.core.models.plm.PLM.PLMPackage;
import org.melanee.core.models.plm.PLM.Subtype;
import org.melanee.core.models.plm.PLM.Supertype;
import org.melanee.core.workbench.interfaces.IVisualizationServiceBase;
import org.melanee.textdsl.modeleditor.contentassist.MultiLevelDocumentTemplateContext;
import org.melanee.textdsl.modeleditor.editor.MultiLevelModelTextEditor;
import org.melanee.textdsl.modeleditor.editor.util.ModelElementCreationResult;
import org.melanee.textdsl.modeleditor.editor.util.TextEditorUtil;
import org.melanee.textdsl.modeleditor.textualdslmodelinterpreter.TextualDSLModelInterpreter;
import org.melanee.textdsl.models.weaving.M2TWeaving.TextElement;
import org.melanee.textdsl.models.weaving.M2TWeaving.WeavingLink;
import org.melanee.textdsl.models.weaving.M2TWeaving.WeavingModel;

public class MultiLevelModelLinguisticInstantiationTemplateProposal extends TemplateProposal {

	final private EClass type;
	final private Clabject editedClabject;
	final private WeavingLink editedElementWeavingLink;
	final private TextElement editedTextElement;
	final private MultiLevelModelTextEditor textEditor;

	public MultiLevelModelLinguisticInstantiationTemplateProposal(Template template, TemplateContext context, IRegion region, Image image, int relevance, EClass type,
			Clabject editedClabject, WeavingLink editedElementWeavingLink, TextElement editedTextElement, MultiLevelModelTextEditor textEditor) {
		super(template, context, region, image, relevance);

		Assert.isNotNull(type);
		Assert.isNotNull(editedClabject);
		Assert.isNotNull(editedElementWeavingLink);
		Assert.isNotNull(editedTextElement);
		Assert.isNotNull(textEditor);

		this.type = type;
		this.editedClabject = editedClabject;
		this.editedElementWeavingLink = editedElementWeavingLink;
		this.editedTextElement = editedTextElement;
		this.textEditor = textEditor;
	}

	/**
	 * This method instantiates the created clabject, the connection it is
	 * connected through with its editedClabject and the inserts the text
	 * template into the graphical LML editor.
	 */
	@Override
	public void apply(ITextViewer viewer, char trigger, int stateMask, int offset) {

		TransactionalEditingDomain domain = TransactionUtil.getEditingDomain(editedClabject);
		CompoundCommand cCmd = new CompoundCommand();


		Element instanceClabject = createEObjectFromType(type);
		Command addInstanceClabjectCommand = null;
		
		if(instanceClabject instanceof OwnedElement)
			// Add the clabject to its owner depending on the type containment and
			// ownership
			addInstanceClabjectCommand = AddCommand.create(domain, editedClabject, PLMPackage.eINSTANCE.getClabject_Content(), instanceClabject);
		else if (instanceClabject instanceof Feature)
			// Add the clabject to its owner depending on the type containment and
			// ownership
			addInstanceClabjectCommand = AddCommand.create(domain, editedClabject, PLMPackage.eINSTANCE.getClabject_Feature(), instanceClabject);
		
		cCmd.append(addInstanceClabjectCommand);
		
		textEditor.setProcessTextChanged(false);
		domain.getCommandStack().execute(cCmd);
		textEditor.setProcessTextChanged(true);

		// throw into texteditorutil operation
		String notation = IVisualizationServiceBase.NOTATION_LML;
		WeavingModel weavingModel = (WeavingModel)EcoreUtil.getRootContainer(editedTextElement);
		ModelElementCreationResult creationResult = TextEditorUtil.createModelElementInEditor(weavingModel, notation, editedClabject, editedElementWeavingLink, instanceClabject, editedTextElement);
		
		getTemplate().setPattern(String.format(creationResult.getText()));
		
		//In case of adding before a line break the offset must be corrected as otherwise the line break
		//is replaced by the apply method
		((MultiLevelDocumentTemplateContext)getContext()).setCompletionOffset(creationResult.getWeavingLink().calculateOffset());
		super.apply(viewer, trigger, stateMask, creationResult.getWeavingLink().calculateOffset());
		
		viewer.invalidateTextPresentation();

		// This is done for debug reasons to serialize the model on harddisk for viewing it.
		try {
			weavingModel.eResource().save(Collections.EMPTY_MAP);
		} catch (IOException e) {
			e.printStackTrace();
		}
	}
	
	private Element createEObjectFromType(EClass type){
		
		//For all connected clabjects
		Clabject connectedClabject = findFirstEntityInContainer(editedClabject) != null ? findFirstEntityInContainer(editedClabject) : null;
		
		switch (type.getClassifierID()) {
		case PLMPackage.ENTITY:
			Entity instanceEntity = PLMFactory.eINSTANCE.createEntityWithLMLVisualizer();
			instanceEntity.setName("Instance of " + type.getName());
			instanceEntity.setPotency(1);
			return instanceEntity;
		case PLMPackage.CONNECTION:
			Connection instanceConnection = PLMFactory.eINSTANCE.createConnectionWithLMLVisualizer();
			instanceConnection.setName("Instance of " + type.getName());
			instanceConnection.setPotency(1);
			
			ConnectionEnd end1 = PLMFactory.eINSTANCE.createConnectionEnd();
			end1.setDestination(connectedClabject);
			end1.setUpper(-1);
			end1.setLower(0);
			instanceConnection.getConnectionEnd().add(end1);
			
			ConnectionEnd end2 = PLMFactory.eINSTANCE.createConnectionEnd();
			end2.setDestination(connectedClabject);
			end1.setUpper(-1);
			end2.setLower(0);
			instanceConnection.getConnectionEnd().add(end2);
			
			return instanceConnection;
		case PLMPackage.INHERITANCE:
			Inheritance instanceInheritance = PLMFactory.eINSTANCE.createInheritance();
			instanceInheritance.setName("Instance of " + type.getName());
			
			Supertype sup = PLMFactory.eINSTANCE.createSupertype();
			sup.setSupertype(connectedClabject);
			sup.setInheritance(instanceInheritance);
			
			Subtype sub = PLMFactory.eINSTANCE.createSubtype();
			sub.setSubtype(connectedClabject);
			sub.setInheritance(instanceInheritance);
			
			return instanceInheritance;
		case PLMPackage.ATTRIBUTE:
			Attribute instanceAttribute = PLMFactory.eINSTANCE.createAttributeWithLMLVisualizer();
			instanceAttribute.setName(type.getName());
			instanceAttribute.setDurability(editedClabject.getPotency());
			instanceAttribute.setMutability(editedClabject.getPotency());
			
			return instanceAttribute;
		case PLMPackage.METHOD:
			Method instanceMethod = PLMFactory.eINSTANCE.createMethodWithLMLVisualizer();
			instanceMethod.setName(type.getName());
			instanceMethod.setDurability(editedClabject.getPotency());
			
			return instanceMethod;
		default:
			return (Element)PLMFactory.eINSTANCE.create(type);
		}
	}
	
	private Clabject findFirstEntityInContainer(Clabject container){
		Clabject result = null;
		
		for(OwnedElement o : container.getContent())
			if(o instanceof Entity)
				return (Clabject)o;
		
		return result;
		
	}
}