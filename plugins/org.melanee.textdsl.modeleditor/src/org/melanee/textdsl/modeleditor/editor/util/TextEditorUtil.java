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
package org.melanee.textdsl.modeleditor.editor.util;

import java.util.ArrayList;
import java.util.List;

import org.eclipse.core.runtime.CoreException;
import org.eclipse.emf.common.util.TreeIterator;
import org.eclipse.emf.ecore.EObject;
import org.eclipse.emf.ecore.EStructuralFeature;
import org.eclipse.emf.ecore.util.EcoreUtil;
import org.eclipse.jface.text.BadLocationException;
import org.eclipse.jface.text.IDocument;
import org.melanee.core.dsl.service.visualizationsearchalgorithm.AspectAwareVisualizationSearchAlgorithm;
import org.melanee.core.models.plm.PLM.Attribute;
import org.melanee.core.models.plm.PLM.Clabject;
import org.melanee.core.models.plm.PLM.Element;
import org.melanee.core.models.plm.PLM.Entity;
import org.melanee.core.workbench.ExtensionPointService;
import org.melanee.core.workbench.interfaces.IConstraintLanguageService;
import org.melanee.core.workbench.interfaces.IVisualizationServiceBase;
import org.melanee.textdsl.modeleditor.editor.MultiLevelModelDocument;
import org.melanee.textdsl.modeleditor.editor.MultiLevelModelTextEditor;
import org.melanee.textdsl.modeleditor.textualdslmodelinterpreter.TextualDSLModelInterpreter;
import org.melanee.textdsl.models.weaving.M2TWeaving.ExpressionWeavingLink;
import org.melanee.textdsl.models.weaving.M2TWeaving.M2TWeavingFactory;
import org.melanee.textdsl.models.weaving.M2TWeaving.TextElement;
import org.melanee.textdsl.models.weaving.M2TWeaving.TraitWeavingLink;
import org.melanee.textdsl.models.weaving.M2TWeaving.WeavingLink;
import org.melanee.textdsl.models.weaving.M2TWeaving.WeavingModel;
import org.melanee.textdsl.models.weaving.M2TWeaving.WeavingModelContent;

/**
 * 
 * Shared util classes.
 *
 */
public class TextEditorUtil {
	/**
	 * Recalculates offset and length of TextElements for a weaving model
	 * or a part of a weaving model.
	 *
	 * @param link starting link
	 * @param offset starting offset
	 * 
	 * @return current offset
	 */
	public static int calculateWeavingModelOffsets(WeavingLink link, int offset){
		int currentOffset = offset;
		
		for (WeavingModelContent element : link.getChildren()){
			if (element instanceof TextElement){
				int length = ((TextElement)element).getText().length();
				((TextElement)element).setLength(length);
				((TextElement)element).setOffset(currentOffset);
				currentOffset = currentOffset + length;
			}
			else{
				currentOffset = calculateWeavingModelOffsets((WeavingLink)element, currentOffset);
			}
		}		
		
		return currentOffset;
	}
	
	/**
	 * Creates a weaving link for a literal
	 * 
	 * @param target
	 * @param text
	 * @param parent
	 */
	public static void createWeavingLink(WeavingModel weavingModel, EObject target, String text, EObject parent){
		internalCreateWeavingLink(weavingModel, target, text, parent, null, null, null);
	}
	
	/**
	 * Creates an expression weaving link
	 * 
	 * @param weavingModel the weaving model to which this link is added
	 * @param target the model element on which the expression is executed
	 * @param text the result of the expression evaluation
	 * @param parent the container of the model element on which the expression is executed
	 * @param definitionContext the model element on which the expression is defined
	 */
	public static void createWeavingLink(WeavingModel weavingModel, EObject target, String text,
			EObject parent, Clabject definitionContext, String expression) {
		internalCreateWeavingLink(weavingModel, target, text, parent, null, definitionContext, expression);
	}
	
	/**
	 * Creates a WeavingLink for a trait
	 * 
	 * @param weavingModel
	 * @param target
	 * @param text
	 * @param parent Container of the trait two options:<br />
	 * 			Ontological Attribute -> the entity containing the attribute <br />
	 * 			Linguistic Trait -> the model element containting the trait (<b>target = parent</b>)
	 * @param trait
	 */
	public static void createWeavingLink(WeavingModel weavingModel, EObject target, String text, EObject parent, EStructuralFeature trait){
		internalCreateWeavingLink(weavingModel, target, text, parent, trait, null, null);
	}

