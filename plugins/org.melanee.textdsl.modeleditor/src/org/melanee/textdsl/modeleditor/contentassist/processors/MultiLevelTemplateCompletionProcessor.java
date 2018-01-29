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
package org.melanee.textdsl.modeleditor.contentassist.processors;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.eclipse.emf.ecore.EObject;
import org.eclipse.jface.text.IDocument;
import org.eclipse.jface.text.IRegion;
import org.eclipse.jface.text.ITextViewer;
import org.eclipse.jface.text.Region;
import org.eclipse.jface.text.contentassist.ICompletionProposal;
import org.eclipse.jface.text.templates.DocumentTemplateContext;
import org.eclipse.jface.text.templates.Template;
import org.eclipse.jface.text.templates.TemplateCompletionProcessor;
import org.eclipse.jface.text.templates.TemplateContextType;
import org.eclipse.jface.text.templates.TemplateProposal;
import org.eclipse.swt.graphics.Image;
import org.melanee.core.dsl.service.visualizationsearchalgorithm.AspectAwareVisualizationSearchAlgorithm;
import org.melanee.core.models.plm.PLM.Clabject;
import org.melanee.core.models.plm.PLM.Connection;
import org.melanee.core.models.plm.PLM.ConnectionEnd;
import org.melanee.core.models.plm.PLM.Element;
import org.melanee.core.models.plm.PLM.PLMPackage;
import org.melanee.core.workbench.interfaces.IVisualizationServiceBase;
import org.melanee.textdsl.modeleditor.TextualVisualizationSearchAlgorithmHelper;
import org.melanee.textdsl.modeleditor.contentassist.MultiLevelDocumentTemplateContext;
import org.melanee.textdsl.modeleditor.contentassist.MultiLevelTemplateContextType;
import org.melanee.textdsl.modeleditor.contentassist.proposals.MultiLevelModelClabjectConnectionTemplateProposal;
import org.melanee.textdsl.modeleditor.contentassist.proposals.MultiLevelModelClabjectInstantiationTemplateProposal;
import org.melanee.textdsl.modeleditor.contentassist.proposals.MultiLevelModelLinguisticInstantiationTemplateProposal;
import org.melanee.textdsl.modeleditor.contentassist.templates.DSLClabjectBaseTemplate;
import org.melanee.textdsl.modeleditor.contentassist.templates.DSLClabjectConnectionTemplate;
import org.melanee.textdsl.modeleditor.contentassist.templates.DSLClabjectInstantiationTemplate;
import org.melanee.textdsl.modeleditor.contentassist.templates.DSLLinguisticTemplate;
import org.melanee.textdsl.modeleditor.editor.MultiLevelModelTextEditor;
import org.melanee.textdsl.models.definition.textdef.ConnectionValue;
import org.melanee.textdsl.models.definition.textdef.Literal;
import org.melanee.textdsl.models.definition.textdef.TextualVisualizationDescriptor;
import org.melanee.textdsl.models.definition.textdef.TextualVisualizer;
import org.melanee.textdsl.models.weaving.M2TWeaving.TextElement;
import org.melanee.textdsl.models.weaving.M2TWeaving.TraitWeavingLink;
import org.melanee.textdsl.models.weaving.M2TWeaving.WeavingLink;
import org.melanee.textdsl.models.weaving.M2TWeaving.WeavingModel;
import org.melanee.textdsl.models.weaving.M2TWeaving.WeavingModelContent;

public class MultiLevelTemplateCompletionProcessor extends TemplateCompletionProcessor {

	final private WeavingModel weavingModel;
	final private MultiLevelModelTextEditor textEditor;

	public MultiLevelTemplateCompletionProcessor(WeavingModel weavingModel, MultiLevelModelTextEditor textEditor) {
		this.weavingModel = weavingModel;
		this.textEditor = textEditor;
	}

	@Override
	protected Template[] getTemplates(String contextTypeId) {
		return null;
	}

	@Override
	protected TemplateContextType getContextType(ITextViewer viewer, IRegion region) {
		return new MultiLevelTemplateContextType();
	}

