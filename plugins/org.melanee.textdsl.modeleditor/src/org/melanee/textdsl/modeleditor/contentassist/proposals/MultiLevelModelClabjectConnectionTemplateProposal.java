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
import org.melanee.core.models.plm.PLM.Clabject;
import org.melanee.core.models.plm.PLM.Classification;
import org.melanee.core.models.plm.PLM.ClassificationKind;
import org.melanee.core.models.plm.PLM.Connection;
import org.melanee.core.models.plm.PLM.ConnectionEnd;
import org.melanee.core.models.plm.PLM.Element;
import org.melanee.core.models.plm.PLM.PLMFactory;
import org.melanee.core.models.plm.PLM.PLMPackage;
import org.melanee.textdsl.modeleditor.contentassist.MultiLevelDocumentTemplateContext;
import org.melanee.textdsl.modeleditor.editor.MultiLevelModelTextEditor;
import org.melanee.textdsl.modeleditor.editor.util.TextEditorUtil;
import org.melanee.textdsl.models.weaving.M2TWeaving.TextElement;
import org.melanee.textdsl.models.weaving.M2TWeaving.WeavingLink;
import org.melanee.textdsl.models.weaving.M2TWeaving.WeavingModel;

public class MultiLevelModelClabjectConnectionTemplateProposal extends TemplateProposal {

	final private Clabject targetClabject;
	final private Connection typeConnection;
	final private Clabject sourceClabject;
	final private WeavingLink sourceElementWeavingLink;
	final private TextElement sourceTextElement;
	final private MultiLevelModelTextEditor textEditor;

	public MultiLevelModelClabjectConnectionTemplateProposal(Template template, TemplateContext context, IRegion region, Image image, int relevance, Clabject targetClabject, Connection typeConnection,
			Clabject sourceClabject, WeavingLink sourceElementWeavingLink, TextElement sourceTextElement, MultiLevelModelTextEditor textEditor) {
		super(template, context, region, image, relevance);

		Assert.isNotNull(targetClabject);
		Assert.isNotNull(sourceClabject);
		Assert.isNotNull(typeConnection);
		Assert.isNotNull(sourceElementWeavingLink);
		Assert.isNotNull(sourceTextElement);
		Assert.isNotNull(textEditor);

		this.targetClabject = targetClabject;
		this.typeConnection = typeConnection;
		this.sourceClabject = sourceClabject;
		this.sourceElementWeavingLink = sourceElementWeavingLink;
		this.sourceTextElement = sourceTextElement;
		this.textEditor = textEditor;
	}