	private static void internalCreateWeavingLink(WeavingModel weavingModel, EObject target, String text, EObject parent, EStructuralFeature trait, Clabject definitionContext, String expression){
		
		if(trait != null && definitionContext != null && expression != null)
			throw new IllegalArgumentException("trait == null, definitionContext == null and expression != null is not supported");
		
		boolean isLiteral = trait == null && definitionContext == null && expression == null && text != null;
		boolean isAttribute = trait != null && definitionContext == null && expression == null;
		boolean isExpression = trait == null && definitionContext != null && expression != null;
		
		/**
		 * find parent for literal, attribute, expression
		 */
		List<WeavingLink> parentWeavingLink = null;
		
		//Attributes and expressions are added to the weaving link of their parent
		//an Attribute is added to its clabject
		if (isAttribute || isExpression)
			parentWeavingLink = weavingModel.findModelElementWeavingLinkForPLMElement(parent);
		//Literals are added to their target they visualize it
		else
			parentWeavingLink = weavingModel.findModelElementWeavingLinkForPLMElement(target);
		
		
		//This happens for all weaving links representing model elements and not
		//traits, literals or expressions
		if(parentWeavingLink.size() == 0){
			WeavingLink link = M2TWeavingFactory.eINSTANCE.createWeavingLink();
			link.setModelElement(target);
			
			
			//This is the case for the root model element
			if(parent == null)
				weavingModel.getLinks().add(link);
			//This is the case for all other weaving links serving as a parent
			else{
				parentWeavingLink = weavingModel.findModelElementWeavingLinkForPLMElement(parent);
				parentWeavingLink.get(0).getChildren().add(link);
			}
			
			parentWeavingLink = new ArrayList<WeavingLink>(weavingModel.getLinks());
				
		}
		
		/**
		 * Literal
		 */
		if(isLiteral){
			TextElement literalElement = M2TWeavingFactory.eINSTANCE.createTextElement();
			literalElement.setText(String.format(text));
			parentWeavingLink.get(0).getChildren().add(literalElement);
		}
			
		/**
		 * Attribute
		 */
		if(isAttribute){
			//Create a weaving link pointing to the trait
			TraitWeavingLink traitWeavingLink = M2TWeavingFactory.eINSTANCE.createTraitWeavingLink();
			traitWeavingLink.setTrait(trait);
			traitWeavingLink.setModelElement(target);
			
			//Create a text representing the trait
			TextElement traitTextElement = M2TWeavingFactory.eINSTANCE.createTextElement();
			traitTextElement.setText(String.format(text));
			traitWeavingLink.getChildren().add(traitTextElement);
			
			parentWeavingLink.get(0).getChildren().add(traitWeavingLink);
		}
		/**
		 * Expression
		 */
		if(isExpression){
			//Create a weaving link pointing to the trait
			ExpressionWeavingLink expressionWeavingLink = M2TWeavingFactory.eINSTANCE.createExpressionWeavingLink();
			expressionWeavingLink.setExpression(expression);;
			expressionWeavingLink.setModelElement(target);
			
			//Create a text representing the trait
			TextElement traitTextElement = M2TWeavingFactory.eINSTANCE.createTextElement();
			traitTextElement.setText(String.format(text));
			expressionWeavingLink.getChildren().add(traitTextElement);
			
			parentWeavingLink.get(0).getChildren().add(expressionWeavingLink);
		}
	}
	
