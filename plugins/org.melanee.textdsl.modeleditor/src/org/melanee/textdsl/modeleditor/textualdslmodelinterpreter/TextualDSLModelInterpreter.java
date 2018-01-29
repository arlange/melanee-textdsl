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
package org.melanee.textdsl.modeleditor.textualdslmodelinterpreter;

import java.util.List;

import org.eclipse.core.runtime.CoreException;
import org.eclipse.swt.graphics.RGB;
import org.melanee.core.dsl.service.visualizationsearchalgorithm.AspectAwareVisualizationSearchAlgorithm;
import org.melanee.core.models.plm.PLM.Attribute;
import org.melanee.core.models.plm.PLM.Clabject;
import org.melanee.core.models.plm.PLM.Connection;
import org.melanee.core.models.plm.PLM.ConnectionEnd;
import org.melanee.core.models.plm.PLM.Element;
import org.melanee.core.models.plm.PLM.Feature;
import org.melanee.core.models.plm.PLM.PLMPackage;
import org.melanee.core.workbench.ExtensionPointService;
import org.melanee.core.workbench.interfaces.IConstraintLanguageService;
import org.melanee.core.workbench.interfaces.ITextualVisualizationService;
import org.melanee.core.workbench.interfaces.IVisualizationServiceBase;
import org.melanee.textdsl.modeleditor.TextualVisualizationSearchAlgorithmHelper;
import org.melanee.textdsl.modeleditor.editor.sourceviewerconfiguration.MultiLevelModelColorConstants;
import org.melanee.textdsl.modeleditor.editor.sourceviewerconfiguration.MultiLevelModelPartitionScanner;
import org.melanee.textdsl.modeleditor.editor.sourceviewerconfiguration.MultilevelLiteralScanner;
import org.melanee.textdsl.modeleditor.editor.util.TextEditorUtil;
import org.melanee.textdsl.models.definition.textdef.AttributeValue;
import org.melanee.textdsl.models.definition.textdef.ConnectionValue;
import org.melanee.textdsl.models.definition.textdef.ExpressionValue;
import org.melanee.textdsl.models.definition.textdef.Literal;
import org.melanee.textdsl.models.definition.textdef.RGBColor;
import org.melanee.textdsl.models.definition.textdef.TextualVisualizationDescriptor;
import org.melanee.textdsl.models.definition.textdef.TextualVisualizer;
import org.melanee.textdsl.models.weaving.M2TWeaving.WeavingModel;

/**
 * Responsible for creating text, weaving model etc.
 *
 */
public class TextualDSLModelInterpreter {

	//MultiLevelModelPartitionScanner partitionScanner;
	final MultilevelLiteralScanner keywordScanner;
	final MultiLevelModelColorConstants colorConstants;
	final WeavingModel weavingModel;
	final ITextualVisualizationService visualizationService;
	final String notation;
	final TextualPDLModelInterpreter pdlInterpreter;
	
	public TextualDSLModelInterpreter(MultiLevelModelPartitionScanner partitionScanner, MultilevelLiteralScanner keywordScanner, MultiLevelModelColorConstants colorConstants, WeavingModel weavinModel, ITextualVisualizationService visualizationService, String notation){
		//this.partitionScanner = partitionScanner;
		this.keywordScanner = keywordScanner;
		this.colorConstants = colorConstants;
		this.weavingModel = weavinModel;
		this.visualizationService = visualizationService;
		this.notation = notation;
		pdlInterpreter = new TextualPDLModelInterpreter(weavingModel, this);
	}
	
	/**
	 * The initial entry for starting textual visualization no matter if dsl or pdl (lml)
	 * 
	 * @param modelElelmentToVisualize
	 * */
	public String getTextFromModel(Element modelElelmentToVisualize){
		String representation = "";
		if (! notation.equals(IVisualizationServiceBase.NOTATION_LML))
			representation = String.format(getTextualRepresentation(modelElelmentToVisualize, null));
		else
			representation = String.format(pdlInterpreter.getTextualLMLRepresentation(modelElelmentToVisualize, null));
			
		TextEditorUtil.calculateWeavingModelOffsets(weavingModel.getLinks().get(0), 0);
		return representation;
	}
	
	public String getTextualRepresentation(Element modelElelmentToVisualize, Element parent){
		return getTextualRepresentation(modelElelmentToVisualize, parent, null);
	}
	
