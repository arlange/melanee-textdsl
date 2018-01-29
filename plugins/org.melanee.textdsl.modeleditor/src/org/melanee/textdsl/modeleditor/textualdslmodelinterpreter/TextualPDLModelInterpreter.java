/*******************************************************************************
 * Copyright (c) 2016 University of Mannheim: Chair for Software Engineering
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

import org.eclipse.emf.ecore.EObject;
import org.melanee.core.dsl.service.visualizationsearchalgorithm.AspectAwareVisualizationSearchAlgorithm;
import org.melanee.core.models.plm.PLM.Attribute;
import org.melanee.core.models.plm.PLM.Clabject;
import org.melanee.core.models.plm.PLM.Classification;
import org.melanee.core.models.plm.PLM.Connection;
import org.melanee.core.models.plm.PLM.ConnectionEnd;
import org.melanee.core.models.plm.PLM.ConnectionEndKind;
import org.melanee.core.models.plm.PLM.DeepModel;
import org.melanee.core.models.plm.PLM.Element;
import org.melanee.core.models.plm.PLM.Entity;
import org.melanee.core.models.plm.PLM.Feature;
import org.melanee.core.models.plm.PLM.Inheritance;
import org.melanee.core.models.plm.PLM.Level;
import org.melanee.core.models.plm.PLM.Method;
import org.melanee.core.models.plm.PLM.PLMPackage;
import org.melanee.core.models.plm.PLM.Subtype;
import org.melanee.core.workbench.interfaces.IVisualizationServiceBase;
import org.melanee.textdsl.modeleditor.editor.util.TextEditorUtil;
import org.melanee.textdsl.models.weaving.M2TWeaving.WeavingModel;

public class TextualPDLModelInterpreter {

	final WeavingModel weavingModel;
	final TextualDSLModelInterpreter dslInterpretor;
	
	public TextualPDLModelInterpreter(WeavingModel weavingModel, TextualDSLModelInterpreter dslInterpreter){
		this.weavingModel = weavingModel;
		this.dslInterpretor = dslInterpreter;
	}
	
	public String getTextualLMLRepresentation(Element modelElelmentToVisualize, Element parent) {
		String notation = IVisualizationServiceBase.NOTATION_LML;
		
		//Clabjects are the only model elements which do have notationa attached
		if (modelElelmentToVisualize instanceof Clabject)
			notation = AspectAwareVisualizationSearchAlgorithm.searchNotationForElement(modelElelmentToVisualize, IVisualizationServiceBase.FORMAT_TEXT);
		
		//For attributes etc. null is returned by the search algorithm
		if(!notation.equals(IVisualizationServiceBase.NOTATION_LML))
			return (dslInterpretor.getTextualRepresentation(modelElelmentToVisualize, parent));
		
		String result = "";
		
		if(modelElelmentToVisualize instanceof Clabject){
			//First we add it to the model without text so that
			//its children can be added to the weaving model
			TextEditorUtil.createWeavingLink(weavingModel, modelElelmentToVisualize, null, parent);
			result = getClabjectPDLVisualization((Clabject)modelElelmentToVisualize);
		}
		else if(modelElelmentToVisualize instanceof Inheritance){
			//First we add it to the model without text so that
			//its children can be added to the weaving model
			TextEditorUtil.createWeavingLink(weavingModel, modelElelmentToVisualize, null, parent);
			result = getInheritancePDLVisualization((Inheritance)modelElelmentToVisualize);
		}
		else if(modelElelmentToVisualize instanceof Attribute){
			//First we add it to the model without text so that
			//its children can be added to the weaving model
			TextEditorUtil.createWeavingLink(weavingModel, modelElelmentToVisualize, null, parent);
			result = getAttributePDLVisualization((Attribute)modelElelmentToVisualize);
		}
		else if(modelElelmentToVisualize instanceof Method){
			//First we add it to the model without text so that
			//its children can be added to the weaving model
			TextEditorUtil.createWeavingLink(weavingModel, modelElelmentToVisualize, null, parent);
			result = getMethodVisualization((Method)modelElelmentToVisualize);
		}
		else if(modelElelmentToVisualize instanceof Level){
			//First we add it to the model without text so that
			//its children can be added to the weaving model
			TextEditorUtil.createWeavingLink(weavingModel, modelElelmentToVisualize, null, parent);
			result = getLevelPDLVisualization((Level)modelElelmentToVisualize);
		}
		else if(modelElelmentToVisualize instanceof DeepModel){
			//First we add it to the model without text so that
			//its children can be added to the weaving model
			TextEditorUtil.createWeavingLink(weavingModel, modelElelmentToVisualize, null, parent);
			result = getDeepModelPDLVisualization((DeepModel)modelElelmentToVisualize);
		}
		
		return result;
	}

	private String getDeepModelPDLVisualization(DeepModel deepModel){
		String result = "";
		
		for(Level level : deepModel.getContent())
			result += getTextualLMLRepresentation(level, deepModel);
		
		return result;
	}
	
	private String getLevelPDLVisualization(Level level){
		String result = "";
		
		if(level.getDeepModel().getContent().indexOf(level) == 0){
			String keyword = "Model ";
			TextEditorUtil.createWeavingLink(weavingModel, level, keyword, level);
			
			String levelName = level.getName();
			TextEditorUtil.createWeavingLink(weavingModel, level, levelName, level, PLMPackage.eINSTANCE.getElement_Name());
			
			result += keyword + levelName;
		}
		else{
			Level classifyingLevel = level.getClassifyingLevel();
			String classifyinfLevelName = classifyingLevel.getName();
			TextEditorUtil.createWeavingLink(weavingModel, classifyingLevel, classifyinfLevelName, level, PLMPackage.eINSTANCE.getElement_Name());
			
			String space = " ";
			TextEditorUtil.createWeavingLink(weavingModel, level, space, level);
			
			String levelName = level.getName();
			TextEditorUtil.createWeavingLink(weavingModel, level, levelName, level, PLMPackage.eINSTANCE.getElement_Name());
			
			result += classifyinfLevelName + space + levelName;
		}

		if(level.getContent().isEmpty())
			return result;
		
		String contentStart = "{%n";
		TextEditorUtil.createWeavingLink(weavingModel, level, contentStart, level);
		result += contentStart;
		
		for(Element element : level.getContent()){
			//Classifications shall be ignored
			if (! (element instanceof Classification))
				result += getTextualLMLRepresentation(element, level);
		}
		
		String contentEnd = "}%n";
		TextEditorUtil.createWeavingLink(weavingModel, level, contentEnd, level);
		result += contentEnd;
		
		return result;
	}
	
	private String getClabjectPDLVisualization(Clabject clabject) {
		String result = ""; 
		
		String indentation = getIndentationAsString(getIndentation(clabject));
		
		//First create a list with all ontological types
		if (clabject.getDirectTypes().size() > 0){
			TextEditorUtil.createWeavingLink(weavingModel, clabject, indentation, clabject);
			result += indentation;
			
			List<Clabject> directTypes = clabject.getDirectTypes(); 
			for(Clabject c : directTypes){
				String typeName = c.getName() != null ? c.getName() : "~";
				TextEditorUtil.createWeavingLink(weavingModel, c, typeName, clabject, PLMPackage.eINSTANCE.getElement_Name());
				result += typeName;
				
				if(! (directTypes.indexOf(c) == directTypes.size() -1)){
					String comma = ",";
					TextEditorUtil.createWeavingLink(weavingModel, clabject, comma, clabject);
					result += comma;
				}
			}
			String terminatingSpace = " ";
			TextEditorUtil.createWeavingLink(weavingModel, clabject, terminatingSpace, clabject);
			result += terminatingSpace;
		}
		else{
			String keyWordAndIndendation = indentation + ((clabject instanceof Entity) ? "Node " : "Edge ");
			TextEditorUtil.createWeavingLink(weavingModel, clabject, keyWordAndIndendation, clabject);
			
			result += keyWordAndIndendation;
		}
		
		String clabjectName = clabject.getName() != null ? clabject.getName() : "~";
		TextEditorUtil.createWeavingLink(weavingModel, clabject, clabjectName, clabject, PLMPackage.eINSTANCE.getElement_Name());
		String potencySeparator = "@";
		TextEditorUtil.createWeavingLink(weavingModel, clabject, potencySeparator, clabject);
		String potency = "" + clabject.getPotency();
		TextEditorUtil.createWeavingLink(weavingModel, clabject, potency, clabject, PLMPackage.eINSTANCE.getClabject_Potency());
		//Set the name
		result +=  clabjectName + potencySeparator  + potency;
		
		
		//List all supertypes if existing
		if(clabject.getDirectSupertypes().size() > 0){
			String inheritanceKeyword = " :";
			TextEditorUtil.createWeavingLink(weavingModel, clabject, inheritanceKeyword, clabject);
			result += inheritanceKeyword;
			
			List<Clabject> superTypes = clabject.getDirectSupertypes(); 
			for(Clabject c : superTypes){
				String typeName = c.getName() != null ? c.getName() : "~";
				TextEditorUtil.createWeavingLink(weavingModel, c, typeName, clabject, PLMPackage.eINSTANCE.getElement_Name());
				result += typeName;
				
				if(! (superTypes.indexOf(c) == superTypes.size() -1)){
					String comma = ",";
					TextEditorUtil.createWeavingLink(weavingModel, clabject, comma, clabject);
					result += comma;
				}
			}	
		}
		
		if(clabject instanceof Connection)
			result += getConnectionDetails(clabject);
		
		//List the clabject content
		String clabjectContent = "";
		
		List<Attribute> definedAttributes = clabject.getDefinedAttributes();
		List<Feature> definedMethods = clabject.getDefinedMethods();
		List<ConnectionEnd> definedNavigations = clabject.getDefinedNavigations();
		List<Clabject> ownedClabjects = clabject.getOwnedClabjects();
		
		if(definedAttributes.size() > 0
				|| definedMethods.size() > 0
				|| definedNavigations.size() >0
				|| ownedClabjects.size() > 0){
			String contentBegin = "{%n";
			TextEditorUtil.createWeavingLink(weavingModel, clabject, contentBegin, clabject);
			result +=  contentBegin;
		}
		
		//attributes
		for(Attribute attribute : definedAttributes){
			clabjectContent += getAttributePDLVisualization(attribute);
		}
		
		//List all operations
		for(Feature method : definedMethods)
			clabjectContent += getMethodVisualization((Method)method);
		
		//connections as references
		for(ConnectionEnd connectionEnd : definedNavigations){
			clabjectContent += getConnectionEndAsReference(connectionEnd, clabject);
		}
		
		//lis all owned clabjects
		for(Clabject c : ownedClabjects){
			clabjectContent += getTextualLMLRepresentation(c, clabject);
		}
		
		if(clabjectContent.length() > 0){
			result +=  clabjectContent;
			
			String contentEnd = getIndentationAsString(getIndentation(clabject)) + "}";
			TextEditorUtil.createWeavingLink(weavingModel, clabject, contentEnd, clabject);
			
			result += contentEnd;
		}
		
		String clabjectEnd = "%n";
		TextEditorUtil.createWeavingLink(weavingModel, clabject, clabjectEnd, clabject);
		
		result += clabjectEnd;
		
		return result;
	}
	
	
	private String getConnectionDetails(Clabject clabject) {
		String result = "";
		
		Connection connection = (Connection)clabject;
		
		String detailsStart = " (";
		TextEditorUtil.createWeavingLink(weavingModel, clabject, detailsStart, clabject);
		result += detailsStart;
		
		List<ConnectionEnd> connectionEnds = connection.getConnectionEnd();
		for (ConnectionEnd end : connectionEnds){
			String monikerName = end.getMoniker() != null ? end.getMoniker() : "~";
			TextEditorUtil.createWeavingLink(weavingModel, end, monikerName, clabject, PLMPackage.eINSTANCE.getConnectionEnd_Moniker());
			result += monikerName;
			
			String monikerDestinationSeparator = ".";
			TextEditorUtil.createWeavingLink(weavingModel, clabject, monikerDestinationSeparator, clabject);
			result += monikerDestinationSeparator;
			
			String destinationName = end.getDestination().getName() != null ? end.getDestination().getName() : "~";
			TextEditorUtil.createWeavingLink(weavingModel, end.getDestination(), destinationName, clabject, PLMPackage.eINSTANCE.getElement_Name());
			result += destinationName;
			
			String endDetailsStart = "[";
			result += endDetailsStart;
			TextEditorUtil.createWeavingLink(weavingModel, clabject, endDetailsStart, clabject);
			
			String endNavigable = end.isNavigable() ? ">" : "X";
			result += endNavigable;
			TextEditorUtil.createWeavingLink(weavingModel, end, endNavigable, clabject, PLMPackage.eINSTANCE.getConnectionEnd_Navigable());
			
			String comma = ",";
			TextEditorUtil.createWeavingLink(weavingModel, clabject, comma, clabject);
			result += comma;
			
			if(end.getKind() == ConnectionEndKind.AGGREGATION
					|| end.getKind() == ConnectionEndKind.COMPOSITION){
				String endKind = end.getKind() == ConnectionEndKind.AGGREGATION ? "aggregation" : "composition";
				TextEditorUtil.createWeavingLink(weavingModel, end, endKind, clabject, PLMPackage.eINSTANCE.getConnectionEnd_Kind());
				result += endKind;
				
				TextEditorUtil.createWeavingLink(weavingModel, clabject, comma, clabject);
				result += comma;
			}
			
			String endLower = "" + end.getLower();
			TextEditorUtil.createWeavingLink(weavingModel, end, endLower, clabject, PLMPackage.eINSTANCE.getConnectionEnd_Lower());
			result += endLower;
			
			result += comma;
			TextEditorUtil.createWeavingLink(weavingModel, clabject, comma, clabject);
			
			String endUpper = "" + end.getUpper();
			TextEditorUtil.createWeavingLink(weavingModel, end, endUpper, clabject, PLMPackage.eINSTANCE.getConnectionEnd_Upper());
			result += endUpper;
			
			String endDetailsEnd = "]";
			result += endDetailsEnd;
			TextEditorUtil.createWeavingLink(weavingModel, clabject, endDetailsEnd, clabject);
			
			if(connectionEnds.indexOf(end) != connectionEnds.size() -1){
				TextEditorUtil.createWeavingLink(weavingModel, clabject, comma, clabject);
				result += comma;
			}
		}
		
		String detailsEnd = ")";
		TextEditorUtil.createWeavingLink(weavingModel, clabject, detailsEnd, clabject);
		result += detailsEnd;
		
		return result;
	}

	private String getAttributePDLVisualization(Attribute attribute){
		String result = "";
		
		//First we add it to the model without text so that
		//its children can be added to the weaving model
		TextEditorUtil.createWeavingLink(weavingModel, attribute, null, attribute.getClabject());
		
		String indentation = getIndentationAsString(getIndentation(attribute));
		TextEditorUtil.createWeavingLink(weavingModel, attribute, indentation, attribute);
		
		String attributeName = attribute.getName() != null ? attribute.getName() : "~";
		TextEditorUtil.createWeavingLink(weavingModel, attribute, attributeName, attribute, PLMPackage.eINSTANCE.getElement_Name());
		
		String potencySeparator = "@";
		TextEditorUtil.createWeavingLink(weavingModel, attribute, potencySeparator, attribute);
		
		String attributeDurability = attribute.getDurabilityAsString();
		TextEditorUtil.createWeavingLink(weavingModel, attribute, attributeDurability, attribute, PLMPackage.eINSTANCE.getFeature_Durability());
		
		String mutabilitySeperator = ",";
		TextEditorUtil.createWeavingLink(weavingModel, attribute, mutabilitySeperator, attribute);
		
		String attributeMutability = attribute.getMutabilityAsString();
		TextEditorUtil.createWeavingLink(weavingModel, attribute, attributeMutability , attribute, PLMPackage.eINSTANCE.getAttribute_Mutability());
		
		result += indentation + attributeName + potencySeparator + attributeDurability + mutabilitySeperator + attributeMutability;
		
		if(attribute.getDatatype() != null && attribute.getDatatype().length() > 0){
			String dataTypeSeperator = ":";
			TextEditorUtil.createWeavingLink(weavingModel, attribute, dataTypeSeperator, attribute);
			
			String attributeDatatype = attribute.getDatatype();
			TextEditorUtil.createWeavingLink(weavingModel, attribute, attributeDatatype, attribute, PLMPackage.eINSTANCE.getAttribute_Datatype());
			
			result +=  dataTypeSeperator + attributeDatatype;
		}
		
		if(attribute.getValue() != null && attribute.getValue().length() > 0){
			String valueSeparator = "= ";
			TextEditorUtil.createWeavingLink(weavingModel, attribute, valueSeparator, attribute);
			
			String attributeValue = attribute.getValue();
			TextEditorUtil.createWeavingLink(weavingModel, attribute, attributeValue, attribute, PLMPackage.eINSTANCE.getAttribute_Value());
			
			result +=  valueSeparator + attributeValue;
		}
		
		String attributeEnd = "%n";
		TextEditorUtil.createWeavingLink(weavingModel, attribute, attributeEnd, attribute);
		result += attributeEnd;
		
		return result;
	}
	
	private String getInheritancePDLVisualization(Inheritance inheritance){
		String result = "";
		
		String indendation = getIndentationAsString(getIndentation(inheritance));
		String keywordAndIndentation = indendation + "Inheritance" + " ";
		TextEditorUtil.createWeavingLink(weavingModel, inheritance, keywordAndIndentation, inheritance);
		result += keywordAndIndentation;
		
		String inheritanceName = inheritance.getName() != null ? inheritance.getName() : "~";
		TextEditorUtil.createWeavingLink(weavingModel, inheritance, inheritanceName, inheritance, PLMPackage.eINSTANCE.getElement_Name());
		result += inheritanceName;
		
		String spaceAfterName = " ";
		TextEditorUtil.createWeavingLink(weavingModel, inheritance, spaceAfterName, inheritance);
		result += spaceAfterName;
		
		//list all subtypes in a comma separated list
		List<Subtype> subtypes = inheritance.getSubtype();
		for(Subtype subtype : subtypes){
			Clabject c = subtype.getSubtype();
			
			String subtypename = c.getName() != null ? c.getName() : "~";
			TextEditorUtil.createWeavingLink(weavingModel, c, subtypename, inheritance, PLMPackage.eINSTANCE.getElement_Name());
			result += subtypename;
			
			if(subtypes.indexOf(subtype) != subtypes.size() -1){
				String comma = ",";
				TextEditorUtil.createWeavingLink(weavingModel, inheritance, comma, inheritance);
				result +=  comma;
			}	
		}
		
		String supertypeSeparator = " -> ";
		TextEditorUtil.createWeavingLink(weavingModel, inheritance, supertypeSeparator, inheritance);
		result += supertypeSeparator;
		
		//list all pertypes in a comma separated list
		List<Subtype> supertypes = inheritance.getSubtype();
		for(Subtype supertype : supertypes){
			Clabject c = supertype.getSubtype();
			
			String supertypename = c.getName() != null ? c.getName() : "~";
			TextEditorUtil.createWeavingLink(weavingModel, c, supertypename, inheritance, PLMPackage.eINSTANCE.getElement_Name());
			result += supertypename;
			
			if(supertypes.indexOf(supertype) != supertypes.size() -1){
				String comma = ",";
				TextEditorUtil.createWeavingLink(weavingModel, inheritance, comma, inheritance);
				result +=  comma;
			}	
		}
		
		String traitSectionStart = "(";
		TextEditorUtil.createWeavingLink(weavingModel, inheritance, traitSectionStart, inheritance);
		result +=  traitSectionStart;
		
		if(inheritance.eIsSet(PLMPackage.eINSTANCE.getInheritance_Complete())){
			String completeTrait = inheritance.isComplete() ? "complete" : "incomplete";
			TextEditorUtil.createWeavingLink(weavingModel, inheritance, completeTrait, inheritance, PLMPackage.eINSTANCE.getInheritance_Complete());
			result += completeTrait;
		}
		
		if(inheritance.eIsSet(PLMPackage.eINSTANCE.getInheritance_Complete())
				&& inheritance.eIsSet(PLMPackage.eINSTANCE.getInheritance_Disjoint())){
			String traitSectionComma = ",";
			TextEditorUtil.createWeavingLink(weavingModel, inheritance, traitSectionComma, inheritance);
			result +=  traitSectionComma;
		}
		
		if(inheritance.eIsSet(PLMPackage.eINSTANCE.getInheritance_Disjoint())){
			String disjointTrait = inheritance.isDisjoint() ? "disjoint" : "overlapping";
			TextEditorUtil.createWeavingLink(weavingModel, inheritance, disjointTrait, inheritance, PLMPackage.eINSTANCE.getInheritance_Disjoint());
			result += disjointTrait;
		}
		
		String traitSectionEnd = ")%n";
		TextEditorUtil.createWeavingLink(weavingModel, inheritance, traitSectionEnd, inheritance);
		result +=  traitSectionEnd;
		
		return result;
	}
	
	private String getConnectionEndAsReference(ConnectionEnd connectionEnd, Clabject source){
		String result = "";
		//First we add it to the model without text so that
		//its children can be added to the weaving model
		TextEditorUtil.createWeavingLink(weavingModel, connectionEnd, null, source);
		
		String indendation = getIndentationAsString(getIndentation(connectionEnd));

		//If the connection is contained in the source it is indented by one to much
		if(source == connectionEnd.eContainer().eContainer())
				indendation = indendation.substring(0, indendation.length() - 1);
		
		TextEditorUtil.createWeavingLink(weavingModel, connectionEnd, indendation, connectionEnd);
		result += indendation;
		
		String moniker = connectionEnd.getMoniker();
		TextEditorUtil.createWeavingLink(weavingModel, connectionEnd, moniker, connectionEnd, PLMPackage.eINSTANCE.getConnectionEnd_Moniker());
		result += moniker;
		
		String typeSeparator = ":";
		TextEditorUtil.createWeavingLink(weavingModel, connectionEnd, typeSeparator, connectionEnd);
		result += typeSeparator;
		
		String destinationName = (connectionEnd.getDestination().getName() == null || connectionEnd.getDestination().getName().length() == 0) ? "~" : connectionEnd.getDestination().getName();
		TextEditorUtil.createWeavingLink(weavingModel, connectionEnd.getDestination(), destinationName, connectionEnd, PLMPackage.eINSTANCE.getElement_Name());
		result += destinationName;
		
		String parametersStart = "[";
		TextEditorUtil.createWeavingLink(weavingModel, connectionEnd, parametersStart, connectionEnd);
		result += parametersStart;
		
		String lower = "" + connectionEnd.getLower();
		TextEditorUtil.createWeavingLink(weavingModel, connectionEnd, lower, connectionEnd, PLMPackage.eINSTANCE.getConnectionEnd_Lower());
		result += lower;
		
		String lowerUpperSeparator = ",";
		TextEditorUtil.createWeavingLink(weavingModel, connectionEnd, lowerUpperSeparator, connectionEnd);
		result += lowerUpperSeparator;
		
		String upper = (connectionEnd.getUpper() == -1) ? "*" : "" + connectionEnd.getLower();
		TextEditorUtil.createWeavingLink(weavingModel, connectionEnd, upper, connectionEnd, PLMPackage.eINSTANCE.getConnectionEnd_Upper());
		result += upper;
		
		//TODO: To get this correct we need to check the opposite end
		if (connectionEnd.getKind() == ConnectionEndKind.COMPOSITION
				|| connectionEnd.getKind() == ConnectionEndKind.AGGREGATION){
			String kind = (connectionEnd.getKind() == ConnectionEndKind.COMPOSITION) ? ",container" : (connectionEnd.getKind() == ConnectionEndKind.AGGREGATION) ? ",aggregate" : "";
			TextEditorUtil.createWeavingLink(weavingModel, connectionEnd, kind, connectionEnd, PLMPackage.eINSTANCE.getConnectionEnd_Kind());
			result += kind;
		}
		
		String parametersEnd =  "]";
		TextEditorUtil.createWeavingLink(weavingModel, connectionEnd, parametersEnd, connectionEnd);
		result += parametersEnd;
		
		String connectionEndEnd = "%n";
		TextEditorUtil.createWeavingLink(weavingModel, connectionEnd, connectionEndEnd, connectionEnd);
		result += connectionEndEnd;
		
		return result;
	}
	
	private String getMethodVisualization(Method method) {
		String result = "";
		
		//First we add it to the model without text so that
		//its children can be added to the weaving model
		TextEditorUtil.createWeavingLink(weavingModel, method, null, method.getClabject());
		
		String indentation = getIndentationAsString(getIndentation(method));
		TextEditorUtil.createWeavingLink(weavingModel, method, indentation, method);
		
		String attributeName = method.getName() != null ? method.getName() : "~";
		TextEditorUtil.createWeavingLink(weavingModel, method, attributeName, method, PLMPackage.eINSTANCE.getElement_Name());
		
		String potencySeparator = "@";
		TextEditorUtil.createWeavingLink(weavingModel, method, potencySeparator, method);
		
		String attributeDurability = method.getDurabilityAsString();
		TextEditorUtil.createWeavingLink(weavingModel, method, attributeDurability, method, PLMPackage.eINSTANCE.getFeature_Durability());
		
		String brackets = "()%n";
		TextEditorUtil.createWeavingLink(weavingModel, method, brackets, method);
		
		result += indentation + attributeName + potencySeparator + attributeDurability + brackets;
		
		return result;
	}
	
	//Calculates the indendation of text based on the depth in
	//the inheritance tree
	private int getIndentation(EObject eObject){
		int result = 0;
		
		//For the root of the textual visualization nothing is done
		if (eObject == weavingModel.getLinks().get(0).getModelElement())
			return result;
		
		EObject container = eObject.eContainer();
		
		while(container !=  weavingModel.getLinks().get(0).getModelElement().eContainer()){
			result++;
			container = container.eContainer();
		}
		
		return result;
	}
	
	private String getIndentationAsString(int indendation){
		String result = "";
		
		for(int i = 0; i < indendation; i++)
			result += "\t";
			
		return result;
	}
}