	/**
	 * Updates all expressions displayed in the text editor and recalculates the weaving model. This
	 * is called by the synchronizers between model and text
	 * 
	 * @param weavingModel the text underlying weaving model
	 * @param document the edited document
	 * @param textEditor the text editor in which the document is edited
	 * @param caretOffset used for calculating how much the caret has to be 
	 * 			moved after changing a field
	 * @param switchOffLineDiffer when editing in text editor this has to be set to true
	 */
	public static int updateAllExpressions(WeavingModel weavingModel, IDocument document, MultiLevelModelTextEditor textEditor, int caretOffset, boolean switchOffLineDiffer){
		//In case that a constraint before the carret is updated the carret
		//has to be moved by the delta of the new text length
		int additionalOffset = 0;
		
		IConstraintLanguageService constraintLanguageService = null;
		try {
			constraintLanguageService = ExtensionPointService.Instance().getActiveConstraintLanguageService();
		} catch (CoreException e1) {
			e1.printStackTrace();
		}
		
		//If no constraint language service is present nothing is done
		if(constraintLanguageService == null)
			return 0;
		
		TreeIterator<EObject> weavingModelIterator = weavingModel.eAllContents();
		
		while(weavingModelIterator.hasNext()){
			EObject next = weavingModelIterator.next();
			
			if(next instanceof ExpressionWeavingLink){
				ExpressionWeavingLink expressionLink = (ExpressionWeavingLink)next;
				TextElement expressionTextElement = (TextElement)expressionLink.getChildren().get(0);
				
				Object evaluationResult = null;
				try {
					evaluationResult = constraintLanguageService.evaluate(expressionLink.getDefinitionContext(), expressionLink.getModelElement(), expressionLink.getExpression());
				} catch (Exception e) {
					e.printStackTrace();
				}
				
				if(evaluationResult == null)
					continue;
				
				additionalOffset += updateWeavingModelAndText(expressionTextElement, evaluationResult.toString(), document, textEditor, caretOffset, switchOffLineDiffer);
			}
		}
		
		return additionalOffset;
	}
	
	/**
	 * Updates all traits in the text and weaving model.
	 * 
	 * @param weavingModel the weaving model underlying all text
	 * @param document the document containing the text
	 * @param textEditor the text editor in which the text is displayed
	 * @param caretOffset the offset at which the caret is located (needed for offset delta calculation)
	 * @param switchOffLineDiffer needed if called from text editor to prevent failing assertion
	 * @param modelElement the model element of which the trait is changed
	 * @param trait the changed trait
	 * @param newValue the new value to show
	 * @return the offset delta, the offest by which the carret has to be moved after the update operation
	 */
	public static int updateAllTraits(WeavingModel weavingModel, IDocument document, MultiLevelModelTextEditor textEditor, int caretOffset, boolean switchOffLineDiffer, EObject modelElement, EStructuralFeature trait, String newValue){
		//In case that a constraint before the carret is updated the carret
		//has to be moved by the delta of the new text length
		int additionalOffset = 0;
		
		TreeIterator<EObject> weavingModelIterator = weavingModel.eAllContents();
		
		while(weavingModelIterator.hasNext()){
			EObject next = weavingModelIterator.next();
			
			if(next instanceof TraitWeavingLink
					&& ((TraitWeavingLink)next).getTrait() == trait
					&& ((TraitWeavingLink)next).getModelElement() == modelElement){
				additionalOffset += updateWeavingModelAndText((TextElement)((TraitWeavingLink)next).getChildren().get(0), newValue, document, textEditor, caretOffset, switchOffLineDiffer);
			}
		}
		
		return additionalOffset;
	}
	
	/**
	 * Updates the weaving model and text displayed in the editor
	 * 
	 * @param textElement
	 * @param newValue
	 * @param document
	 * @param textEditor
	 */
	public static int updateWeavingModelAndText(TextElement textElement, String newValue, IDocument document, MultiLevelModelTextEditor textEditor, int carretOffset, boolean switchOffLineDiffer){
		int offset = textElement.getOffset();
		int length = textElement.getLength();
		
		//Check if change is already in weaving model -> No action required
		if (textElement.getText().equals(newValue))
			return 0;
		
		//expression placed before current editing positin? move the carret by the value length delta
		int additionalOffset = carretOffset > offset +length ? newValue.length() - textElement.getText().length() : 0;
		
		try {
			textEditor.setProcessTextChanged(false);
			((MultiLevelModelDocument)document).setNoLineDiffer(switchOffLineDiffer);
			document.replace(offset, length, newValue);
			textElement.setOffset(offset);
			textElement.setLength(length);
			textElement.setText(newValue);
			textEditor.setProcessTextChanged(true);
			TextEditorUtil.calculateWeavingModelOffsets(((WeavingModel)EcoreUtil.getRootContainer(textElement)).getLinks().get(0), 0);
		}
		catch (BadLocationException e) {
			e.printStackTrace();
		} 
		
		return additionalOffset;
	}
	