	/**
	 * 
	 * This is the entry point for text, weaving model etc. generation. <b>getTextFromModel()</b> has
	 * to be called prior calling this method. Is is only externally called from the PDL interpreter
	 * in case it finds a model element not rendered in the LML
	 * 
	 * @param modelElelmentToVisualize
	 * @param parent parent of the model element to be visualized. Null for root in containment
	 * 		  hierarchy.
	 * @param notation the notation in which the element shall be visualized
	 * @param createWeavingLinks whether to create weaving links
	 * @return
	 */
	public String getTextualRepresentation(Element modelElelmentToVisualize, Element parent, String notation){
		if(notation == null)
			notation = AspectAwareVisualizationSearchAlgorithm.searchNotationForElement(modelElelmentToVisualize, IVisualizationServiceBase.FORMAT_TEXT);
		
		if(notation.equals(IVisualizationServiceBase.NOTATION_LML))
			return pdlInterpreter.getTextualLMLRepresentation(modelElelmentToVisualize, parent);
		
		//First we add it to the model without text so that
		//its children can be added to the weaving model
		TextEditorUtil.createWeavingLink(weavingModel, modelElelmentToVisualize, null, parent);
		
		String result = "";
		
//		TextualVisualizer textualVisualizer = (TextualVisualizer)visualizationService.findDSLVisualizerForElement(modelElelmentToVisualize, notation, false);
		
		final AspectAwareVisualizationSearchAlgorithm visualizationSearchAlgorithm = new AspectAwareVisualizationSearchAlgorithm(new TextualVisualizationSearchAlgorithmHelper(notation));
		TextualVisualizer textualVisualizer = (TextualVisualizer)visualizationSearchAlgorithm.search(modelElelmentToVisualize, true);
				
		if (textualVisualizer == null)
			return "";
		
		if (textualVisualizer.getRoot() != null){
			return getTextualRepresentation(textualVisualizer.getRoot(), modelElelmentToVisualize);
		}
		
		registerPartition(textualVisualizer, modelElelmentToVisualize);
		
		for(TextualVisualizationDescriptor desc : textualVisualizer.getContent())
			result += getValueFromDescriptor(desc, modelElelmentToVisualize, parent);
		
		return result;
	}
	
	/**
	 * Registers keywords. Keywords need to be registered to the keyword scanner
	 * and to the color provider.
	 * 
	 * @param l Literal to register as keyword
	 */
	private void registerKeyword(Literal l){
		if (l.getColor() == null &&
				! (l.getColor() instanceof RGBColor))
			return;
		
		keywordScanner.addKeyWord(l.getLiteral().trim());
		
		RGBColor color = (RGBColor)l.getColor();
		RGB rgb = new RGB(color.getR(), color.getG(),color.getB());
		colorConstants.putColor(l.getLiteral().trim(), rgb);
	}
	
	/**
	 * Adds a partition to the partition scanner. Patterns are built out of the literals
	 * specified in the visualizer. The algorithm for the start pattern collects all 
	 * literals until the first value is reached. If the first statement is a value it
	 * starts at the first following literal. The end pattern is built in the same way
	 * by searching the visualizer content in reverse order.
	 * 
	 * @param v Textual visualizer which contains information to build the patterns from.
	 * @param root The model element for which the visualizer is defined.
	 */
	private void registerPartition(TextualVisualizer v, Element root){
		
		if (v.getContent().size() == 0)
			return;
		
		String startPattern = "";
		String endPattern = "";
		
		for (TextualVisualizationDescriptor d : v.getContent())
			if (d instanceof Literal)
				startPattern += ((Literal)d).getLiteral();
			else{
				startPattern = startPattern.replace("%n", "");
				if ("".equals(startPattern))
					continue;
				else
					break;
			}
		
		for (int i = v.getContent().size() - 1; i > 0; i--)
			if (v.getContent().get(i) instanceof Literal)
				endPattern = ((Literal) v.getContent().get(i)).getLiteral() + endPattern;
			else{
				endPattern = endPattern.replace("%n", "");
				if ("".equals(endPattern))
					continue;
				else
					break;
			}
		
//		PatternDescriptor pd = new PatternDescriptor(startPattern, endPattern, false);
//		partitionScanner.addPartition(root, pd);
	}
	
	/**
	 * Registers the literal as keyword and returns its value
	 * 
	 * @param l
	 * @return
	 */
	private String getLiteral(Literal l){
		if (l.getColor() != null)
			registerKeyword(l);
		return l.getLiteral();
	}
	
	
	/**
	 * Gets the values from the textual representation model. Supports valuse, choices and literals.
	 * 
	 * @param descriptor
	 * @param modelElelmentToVisualize
	 * @param parent
	 * @return
	 */
	private String getValueFromDescriptor(TextualVisualizationDescriptor descriptor, Element modelElelmentToVisualize, Element parent){
		
		String result = "";
		
		if (descriptor instanceof Literal){
			String literal = getLiteral((Literal)descriptor);
			TextEditorUtil.createWeavingLink(weavingModel, modelElelmentToVisualize, literal, parent);
			result += literal;
		}
		else if (descriptor instanceof AttributeValue)
			result += getAttributeValue((AttributeValue)descriptor, modelElelmentToVisualize);
		else if (descriptor instanceof ConnectionValue)
			result += getConnectionValue((ConnectionValue)descriptor, modelElelmentToVisualize);
		else if (descriptor instanceof ExpressionValue)
			result += getExpressionValue((ExpressionValue)descriptor, modelElelmentToVisualize);
//		else if (descriptor instanceof ValueChoice)
//			for (TextualVisualizationDescriptor choice : ((ValueChoice) descriptor).getChoices())
//				result += getValueFromDescriptor(choice, modelElelmentToVisualize, parent);
			
		return result;
	}
	
