/*******************************************************************************
 * Copyright (c) 2013 University of Mannheim: Chair for Software Engineering
 * All rights reserved. This program and the accompanying materials
 * are made available under the terms of the Eclipse Public License v1.0
 * which accompanies this distribution, and is available at
 * http://www.eclipse.org/legal/epl-v10.html
 *
 * Contributors:
 *    Ralph Gerbig - initial API and implementation and initial documentation
 *******************************************************************************/ 
package org.melanee.textdsl.modeleditor.editorsynchronization;

import java.util.List;

import org.eclipse.emf.common.command.Command;
import org.eclipse.emf.common.command.CompoundCommand;
import org.eclipse.emf.common.notify.Notification;
import org.eclipse.emf.ecore.EObject;
import org.eclipse.emf.ecore.EStructuralFeature;
import org.eclipse.emf.edit.command.SetCommand;
import org.eclipse.emf.edit.domain.EditingDomain;
import org.eclipse.emf.transaction.NotificationFilter;
import org.eclipse.emf.transaction.ResourceSetChangeEvent;
import org.eclipse.emf.transaction.ResourceSetListener;
import org.eclipse.emf.transaction.RollbackException;
import org.eclipse.emf.transaction.util.TransactionUtil;
import org.eclipse.jface.text.BadLocationException;
import org.eclipse.jface.text.IDocument;
import org.melanee.core.dsl.service.visualizationsearchalgorithm.AspectAwareVisualizationSearchAlgorithm;
import org.melanee.core.models.plm.PLM.Attribute;
import org.melanee.core.models.plm.PLM.Clabject;
import org.melanee.core.models.plm.PLM.Element;
import org.melanee.core.models.plm.PLM.Feature;
import org.melanee.core.models.plm.PLM.PLMPackage;
import org.melanee.core.workbench.interfaces.IVisualizationServiceBase;
import org.melanee.textdsl.modeleditor.editor.MultiLevelModelTextEditor;
import org.melanee.textdsl.modeleditor.editor.util.ModelElementCreationResult;
import org.melanee.textdsl.modeleditor.editor.util.TextEditorUtil;
import org.melanee.textdsl.modeleditor.textualdslmodelinterpreter.TextualDSLModelInterpreter;
import org.melanee.textdsl.models.weaving.M2TWeaving.ExpressionWeavingLink;
import org.melanee.textdsl.models.weaving.M2TWeaving.TextElement;
import org.melanee.textdsl.models.weaving.M2TWeaving.TraitWeavingLink;
import org.melanee.textdsl.models.weaving.M2TWeaving.WeavingLink;
import org.melanee.textdsl.models.weaving.M2TWeaving.WeavingModel;
import org.melanee.textdsl.models.weaving.M2TWeaving.WeavingModelContent;

/**
 * 
 * This class is responsible for syncing changes made in the multi-level model
 * with the text view.
 * 
 */
public class ModelToTextSynchronizer implements ResourceSetListener {

	final private WeavingModel weavingModel;
	final private MultiLevelModelTextEditor textEditor;
	final private IDocument document;
	
	public ModelToTextSynchronizer(WeavingModel weavingModel, MultiLevelModelTextEditor textEditor, IDocument document) {
		this.weavingModel = weavingModel;
		this.textEditor = textEditor;
		this.document = document;
	}
	
	@Override
	public NotificationFilter getFilter() {
		return null;
	}

	@Override
	public Command transactionAboutToCommit(ResourceSetChangeEvent event)
			throws RollbackException {
		
		for(Notification n : event.getNotifications()){
			if(n.getFeature() instanceof EStructuralFeature
					&& n.getFeature() == PLMPackage.eINSTANCE.getClabject_Content()){
				Element newElement = (Element)n.getNewValue();
				
				//Attributes of clabjects have to be initialized to work in the
				//textual editor
				if(newElement instanceof Clabject){
					CompoundCommand compoundCommand = new CompoundCommand("Setup Values for text editor");
					EditingDomain domain = TransactionUtil.getEditingDomain(newElement);
					for(Feature f : ((Clabject) newElement).getFeature())
						if(f instanceof Attribute
								&& ((Attribute) f).getValue() == null)
							if("String".equals(((Attribute)f).getDatatype()))
								compoundCommand.append(SetCommand.create(domain, f, PLMPackage.eINSTANCE.getAttribute_Value(), f.getName()));
							else if("Boolean".equals(((Attribute)f).getDatatype()))
								compoundCommand.append(SetCommand.create(domain, f, PLMPackage.eINSTANCE.getAttribute_Value(), "true"));
							else if(((Attribute)f).getDatatype() == null || ((Attribute)f).getDatatype().length() == 0)
								compoundCommand.append(SetCommand.create(domain, f, PLMPackage.eINSTANCE.getAttribute_Value(), f.getName()));
							//Very likely one of the numeric data types
							else
								compoundCommand.append(SetCommand.create(domain, f, PLMPackage.eINSTANCE.getAttribute_Value(), 0));
					return compoundCommand;
				}
			}
		}
		return null;
	}