	/**
	 * Gets a notation before a model element is instantiated. This is needed for instantiation.
	 * This is needed to be able to create a default representation of a model element.
	 * 
	 * @param typeClabject the type to instantiate from
	 * @param container the container in which the model element is created
	 * @return the notation for the newly created model element 
	 */
	public static String getNotationForModelElementToBeCreated(Clabject typeClabject, Element container){
		//Notation is searched for the type clabject because notation is inherited from here.
		String result = typeClabject.getVisualizer().get(0).getValueForKey(IVisualizationServiceBase.FORMAT_TEXT);
		
		//if notation is derived then start searching from the container
		if(IVisualizationServiceBase.NOTATION_DERIVED.equals(result))
			result = AspectAwareVisualizationSearchAlgorithm.searchNotationForElement(container, IVisualizationServiceBase.FORMAT_TEXT);
		
		return result;
	}
	
	/**
	 * Places a new weaving link after a specified weaving link
	 * in a container
	 * 
	 * @param instanceClabject clabject to create weaving link for
	 * @param weavingLink weaving link after which the new link is created
	 * @param containertWeavingLink container in which the new weaving link is created
	 * 
	 * @return the created weaving link
	 */
	public static WeavingLink createModelElementWeavingLinkAfter(Element instanceClabject, WeavingModelContent weavingLink, WeavingLink containertWeavingLink) {
		int editedTextElementIndex = containertWeavingLink.getChildren().indexOf(weavingLink) + 1;
		return createModelElementWeavingLinkAt(instanceClabject, editedTextElementIndex, containertWeavingLink);
	}
	
	public static WeavingLink createModelElementWeavingLinkAtEnd(Element instanceClabject, WeavingLink containertWeavingLink){
		return createModelElementWeavingLinkAt(instanceClabject, containertWeavingLink.getChildren().size(), containertWeavingLink);
	}
	
	private static WeavingLink createModelElementWeavingLinkAt(Element instanceClabject, int elementIndex, WeavingLink containertWeavingLink){
		WeavingLink instanceWeavingLink = M2TWeavingFactory.eINSTANCE.createWeavingLink();
		instanceWeavingLink.setModelElement(instanceClabject);
		containertWeavingLink.getChildren().add(elementIndex, instanceWeavingLink);
		return instanceWeavingLink;
	}
	
	/**
	 * Creates text and adds a weaving link to the weaving model for a given new model element.
	 * 
	 * @param weavingModel the weaving model
	 * @param notation the notation
	 * @param editedClabject the edited clabject
	 * @param editedElementWeavingLink the edited clabject's weaving link
	 * @param newElement the new model element
	 * @param editedTextElement the edited text element
	 * @return the text and corresponding weaving link for the new model element
	 */
	public static ModelElementCreationResult createModelElementInEditor(WeavingModel weavingModel, String notation, Clabject editedClabject, WeavingLink editedElementWeavingLink, Element newElement, TextElement editedTextElement){
		TextualDSLModelInterpreter modelInterpreter = new TextualDSLModelInterpreter(null, null, null, weavingModel, null, notation);
		
		//First we add it to the model without text so that
		//its children can be added to the weaving model
		WeavingLink containerWeavingLink = weavingModel.findModelElementWeavingLinkForPLMElement(editedClabject).get(0);
		
		WeavingLink instanceLink = null;
		
		//instantiate in the container of the edited model element
		if(editedElementWeavingLink != containerWeavingLink )
			instanceLink = TextEditorUtil.createModelElementWeavingLinkAfter(newElement, editedElementWeavingLink, containerWeavingLink);
		//instantiate in the edited model element
		else
			instanceLink = TextEditorUtil.createModelElementWeavingLinkAfter(newElement, editedTextElement, containerWeavingLink);
		
		String text = modelInterpreter.getTextualRepresentation(newElement, editedClabject, notation);
		
		TextEditorUtil.calculateWeavingModelOffsets(weavingModel.getLinks().get(0), 0);
		
		return new ModelElementCreationResult(text, instanceLink);
	}
}