	/**
	 * Gets the value calculated by the expression
	 * 
	 * @param descriptor expression which is evaluated
	 * @param modelElelment model element which is visualized
	 * @return the result of the evaluated expression on the modelElementToVisualize
	 */
	private String getExpressionValue(ExpressionValue v, Element modelElement) {
		//If no ConstraintLanguageService service is present nothing is done
		IConstraintLanguageService constraintLanguageService = null;
		
		try {
			constraintLanguageService = ExtensionPointService.Instance().getActiveConstraintLanguageService();
		} catch (CoreException e) {
			e.printStackTrace();
		}
		
		if (constraintLanguageService == null)
			return "";
		
		String expression = v.getExpression();
		Clabject visualizerClabject = (Clabject)v.getContainingTextualVisualizer().getContainingPLMElement();
		Clabject visualizedClabject = (Clabject)modelElement;
		
		if (expression == null
				|| (expression.length() == 0) 
				|| ! (modelElement instanceof Clabject))
			return "";
		
		
		
		Object evaluationResult = null;
		try {
			evaluationResult = constraintLanguageService.evaluate(visualizerClabject, visualizedClabject, expression);
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		if (evaluationResult == null)
			return "";
		
		//Register in weaving model
		TextEditorUtil.createWeavingLink(weavingModel, modelElement, evaluationResult.toString(), modelElement, visualizerClabject, expression);
		return evaluationResult.toString();
	}

	/**
	 * Gets the value stated in a Textual Visualizer Expression. This is either
	 * an attribute or the textual representation of the connected clabjects. 
	 * 
	 * @param v
	 * @param modelElement
	 * @return
	 */
	private String getAttributeValue(AttributeValue v, Element modelElement){
		String result = "";
		String expression = v.getAttribute().getName();
		
		if (expression == null
				|| (expression.length() == 0) 
				|| ! (modelElement instanceof Clabject))
			return "";
		
		Clabject visualizedClabject = (Clabject)modelElement;
		
		//If the expression is a feature we can return the value
		for (Feature f : visualizedClabject.getAllFeatures()){
			if (expression.equals(f.getName())
					&& f instanceof Attribute){
				//Register in weaving model
				TextEditorUtil.createWeavingLink(weavingModel, ((Attribute)f), ((Attribute)f).getValue(), modelElement, PLMPackage.eINSTANCE.getAttribute_Value());
				return ((Attribute)f).getValue() == null ? "" : ((Attribute)f).getValue();
			}
		}
		
		return result;
	}
	
	/**
	 * Gets the value stated in a Textual Visualizer Expression. This is either
	 * an attribute or the textual representation of the connected clabjects. 
	 * 
	 * @param v
	 * @param modelElement
	 * @return
	 */
	private String getConnectionValue(ConnectionValue v, Element modelElement){
		String result = "";
		String moniker = v.getConnectionEnd().getMoniker();
		
		if (moniker == null
				|| (moniker.length() == 0) 
				|| ! (modelElement instanceof Clabject))
			return "";
		
		Clabject visualizedClabject = (Clabject)modelElement;

		List<ConnectionEnd> ends = visualizedClabject.getAllNavigationsForMoniker(moniker);
		
		for(ConnectionEnd connectionEnd : ends){
			//In case of a containment connection to whole element is visualized
			if(visualizedClabject.isContainerOf(connectionEnd.getDestination()))
				result += getTextualRepresentation(connectionEnd.getDestination(), modelElement);
			//In case of a non-containment connection only the name is visualzied
			else {
				Connection connection = connectionEnd.getConnection();
				TextEditorUtil.createWeavingLink(weavingModel, connection, null, modelElement);
				
				String name = connectionEnd.getDestination().represent(); 
				TextEditorUtil.createWeavingLink(weavingModel, connection, name, connection);
				result += name;
				
				if(ends.indexOf(connectionEnd) !=  ends.size() -1){
					String comma = ",";
					TextEditorUtil.createWeavingLink(weavingModel, connection, comma, connection);
					result += comma;
				}
			}
			
		}
		
		return result;
	}
}