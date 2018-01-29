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
import org.melanee.core.models.plm.PLM.Entity;
import org.melanee.core.models.plm.PLM.Level;
import org.melanee.core.models.plm.PLM.PLMFactory;
import org.melanee.core.models.plm.PLM.PLMPackage;
import org.melanee.textdsl.modeleditor.contentassist.MultiLevelDocumentTemplateContext;
import org.melanee.textdsl.modeleditor.editor.MultiLevelModelTextEditor;
import org.melanee.textdsl.modeleditor.editor.util.ModelElementCreationResult;
import org.melanee.textdsl.modeleditor.editor.util.TextEditorUtil;
import org.melanee.textdsl.modeleditor.textualdslmodelinterpreter.TextualDSLModelInterpreter;
import org.melanee.textdsl.models.weaving.M2TWeaving.TextElement;
import org.melanee.textdsl.models.weaving.M2TWeaving.WeavingLink;
import org.melanee.textdsl.models.weaving.M2TWeaving.WeavingModel;

public class MultiLevelModelClabjectInstantiationTemplateProposal extends TemplateProposal {

	final private Clabject type;
	final private Connection typeConnection;
	final private Clabject editedClabject;
	final private WeavingLink editedElementWeavingLink;
	final private TextElement editedTextElement;
	final private MultiLevelModelTextEditor textEditor;

	public MultiLevelModelClabjectInstantiationTemplateProposal(Template template, TemplateContext context, IRegion region, Image image, int relevance, Clabject type, Connection typeConnection,
			Clabject editedClabject, WeavingLink editedElementWeavingLink, TextElement editedTextElement, MultiLevelModelTextEditor textEditor) {
		super(template, context, region, image, relevance);

		Assert.isNotNull(type);
		Assert.isNotNull(editedClabject);
		Assert.isNotNull(typeConnection);
		Assert.isNotNull(editedElementWeavingLink);
		Assert.isNotNull(editedTextElement);
		Assert.isNotNull(textEditor);

		this.type = type;
		this.typeConnection = typeConnection;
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

		TransactionalEditingDomain domain = TransactionUtil.getEditingDomain(type);
		CompoundCommand cCmd = new CompoundCommand();

		// Create and setup multi-level model element
		Entity instanceClabject = PLMFactory.eINSTANCE.createEntity();
		if (type.eContainer() instanceof Level
				&& (type.getAggregates().size() == 0 || type.getComposite() == null))
			PLMFactory.eINSTANCE.configureClabject(type, instanceClabject, true);
		else if (type.eContainer() instanceof Clabject
				&& (type.getAggregates().size() == 0 || type.getComposite() == null))
			PLMFactory.eINSTANCE.configureClabject(type, instanceClabject, null, true);

		// Add the clabject to its owner depending on the type containment and
		// ownership
		instanceClabject.setName("Instance of " + type.represent());
		Command addInstanceClabjectCommand = AddCommand.create(domain, editedClabject, PLMPackage.eINSTANCE.getClabject_Content(), instanceClabject);

		cCmd.append(addInstanceClabjectCommand);
		
		// Create new classification for the instance clabject
		Classification instanceClabjectClassification = PLMFactory.eINSTANCE.createClassification();
		instanceClabjectClassification.setType(type);
		instanceClabjectClassification.setInstance(instanceClabject);
		instanceClabjectClassification.setKind(ClassificationKind.INSTANTIATION);
		
		Command addinstanceClabjectClassificationCommand = AddCommand.create(domain, editedClabject.getLevel(), PLMPackage.eINSTANCE.getLevel_Content(), instanceClabjectClassification);
		cCmd.append(addinstanceClabjectClassificationCommand);

		// Create and setup new connection if no containment is involved
		if (type.eContainer() instanceof Level
				&& (type.getAggregates().size() == 0 || type.getComposite() == null)) {
			ConnectionEnd sourceTypeConnectionEnd = null;
			ConnectionEnd targetTypeConnectionEnd = null;
			for (ConnectionEnd p : typeConnection.getConnectionEnd())
				if (p.getDestination() == type
						|| type.getSupertypes().contains(p.getDestination()))
					targetTypeConnectionEnd = p;
				else
					sourceTypeConnectionEnd = p;

			Connection instanceConnection = PLMFactory.eINSTANCE.createConnection();
			PLMFactory.eINSTANCE.configureClabject(typeConnection, instanceConnection);
			ConnectionEnd editedClabjectConnectionEnd = PLMFactory.eINSTANCE.createConnectionEnd();
			editedClabjectConnectionEnd.setMoniker(sourceTypeConnectionEnd.getMoniker());
			editedClabjectConnectionEnd.setLower(sourceTypeConnectionEnd.getLower());
			editedClabjectConnectionEnd.setUpper(sourceTypeConnectionEnd.getUpper());
			editedClabjectConnectionEnd.setNavigable(sourceTypeConnectionEnd.isNavigable());
			editedClabjectConnectionEnd.setKind(sourceTypeConnectionEnd.getKind());
			editedClabjectConnectionEnd.setType(sourceTypeConnectionEnd);
			editedClabjectConnectionEnd.setDestination(editedClabject);
			instanceConnection.getConnectionEnd().add(editedClabjectConnectionEnd);
			ConnectionEnd instanceConnectionEnd = PLMFactory.eINSTANCE.createConnectionEnd();
			instanceConnectionEnd.setDestination(instanceClabject);
			instanceConnectionEnd.setMoniker(targetTypeConnectionEnd.getMoniker());
			instanceConnectionEnd.setLower(targetTypeConnectionEnd.getLower());
			instanceConnectionEnd.setUpper(targetTypeConnectionEnd.getUpper());
			instanceConnectionEnd.setNavigable(targetTypeConnectionEnd.isNavigable());
			instanceConnectionEnd.setKind(targetTypeConnectionEnd.getKind());
			instanceConnectionEnd.setType(targetTypeConnectionEnd);
			instanceConnection.getConnectionEnd().add(instanceConnectionEnd);
			Command addConnectionCommand = AddCommand.create(domain, editedClabject, PLMPackage.eINSTANCE.getClabject_Content(), instanceConnection);
			cCmd.append(addConnectionCommand);

			// Create new classification for the instance connection
			Classification instanceConnectionClassification = PLMFactory.eINSTANCE.createClassification();
			instanceConnectionClassification.setType(typeConnection);
			instanceConnectionClassification.setInstance(instanceConnection);
			instanceConnectionClassification.setKind(ClassificationKind.INSTANTIATION);
			Command addinstancteConnectionClassificationCommand = AddCommand.create(domain, editedClabject.getLevel(), PLMPackage.eINSTANCE.getLevel_Content(), instanceConnectionClassification);
			cCmd.append(addinstancteConnectionClassificationCommand);
		}

		textEditor.setProcessTextChanged(false);
		domain.getCommandStack().execute(cCmd);
		textEditor.setProcessTextChanged(true);

		String notation = TextEditorUtil.getNotationForModelElementToBeCreated(instanceClabject, editedClabject);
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
}