	@Override
	public void resourceSetChanged(ResourceSetChangeEvent event) {
		//Changes made by the texteditor for example shall not be processed here
		if (! textEditor.getProcessTextChanged()){
			return;
		}
		
		for (Notification n : event.getNotifications())
			
			//TODO: It could be easier to reinvoke the textual model interpreter on the container
			//once partial updating of the text is available
			if(n.getFeature() instanceof EStructuralFeature
					&& n.getFeature() == PLMPackage.eINSTANCE.getClabject_Content()){
				Clabject editedClabject = (Clabject)n.getNotifier();
				Element newElement = (Element)n.getNewValue();
				
				WeavingLink editedElementWeavingLink = weavingModel.findModelElementWeavingLinkForPLMElement(editedClabject).get(0);
				String notation = AspectAwareVisualizationSearchAlgorithm.searchNotationForElement(newElement, IVisualizationServiceBase.FORMAT_TEXT);
				TextualDSLModelInterpreter modelInterpreter = new TextualDSLModelInterpreter(null, null, null, weavingModel, null, notation);
				
				//First we add it to the model without text so that
				//its children can be added to the weaving model
				WeavingLink containerWeavingLink = weavingModel.findModelElementWeavingLinkForPLMElement(editedClabject).get(0);
				WeavingLink lastContentWeavingLink = findTextElementAfterWhichNewModelElementIsCreated(editedElementWeavingLink);
				
				WeavingLink instanceLink = null;
				
				instanceLink = TextEditorUtil.createModelElementWeavingLinkAfter(newElement, lastContentWeavingLink, containerWeavingLink);
				
				String text = modelInterpreter.getTextualRepresentation(newElement, editedClabject, notation);
				
				TextEditorUtil.calculateWeavingModelOffsets(weavingModel.getLinks().get(0), 0);
				
				try {
					textEditor.setProcessTextChanged(false);
					document.replace(instanceLink.calculateOffset(), 0, String.format(text));
				} catch (BadLocationException e) {
					e.printStackTrace();
				}finally {
					textEditor.setProcessTextChanged(true);
				}
				
				return;
			}
			//This handles an attribute/trait change
			else if (n.getFeature() instanceof EStructuralFeature
					/*&& ((EStructuralFeature)n.getFeature()).getName().equals("value")*/){
				EObject modelElement = (EObject)n.getNotifier();
				EStructuralFeature trait = (EStructuralFeature)n.getFeature();
				
				List<WeavingLink> attributeLinks = weavingModel.findTraitWeavingLinkForPLMElement(modelElement);
				
	//			if (attributeLinks.size() != 1)
	//				return;
				
				for(WeavingLink link : attributeLinks){
					if(link instanceof TraitWeavingLink
							&& ((TraitWeavingLink)link).getTrait() == trait){
						TextElement valueTextElement = (TextElement)link.getChildren().get(0);
						TextEditorUtil.updateWeavingModelAndText(valueTextElement, n.getNewStringValue(), document, textEditor, 0, false);
					}
				}
				
				TextEditorUtil.updateAllExpressions(weavingModel, document, textEditor, 0, false);
				
				return;
			}
		
	}
	
	private WeavingLink findTextElementAfterWhichNewModelElementIsCreated(WeavingLink editedElementWeavingLink) {
		WeavingLink lastWeavingLink = null;
		for(WeavingModelContent l : editedElementWeavingLink.getChildren())
			if (l instanceof WeavingLink
					&& !(l instanceof ExpressionWeavingLink)
					&& !(l instanceof TraitWeavingLink))
				lastWeavingLink = (WeavingLink)l;
		
		return lastWeavingLink;
	}

	@Override
	public boolean isAggregatePrecommitListener() {
		return false;
	}

	@Override
	public boolean isPrecommitOnly() {
		return false;
	}

	@Override
	public boolean isPostcommitOnly() {
		return false;
	}

}