	@Override
	protected Image getImage(Template template) {
		return null;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see org.eclipse.jface.text.templates.TemplateCompletionProcessor#
	 * computeCompletionProposals(org.eclipse.jface.text.ITextViewer, int) this
	 * method gets the created DSLTemplates in order to show them in the content
	 * proposal widget
	 */
	@Override
	public ICompletionProposal[] computeCompletionProposals(ITextViewer viewer, int offset) {

		Set<DSLClabjectBaseTemplate> templates = getDSLTemplates(viewer, offset);
		
		ICompletionProposal[] proposals = null;
		if (templates.size() == 0) {
			proposals = new ICompletionProposal[templates.size() + 1];
		} else {
			proposals = new ICompletionProposal[templates.size()];
		}
		int i = 0;
		if (templates.size() == 0) {
			Template template = new Template("no syntax defined for content",
					IDocument.DEFAULT_CONTENT_TYPE, "", "",
					true);
			DocumentTemplateContext context = new DocumentTemplateContext(
					new MultiLevelTemplateContextType(), viewer.getDocument(),
					offset, 0);
			TemplateProposal proposal = new TemplateProposal(template, context, viewer.getVisibleRegion(), null);
			proposals[0] = proposal;
		} else {
			for (DSLClabjectBaseTemplate template : templates) {
				Template t = null;
				//Instantiate an ontological type
				if(template instanceof DSLClabjectInstantiationTemplate){
					DSLClabjectInstantiationTemplate instantiationTemplate = (DSLClabjectInstantiationTemplate)template;
					t = new Template(instantiationTemplate.getTypeConnectionEnd(), instantiationTemplate.getTypeClabject().represent(), //TODO: For linguistic represent -> name
							MultiLevelTemplateContextType.CONTEXT_TYPE, "", true);
					DocumentTemplateContext context = new MultiLevelDocumentTemplateContext(new MultiLevelTemplateContextType(),
							viewer.getDocument(), offset, 0);
					TemplateProposal proposal = new MultiLevelModelClabjectInstantiationTemplateProposal(t, context, new Region(offset, 0),
							null, 100, instantiationTemplate.getTypeClabject(), instantiationTemplate.getTypeConnection(),
							instantiationTemplate.getContainerClabject(), instantiationTemplate.getEditedModelElementWeavingLink(),
							instantiationTemplate.getEditedTextElement(), textEditor);
					proposals[i++] = proposal;
				}
				//instantiate a connection
				else if(template instanceof DSLClabjectConnectionTemplate){
					DSLClabjectConnectionTemplate connectionTemplate = (DSLClabjectConnectionTemplate)template;
					t = new Template(connectionTemplate.getTypeConnectionEnd(), connectionTemplate.getTargetClabject().represent(), //TODO: For linguistic represent -> name
							MultiLevelTemplateContextType.CONTEXT_TYPE, "", true);
					DocumentTemplateContext context = new MultiLevelDocumentTemplateContext(new MultiLevelTemplateContextType(),
							viewer.getDocument(), offset, 0);
					TemplateProposal proposal = new MultiLevelModelClabjectConnectionTemplateProposal(t, context, new Region(offset, 0),
							null, 100, connectionTemplate.getTargetClabject(), connectionTemplate.getTypeConnection(),
							connectionTemplate.getContainerClabject(), connectionTemplate.getEditedModelElementWeavingLink(),
							connectionTemplate.getEditedTextElement(), textEditor);
					proposals[i++] = proposal;
				}
				//Instantiate a linguistic type
				else if(template instanceof DSLLinguisticTemplate){
					DSLLinguisticTemplate linguisticTemplate = (DSLLinguisticTemplate)template;
					t = new Template(linguisticTemplate.getTypeEClass().getName(), "Linguistic Type",
							MultiLevelTemplateContextType.CONTEXT_TYPE, "", true);
					DocumentTemplateContext context = new MultiLevelDocumentTemplateContext(new MultiLevelTemplateContextType(),
							viewer.getDocument(), offset, 0);
					TemplateProposal proposal = new MultiLevelModelLinguisticInstantiationTemplateProposal(t, context, new Region(offset, 0),
							null, 100, linguisticTemplate.getTypeEClass(),
							linguisticTemplate.getContainerClabject(), linguisticTemplate.getEditedModelElementWeavingLink(),
							linguisticTemplate.getEditedTextElement(), textEditor);
					proposals[i++] = proposal;
				}
			}
		}

		return proposals;
	}


	/**
	 * @param viewer
	 * @param offset
	 * @return
	 */
	private Set<DSLClabjectBaseTemplate> getDSLTemplates(ITextViewer viewer, int offset) {

		List<TextElement> allEditedTextElements = weavingModel.findTextElementForOffset(offset);
		
		TextElement editedTextElement;
		
		//not supported yet
		if(allEditedTextElements.size() != 1)
			editedTextElement = getBestEditedTextElement(allEditedTextElements);
		else
			editedTextElement = allEditedTextElements.get(0);
		
		//no text element for editing was found
		if(editedTextElement == null)
			return new LinkedHashSet<DSLClabjectBaseTemplate>();
		
		WeavingLink editedModelElementWeavingLink = (WeavingLink)editedTextElement.eContainer();
		
		//Can only instantiate in clabjects
		if(! (editedModelElementWeavingLink.getModelElement() instanceof Clabject))
			return new LinkedHashSet<DSLClabjectBaseTemplate>();
		
		Clabject editedClabject = (Clabject)editedModelElementWeavingLink.getModelElement();
		
		WeavingLink containerWeavingLink = (WeavingLink)editedModelElementWeavingLink.eContainer();
		Clabject containerClabject = (Clabject)containerWeavingLink.getModelElement();
		
		
		//if a trait is edited nothing is done
		if(editedModelElementWeavingLink instanceof TraitWeavingLink)
			return new LinkedHashSet<DSLClabjectBaseTemplate>();
		
		Map<ConnectionEnd, List<Clabject>> instantiableClabjects = null;
		//Instantation of connection of entities?
		boolean isInstantiation = true;
		
		//****************************************
		//A connection is edited
		//-> add connections as proposals
		//****************************************
		if(editedClabject instanceof Connection){
			instantiableClabjects = getInstantiableConnections(editedModelElementWeavingLink, editedTextElement, editedClabject);
			isInstantiation = false;
		}
		
		//****************************************
		//No connection is edited
		//-> add elements for instantiation
		//****************************************
		//if the textelement is the last, then the container is checked for instantiable clabjects
		else if(editedModelElementWeavingLink.getChildren().indexOf(editedTextElement) == editedModelElementWeavingLink.getChildren().size() -1)
			instantiableClabjects = getInstantiableClabjectsFromContainer(containerWeavingLink, editedModelElementWeavingLink, containerClabject);
		//if invoked in a clabject, it is searched for content to be instantiated
		else{
			instantiableClabjects = getInstantiableClabjects(editedModelElementWeavingLink, editedTextElement, editedClabject);
			//The instantiated clabjects shall be contained in the edited clabject
			containerClabject = editedClabject;
		}
		
		//nothing found for instantiation
		if(instantiableClabjects == null)
			return new LinkedHashSet<DSLClabjectBaseTemplate>();
		
		if(isInstantiation){
			Set<DSLClabjectBaseTemplate> results = new LinkedHashSet<DSLClabjectBaseTemplate>();
			
			results.addAll(getTemplatesForClabjectInstantiation(instantiableClabjects, editedClabject, containerClabject, editedModelElementWeavingLink, editedTextElement));
			
			//In GPL mode the linguistic types have to added for instantiation
			String notation = AspectAwareVisualizationSearchAlgorithm.searchNotationForElement(containerClabject, IVisualizationServiceBase.FORMAT_TEXT);
			if(IVisualizationServiceBase.NOTATION_LML.equals(notation)){
				DSLLinguisticTemplate attributeTemplate = new DSLLinguisticTemplate(PLMPackage.eINSTANCE.getAttribute(), containerClabject, editedTextElement, editedModelElementWeavingLink);
				DSLLinguisticTemplate methodTemplate = new DSLLinguisticTemplate(PLMPackage.eINSTANCE.getMethod(), containerClabject, editedTextElement, editedModelElementWeavingLink);
				DSLLinguisticTemplate entityTemplate = new DSLLinguisticTemplate(PLMPackage.eINSTANCE.getEntity(), containerClabject, editedTextElement, editedModelElementWeavingLink);
				DSLLinguisticTemplate connectionTemplate = new DSLLinguisticTemplate(PLMPackage.eINSTANCE.getConnection(), containerClabject, editedTextElement, editedModelElementWeavingLink);
				DSLLinguisticTemplate inheritanceTemplate = new DSLLinguisticTemplate(PLMPackage.eINSTANCE.getInheritance(), containerClabject, editedTextElement, editedModelElementWeavingLink);
				
				results.addAll(Arrays.asList(attributeTemplate, methodTemplate, entityTemplate, connectionTemplate, inheritanceTemplate));
				
			}
			return results;
		}
		
		return getTemplatesForConnections(instantiableClabjects, editedClabject, containerClabject, editedModelElementWeavingLink, editedTextElement);

	}
	
	/**
	 * Returns all templates for instantiating new clabjects in container
	 * 
	 * @param instantiableClabjects
	 * @param editedClabject
	 * @param containerClabject
	 * @param editedModelElementWeavingLink
	 * @param editedTextElement
	 * @return
	 */
	private Set<DSLClabjectBaseTemplate> getTemplatesForClabjectInstantiation(Map<ConnectionEnd, List<Clabject>> instantiableClabjects, Clabject editedClabject, Clabject containerClabject, WeavingLink editedModelElementWeavingLink, TextElement editedTextElement){
		Set<DSLClabjectBaseTemplate> result = new LinkedHashSet<DSLClabjectBaseTemplate>();

		// iterate over each Praticipant (Connection end)
		for (ConnectionEnd c : instantiableClabjects.keySet()) {
			//All direct types which are instance of the instantiable clabject can be instantiated
			for (Clabject instantiableClabject : editedClabject.getDirectTypes()){
				// iterate over each entry for the praticipant. when the
				// participant has subclasses then they will be in there too
				// @see getTypesForInstantiation()
				for (Clabject clab : instantiableClabjects.get(c)) {
					DSLClabjectInstantiationTemplate template = new DSLClabjectInstantiationTemplate(clab, c.getConnection(), c.getMoniker(),
							containerClabject, editedTextElement, editedModelElementWeavingLink);
					if (!(templateAlreadyinCollection(result, template)))
						result.add(template);

				}
			}
		}
		
		return result;
	}

	/**
	 * Returns all templates for creating connections between two clabjects
	 * 
	 * @param instantiableClabjects
	 * @param editedClabject
	 * @param containerClabject
	 * @param editedModelElementWeavingLink
	 * @param editedTextElement
	 * @return
	 */
	private Set<DSLClabjectBaseTemplate> getTemplatesForConnections(Map<ConnectionEnd, List<Clabject>> instantiableClabjects, Clabject editedClabject, Clabject containerClabject, WeavingLink editedModelElementWeavingLink, TextElement editedTextElement){
		Set<DSLClabjectBaseTemplate> result = new LinkedHashSet<DSLClabjectBaseTemplate>();
		
		// iterate over each connection end
		for (ConnectionEnd c : instantiableClabjects.keySet()) {
			//
			for (Clabject connectableClabject : c.getDestination().getClassificationTreeAsType()){
				if(connectableClabject.getLevel() == editedClabject.getLevel()){
					DSLClabjectConnectionTemplate template = new DSLClabjectConnectionTemplate(connectableClabject, c.getConnection(), c.getMoniker(),
							containerClabject, editedTextElement, editedModelElementWeavingLink);
					if (!(templateAlreadyinCollection(result, template)))
						result.add(template);
				}
			}
		}
		
		return result;
	}
	
	/**
	 * Retrieves the best fitting text element in case that more than
	 * one text element is found for a offset. Best refers to having
	 * the best chance to get a result for code completion.
	 * 
	 * @param possibleTextElements the set of possible text elements.
	 * 			Can at maximum contain two elements in case the cursor is
	 * 			placed between two elements.
	 * @return
	 */
	private TextElement getBestEditedTextElement(List<TextElement> possibleTextElements){
		
		if(possibleTextElements.size() == 0)
			return null;
		
		if(possibleTextElements.size() == 1)
			return possibleTextElements.get(0);
		
		//This should never happen
		if(possibleTextElements.size() > 2)
			return null;
		
		//Do both text elements have the same parent?
		//-> return second element as new element will be placed after
		//last element. e.g. |name||,| is the input, then then the new
		//element is placed after ",".
		if(possibleTextElements.get(0).eContainer() == possibleTextElements.get(1).eContainer())
			return possibleTextElements.get(1);
		
		//Different parent but only one has a connection,
		//-> choose the connection because this contributes
		//	to the code completion
		if(possibleTextElements.get(0).eContainer() == possibleTextElements.get(1).eContainer())
			if(((WeavingLink)possibleTextElements.get(0).eContainer()).getModelElement() instanceof Connection)
				return possibleTextElements.get(0); 
			else
				return possibleTextElements.get(1);
		
		//in all other places return the first element
		//because it is assumed that the modeler intents
		//to append something to the first element
		return possibleTextElements.get(0);
	}

	/**
	 * Finds clabjects which can be instantiated within the currentluy edited clabject.
	 * 
	 * An example is when the cursor is placed in an departement and employees
	 * shall be added to this department. 
	 * 
	 * @param editedModelElementWeavingLink weaving link of the currently edited model element
	 * @param editedTextElement the text element where the cursor is placed 
	 * @param editedClabject the edited clabject, serving as container
	 * @return all in the edited model element instantiable clabjects
	 */
	private Map<ConnectionEnd, List<Clabject>> getInstantiableClabjects(WeavingLink editedModelElementWeavingLink, TextElement editedTextElement, Clabject editedClabject) {
		String notation = AspectAwareVisualizationSearchAlgorithm.searchNotationForElement(editedClabject, IVisualizationServiceBase.FORMAT_TEXT);
		AspectAwareVisualizationSearchAlgorithm visualizationSearchAlgorithm = new AspectAwareVisualizationSearchAlgorithm(new TextualVisualizationSearchAlgorithmHelper(notation));
		TextualVisualizer visualizer = (TextualVisualizer)visualizationSearchAlgorithm.search(editedClabject, true);
		
		int relativeOffset = calculateRelativeOffset(editedModelElementWeavingLink, editedTextElement);
		
		return getDSLTypesForInstantiation(visualizer, relativeOffset, editedClabject, visualizationSearchAlgorithm);
	}

	/**
	 * Retrieves connections for instantiation. 
	 * 
	 * @param editedModelElementWeavingLink editedModelElementWeavingLink weaving link of the currently edited model element
	 * @param editedTextElement the text element where the cursor is placed 
	 * @param editedClabject the edited clabject, serving as container
	 * @return all connection which can be added at the current location
	 */
	private Map<ConnectionEnd, List<Clabject>> getInstantiableConnections(WeavingLink editedModelElementWeavingLink,
			TextElement editedTextElement, Clabject editedClabject) {
		String notation = AspectAwareVisualizationSearchAlgorithm.searchNotationForElement(editedClabject, IVisualizationServiceBase.FORMAT_TEXT);
		AspectAwareVisualizationSearchAlgorithm visualizationSearchAlgorithm = new AspectAwareVisualizationSearchAlgorithm(new TextualVisualizationSearchAlgorithmHelper(notation));
		
		//Connections are rendered as part of their connected entity
		WeavingLink entityWeavingLink = (WeavingLink)editedModelElementWeavingLink.eContainer();
		Clabject entity = (Clabject)entityWeavingLink.getModelElement();
		
		TextualVisualizer visualizer = (TextualVisualizer)visualizationSearchAlgorithm.search(entity, true);
		
		int relativeOffset = calculateRelativeOffset(entityWeavingLink, editedModelElementWeavingLink);
		
		return getDSLTypesForInstantiation(visualizer, relativeOffset, entity, visualizationSearchAlgorithm);
	}
	
	/**
	 * This operation is called to find every clabject which can be instantiated in the container
	 * of the currently edited clabject. This is used to instantiate containment connections.
	 * 
	 * An example usage is if new employees are added to a department and the cursor is
	 * placed after an employee. The employee is edited but instantiation shall be done
	 * in the department.
	 * 
	 * @param containerWeavingLink weaving link to the container in which the new clabject is instantiated
	 * @param editedWeavingLink the model element where the cursor is currently placed
	 * @param containerdClabject the clabject containing the editedWeaingLink target
	 * @return all in a container instantiable clabjects
	 */
	private Map<ConnectionEnd, List<Clabject>> getInstantiableClabjectsFromContainer(WeavingLink containerWeavingLink, WeavingLink editedWeavingLink, Clabject containerdClabject) {
		Element editedElement = (Element)containerWeavingLink.getModelElement();

		//In GPL mode the textual visualizer is null
		TextualVisualizer visualizer = null;
		AspectAwareVisualizationSearchAlgorithm visualizationSearchAlgorithm = null;
		
		String notation = AspectAwareVisualizationSearchAlgorithm.searchNotationForElement(editedElement, IVisualizationServiceBase.FORMAT_TEXT);
		
		if(!(IVisualizationServiceBase.NOTATION_LML.equals(notation))){
			visualizationSearchAlgorithm = new AspectAwareVisualizationSearchAlgorithm(new TextualVisualizationSearchAlgorithmHelper(notation));
			visualizer = (TextualVisualizer)visualizationSearchAlgorithm.search(editedElement, true);
			int relativeOffset = calculateRelativeOffset(containerWeavingLink, editedWeavingLink);
			return getDSLTypesForInstantiation(visualizer, relativeOffset, containerdClabject, visualizationSearchAlgorithm);
		}
		else
			return getGPLTypesForInstantiation(containerdClabject);
	}

	private boolean templateAlreadyinCollection(Set<DSLClabjectBaseTemplate> set, DSLClabjectBaseTemplate template) {
		for (DSLClabjectBaseTemplate setTemplate : set)
			if (setTemplate.equals(template))
				return true;

		return false;
	}

	/**
	 * The relative offset BEFORE the TextElement on which the content assist
	 * was invoked.
	 * 
	 * @param start
	 * @param elementToSearch
	 * @return
	 */
	private int calculateRelativeOffset(WeavingLink start, WeavingModelContent elementToSearch) {
		int relativeOffset = 0;

		for (EObject current : start.eContents())
			if (current == elementToSearch)
				return relativeOffset;
			else if (current instanceof TextElement)
				relativeOffset += ((TextElement) current).getLengthTrimmed();
			else
				continue;

		return relativeOffset;
	}

	/**
	 * This method first searches the dsl visualizer for a connection value at the relative offset
	 * in the visualizer. The moniker of this connection value is then used to find all via this
	 * moniker connected clabjects which are instantiable
	 * 
	 * @param visualizer
	 * @param relativeOffset
	 * @param containerClabject
	 * @param visualizationSearchAlgorithm
	 * 
	 * @return
	 */
	private Map<ConnectionEnd, List<Clabject>> getDSLTypesForInstantiation(TextualVisualizer visualizer, int relativeOffset, Clabject containerClabject, AspectAwareVisualizationSearchAlgorithm visualizationSearchAlgorithm) {
		Map<ConnectionEnd, List<Clabject>> result = new HashMap<ConnectionEnd, List<Clabject>>();
		int currentOffset = 0;
		Literal visualizingLiteral = null;

		// First find literal for offset in the visualizer
		for (TextualVisualizationDescriptor descriptor : visualizer.getContent()) {
			if (descriptor instanceof Literal)
				// Interested in length without spaces and line breaks
				currentOffset += String.format(((Literal) descriptor).getLiteral()).trim().length();

			//The descriptor can be an expression of attribute as these counted 0
			//in the relative offset calculation -> go on until connection
			
			if (currentOffset >= relativeOffset) {
				visualizingLiteral = (Literal) descriptor;
				break;
			}
		}

		if (visualizingLiteral == null) {
			return result;
		}

		// Find next reference immediately AFTER the literal
		TextualVisualizationDescriptor connectionValueDescriptor = null;

		//Search from the literal until a connection value, there could be attributes and expressions on the way
		for(int i = visualizer.getContent().indexOf(visualizingLiteral); i < visualizer.getContent().size(); i++){
			if(visualizer.getContent().get(i) instanceof ConnectionValue){
				connectionValueDescriptor = visualizer.getContent().get(i);
				break;
			}
		}
		
		if (connectionValueDescriptor == null)
			return result;

		String moniker = ((ConnectionValue)connectionValueDescriptor).getConnectionEnd().getMoniker();
		//Clabject clabject = (Clabject) visualizer.getContainingPLMElement();
		ConnectionValue originalConnectionValue = (ConnectionValue)visualizationSearchAlgorithm.findOriginalVisualizationDescriptorForMergedVisualizationDescriptor(connectionValueDescriptor);
		Clabject clabject = (Clabject)originalConnectionValue.getContainingPLMElement();
		List<ConnectionEnd> navigations = clabject.getAllNavigationsForMoniker(moniker);
		if (navigations.size() == 0)
			return result;

		/*
		 * this for loop creates a rather complicated structure. this was an
		 * easy out solution, but it works so far. the result is a HashMap;
		 * the key is the participation of the clabject and the value is a
		 * List with the clabject itself and all subtypes of the clabject.
		 * For all elements the following must hold true: the potency has to
		 * greater than 0 or -1.
		 */
		for (ConnectionEnd r : navigations){
			getInstantiableTypesForConnectionEnd(containerClabject, result, r);
		}

		return result;
	}
	
	/**
	 * This method searches all navigations of the container clabject's type for
	 * instantiable clabjects
	 * 
	 * @param visualizer
	 * @param relativeOffset
	 * @param containerClabject
	 * @param visualizationSearchAlgorithm
	 * 
	 * @return
	 */
	private Map<ConnectionEnd, List<Clabject>> getGPLTypesForInstantiation(Clabject containerClabject) {
		Map<ConnectionEnd, List<Clabject>> result = new HashMap<ConnectionEnd, List<Clabject>>();

		List<Clabject> containerTypes = containerClabject.getTypes();
		
		for(Clabject type : containerTypes)
			for(ConnectionEnd c : type.getAllNavigations())
				getInstantiableTypesForConnectionEnd(containerClabject, result, c);
		
		return result;
	}
	
	private void getInstantiableTypesForConnectionEnd(Clabject containerClabject, Map<ConnectionEnd, List<Clabject>> result, ConnectionEnd r) {
		List<Connection> typeLevelConnections = new ArrayList<Connection>();
		List<Clabject> containerDirectTypes = containerClabject.getDirectTypes();
		
		//Find all connections which are one level above the container
		List<Clabject> candidateConnections = new ArrayList<Clabject>(r.getConnection().getClassificationTreeAsType());
		candidateConnections.add(r.getConnection());
		for(Clabject typeConnection : candidateConnections)
			if(containerClabject.getLevel().getClassifyingLevel() == typeConnection.getLevel())
			{
				for(ConnectionEnd connectionEnd : ((Connection)typeConnection).getConnectionEnd())
					if(containerDirectTypes.contains(connectionEnd.getDestination()))
						typeLevelConnections.add((Connection)typeConnection);
			}
		
		
		//Get the connection ends from the type level connection
		List<ConnectionEnd> typeLevelConnectionEnds = new ArrayList<ConnectionEnd>();
		for(Connection connection : typeLevelConnections){
			for(ConnectionEnd connectionEnd : connection.getConnectionEnd())
				if(connectionEnd.getMoniker() != null
						&& connectionEnd.getMoniker().equals(r.getMoniker()))
					typeLevelConnectionEnds.add(connectionEnd);
		}
		
		for(ConnectionEnd connectionEnd : typeLevelConnectionEnds){
			List<Clabject> clabjectList = new ArrayList<Clabject>();
			if (connectionEnd.getDestination().getPotency() > 0 || connectionEnd.getDestination().getPotency() == -1) {
				clabjectList.add(connectionEnd.getDestination());
				result.put(connectionEnd, clabjectList);
			}
			if (connectionEnd.getDestination().getSubtypes().size() != 0) {
				for (Clabject clab : connectionEnd.getDestination().getSubtypes()) {
					if (clab.getPotency() > 0 || clab.getPotency() == -1) {
						clabjectList.add(clab);
					}
				}
			}
			result.put(connectionEnd, clabjectList);
		}
	}
}