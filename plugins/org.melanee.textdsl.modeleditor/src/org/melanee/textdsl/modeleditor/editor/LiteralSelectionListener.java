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
package org.melanee.textdsl.modeleditor.editor;

import java.util.ArrayList;
import java.util.List;

import org.eclipse.jface.text.Position;
import org.eclipse.jface.text.source.Annotation;
import org.eclipse.jface.text.source.IAnnotationModel;
import org.eclipse.swt.custom.CaretEvent;
import org.eclipse.swt.custom.CaretListener;
import org.melanee.textdsl.models.weaving.M2TWeaving.M2TWeavingPackage;
import org.melanee.textdsl.models.weaving.M2TWeaving.SearchStrategy;
import org.melanee.textdsl.models.weaving.M2TWeaving.TextElement;
import org.melanee.textdsl.models.weaving.M2TWeaving.WeavingLink;
import org.melanee.textdsl.models.weaving.M2TWeaving.WeavingModel;

/**
 * This listener is responsible for changing the background of
 * selected text which is not editable.
 *
 */
public class LiteralSelectionListener implements CaretListener {

	final private WeavingModel weavingModel;
	final List<Annotation> literalAnnotations = new ArrayList<Annotation>();
	final IAnnotationModel annotationModel;
	
	
	public LiteralSelectionListener(WeavingModel weavingModel, IAnnotationModel annotationModel){
		this.weavingModel = weavingModel;
		this.annotationModel = annotationModel;
	}

	@Override
	public void caretMoved(CaretEvent event) {
		//Delete current annotations
		for (Annotation a : literalAnnotations)
			annotationModel.removeAnnotation(a);

		int offset = event.caretOffset;
		List<TextElement> textElements = weavingModel.findTextElementForOffset(offset, SearchStrategy.ENTITY_PREFERRED);
		
		//Add new Annotation for each literal
		for (TextElement element : textElements)
			//parent not trait or expression -> Literal
			if(((WeavingLink)element.eContainer()).eClass() == M2TWeavingPackage.eINSTANCE.getWeavingLink()
					|| ((WeavingLink)element.eContainer()).eClass() == M2TWeavingPackage.eINSTANCE.getExpressionWeavingLink()){
			//if (((WeavingLink)element.eContainer()).getModelElement() instanceof Clabject){
				Annotation literalAnnotation = new Annotation("org.melanee.textdsl.modeleditor.literaltype", false, "Hello World");
				annotationModel.addAnnotation(literalAnnotation, new Position(element.getOffset(), element.getLength()));
				literalAnnotations.add(literalAnnotation);
			}
	}

}