	/**
	 * This method instantiates the created clabject, the connection it is
	 * connected through with its editedClabject and the inserts the text
	 * template into the graphical LML editor.
	 */
	@Override
	public void apply(ITextViewer viewer, char trigger, int stateMask, int offset) {

		TransactionalEditingDomain domain = TransactionUtil.getEditingDomain(sourceClabject);
		CompoundCommand cCmd = new CompoundCommand();

		ConnectionEnd sourceConnectionEndType = null;
		ConnectionEnd targetConnectionEndType = null;
		for (ConnectionEnd p : typeConnection.getConnectionEnd())
			if (targetClabject.getClassificationTreeAsInstance().contains(p.getDestination()))
				targetConnectionEndType = p;
			else if (sourceClabject.getClassificationTreeAsInstance().contains(p.getDestination()))
				sourceConnectionEndType = p;

		//Create new connection
		Connection instanceConnection = PLMFactory.eINSTANCE.createConnection();
		PLMFactory.eINSTANCE.configureClabject(typeConnection, instanceConnection);
		Command addConnectionCommand = AddCommand.create(domain, sourceClabject.eContainer(), PLMPackage.eINSTANCE.getClabject_Content(), instanceConnection);
		cCmd.append(addConnectionCommand);
		
		// Create new classification for the instance connection
		Classification instanceConnectionClassification = PLMFactory.eINSTANCE.createClassification();
		instanceConnectionClassification.setType(typeConnection);
		instanceConnectionClassification.setInstance(instanceConnection);
		instanceConnectionClassification.setKind(ClassificationKind.INSTANTIATION);
		Command addinstancteConnectionClassificationCommand = AddCommand.create(domain, sourceClabject.getLevel(), PLMPackage.eINSTANCE.getLevel_Content(), instanceConnectionClassification);
		cCmd.append(addinstancteConnectionClassificationCommand);
		
		//create source connection end
		ConnectionEnd editedClabjectConnectionEnd = PLMFactory.eINSTANCE.createConnectionEnd();
		editedClabjectConnectionEnd.setMoniker(sourceConnectionEndType.getMoniker());
		editedClabjectConnectionEnd.setLower(sourceConnectionEndType.getLower());
		editedClabjectConnectionEnd.setUpper(sourceConnectionEndType.getUpper());
		editedClabjectConnectionEnd.setNavigable(sourceConnectionEndType.isNavigable());
		editedClabjectConnectionEnd.setKind(sourceConnectionEndType.getKind());
		editedClabjectConnectionEnd.setType(sourceConnectionEndType);
		editedClabjectConnectionEnd.setDestination(sourceClabject);
		instanceConnection.getConnectionEnd().add(editedClabjectConnectionEnd);
		//Create target connection end
		ConnectionEnd instanceConnectionEnd = PLMFactory.eINSTANCE.createConnectionEnd();
		instanceConnectionEnd.setDestination(targetClabject);
		instanceConnectionEnd.setMoniker(targetConnectionEndType.getMoniker());
		instanceConnectionEnd.setLower(targetConnectionEndType.getLower());
		instanceConnectionEnd.setUpper(targetConnectionEndType.getUpper());
		instanceConnectionEnd.setNavigable(targetConnectionEndType.isNavigable());
		instanceConnectionEnd.setKind(targetConnectionEndType.getKind());
		instanceConnectionEnd.setType(targetConnectionEndType);
		instanceConnection.getConnectionEnd().add(instanceConnectionEnd);
		
		textEditor.setProcessTextChanged(false);
		domain.getCommandStack().execute(cCmd);
		textEditor.setProcessTextChanged(true);
	
		String notation = TextEditorUtil.getNotationForModelElementToBeCreated(sourceClabject, (Element)sourceClabject.eContainer());
		WeavingModel weavingModel = (WeavingModel)EcoreUtil.getRootContainer(sourceTextElement);

		WeavingLink containerWeavingLink = (WeavingLink)sourceElementWeavingLink.eContainer();
		WeavingLink instanceLink = TextEditorUtil.createModelElementWeavingLinkAfter(instanceConnection, sourceElementWeavingLink, containerWeavingLink);
		int instanceLinkIndex = containerWeavingLink.getChildren().indexOf(instanceLink);
		
		String text = "";
		
		//The link was appended as last connection link
		if(containerWeavingLink.getChildren().size() - 1 > instanceLinkIndex
				&& (
						!(containerWeavingLink.getChildren().get(instanceLinkIndex + 1 ) instanceof WeavingLink)
							|| !(containerWeavingLink.getChildren().get(instanceLinkIndex + 1 ) instanceof WeavingLink
								&& ((WeavingLink)containerWeavingLink.getChildren().get(instanceLinkIndex + 1 )).getModelElement() instanceof Connection)
					)
			){
			String comma = ",";
			TextEditorUtil.createWeavingLink(weavingModel, instanceConnection, comma, sourceClabject);
			text += comma;
		}
				
		String clabjectName = targetClabject.represent();
		TextEditorUtil.createWeavingLink(weavingModel, instanceConnection, clabjectName, sourceClabject);
		text += clabjectName;
		
		//The weaving link was added before another connection 
		if(containerWeavingLink.getChildren().size() - 1 > instanceLinkIndex
				&& containerWeavingLink.getChildren().get(instanceLinkIndex + 1 ) instanceof WeavingLink
				&& ((WeavingLink)containerWeavingLink.getChildren().get(instanceLinkIndex + 1 )).getModelElement() instanceof Connection){
			String comma = ",";
			TextEditorUtil.createWeavingLink(weavingModel, instanceConnection, comma, sourceClabject);
			text += comma;
		}
	
		TextEditorUtil.calculateWeavingModelOffsets(weavingModel.getLinks().get(0), 0);
		
		getTemplate().setPattern(String.format(text));
		
		//In case of adding before a line break the offset must be corrected as otherwise the line break
		//is replaced by the apply method
		((MultiLevelDocumentTemplateContext)getContext()).setCompletionOffset(instanceLink.calculateOffset());
		super.apply(viewer, trigger, stateMask, instanceLink.calculateOffset());
		
		viewer.invalidateTextPresentation();

		// This is done for debug reasons to serialize the model on harddisk for viewing it.
		try {
			weavingModel.eResource().save(Collections.EMPTY_MAP);
		} catch (IOException e) {
			e.printStackTrace();
		}
	}
}