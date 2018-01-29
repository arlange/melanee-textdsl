/*******************************************************************************
 * Copyright (c) 2012 - 2016 University of Mannheim: Chair for Software Engineering
 * All rights reserved. This program and the accompanying materials
 * are made available under the terms of the Eclipse Public License v1.0
 * which accompanies this distribution, and is available at
 * http://www.eclipse.org/legal/epl-v10.html
 *
 * Contributors:
 *    Ralph Gerbig - initial API and implementation and initial documentation
 *******************************************************************************/
package org.melanee.textdsl.modeleditor;

import java.util.ArrayList;
import java.util.List;

import org.eclipse.emf.ecore.EObject;
import org.eclipse.emf.ecore.util.EcoreUtil;
import org.melanee.core.dsl.service.visualizationsearchalgorithm.IAspectAwareVisualizationSearchAlgorithmHelper;
import org.melanee.core.models.plm.PLM.AbstractDSLVisualizer;
import org.melanee.textdsl.models.definition.textdef.Aspect;
import org.melanee.textdsl.models.definition.textdef.AspectKind;
import org.melanee.textdsl.models.definition.textdef.TextualVisualizationDescriptor;
import org.melanee.textdsl.models.definition.textdef.TextualVisualizer;

public class TextualVisualizationSearchAlgorithmHelper implements IAspectAwareVisualizationSearchAlgorithmHelper {

	private String notation;
	
	public TextualVisualizationSearchAlgorithmHelper(String notation){
		this.notation = notation;
	}
	
	
	@Override
	public boolean isRightFormat(AbstractDSLVisualizer visualizer) {
		return visualizer instanceof TextualVisualizer;
	}

	@Override
	public boolean isAspect(EObject obj) {
		return obj instanceof Aspect;
	}

	@Override
	public EObject getAspectContainingClabject(EObject aspect) {
		return aspect.eContainer().eContainer().eContainer();
	}

	@Override
	public String getCondition(EObject aspect) {
		return ((Aspect)aspect).getCondition();
	}

	@Override
	public String getAspectOrJoinPointName(EObject aspect) {
		if (aspect instanceof Aspect)
			return ((Aspect)aspect).getName();
		if (aspect instanceof TextualVisualizationDescriptor)
			return ((TextualVisualizationDescriptor)aspect).getName();
		return null;
	}

	@Override
	public boolean isAround(EObject aspect) {
		return ((Aspect)aspect).getKind() == AspectKind.AROUND;
	}

	@Override
	public boolean isBefore(EObject aspect) {
		return ((Aspect)aspect).getKind() == AspectKind.BEFORE;
	}

	@Override
	public boolean isAfter(EObject aspect) {
		return ((Aspect)aspect).getKind() == AspectKind.AFTER;
	}

	@Override
	public void merge(EObject aspect, EObject joinPoint) {
		TextualVisualizer textualVisualizer = (TextualVisualizer)joinPoint.eContainer();
		int joinPointIndex = textualVisualizer.getContent().indexOf(joinPoint); 
		
		List<TextualVisualizationDescriptor> copyOfAspectContent = new ArrayList<TextualVisualizationDescriptor>();
		for(EObject l : ((Aspect)aspect).getContent())
			copyOfAspectContent.add((TextualVisualizationDescriptor)l);
		
		if(((Aspect)aspect).getKind().equals(AspectKind.AROUND)){
			textualVisualizer.getContent().remove(joinPoint);
			
			//Add all children of the aspect
			textualVisualizer.getContent().addAll(joinPointIndex, copyOfAspectContent);
		}
		else if(((Aspect)aspect).getKind().equals(AspectKind.BEFORE)){
			textualVisualizer.getContent().addAll(joinPointIndex, copyOfAspectContent);
			
		}
		else if(((Aspect)aspect).getKind().equals(AspectKind.AFTER)){
			textualVisualizer.getContent().addAll(joinPointIndex + 1, copyOfAspectContent);
		}
	}

	@Override
	public boolean isRightNotation(AbstractDSLVisualizer dslVisualizer) {
		boolean isRightNotation = dslVisualizer.getNotation().equals(notation) | this.notation.equals(" ");
		return isRightNotation; 
	}
}
