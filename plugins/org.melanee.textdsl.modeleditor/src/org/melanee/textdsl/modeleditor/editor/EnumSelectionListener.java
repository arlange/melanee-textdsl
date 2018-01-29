/*******************************************************************************
 * Copyright (c) 2015 University of Mannheim: Chair for Software Engineering
 * All rights reserved. This program and the accompanying materials
 * are made available under the terms of the Eclipse Public License v1.0
 * which accompanies this distribution, and is available at
 * http://www.eclipse.org/legal/epl-v10.html
 *
 * Contributors:
 *    Arne Lange - initial API and implementation and initial documentation
 *******************************************************************************/
package org.melanee.textdsl.modeleditor.editor;

import java.util.ArrayList;
import java.util.List;

import org.eclipse.jface.text.IDocument;
import org.eclipse.jface.text.Position;
import org.eclipse.jface.text.contentassist.ContentAssistant;
import org.eclipse.jface.text.contentassist.IContentAssistProcessor;
import org.eclipse.jface.text.contentassist.IContentAssistant;
import org.eclipse.jface.text.source.Annotation;
import org.eclipse.jface.text.source.IAnnotationModel;
import org.eclipse.jface.text.source.ISourceViewer;
import org.eclipse.swt.custom.CaretEvent;
import org.eclipse.swt.custom.CaretListener;
import org.eclipse.swt.custom.StyledText;
import org.eclipse.swt.events.MouseEvent;
import org.eclipse.swt.events.MouseListener;
import org.melanee.core.models.plm.PLM.Attribute;
import org.melanee.core.models.plm.PLM.Clabject;
import org.melanee.core.models.plm.PLM.Enumeration;
import org.melanee.textdsl.modeleditor.contentassist.processors.EnumContentAssistProcessor;
import org.melanee.textdsl.models.weaving.M2TWeaving.SearchStrategy;
import org.melanee.textdsl.models.weaving.M2TWeaving.TextElement;
import org.melanee.textdsl.models.weaving.M2TWeaving.WeavingLink;
import org.melanee.textdsl.models.weaving.M2TWeaving.WeavingModel;

/**
 * This listener is responsible for placing a rectangle around the current
 * edited attribute
 *
 */
public class EnumSelectionListener implements CaretListener, MouseListener {

	final List<Annotation> enumAnnotations = new ArrayList<Annotation>();
	final IAnnotationModel annotationModel;
	final private WeavingModel weavingModel;
	final ISourceViewer sourceViewer;
	final private MultiLevelModelTextEditor textEditor;

	public EnumSelectionListener(WeavingModel weavingModel,
			ISourceViewer sourceViewer,
			MultiLevelModelTextEditor multiLevelModelTextEditor) {
		this.annotationModel = sourceViewer.getAnnotationModel();
		this.weavingModel = weavingModel;
		this.sourceViewer = sourceViewer;
		this.textEditor = multiLevelModelTextEditor;
	}

	@Override
	public void caretMoved(CaretEvent event) {
		decorateEnum(event.caretOffset, "caretEvent");

	}

	private void decorateEnum(int offset, String eventType) {
		for (Annotation a : enumAnnotations)
			annotationModel.removeAnnotation(a);

		List<TextElement> textElements = weavingModel.findTextElementForOffset(
				offset, SearchStrategy.ENTITY_PREFERRED);

		for (TextElement element : textElements)
			// WeavingLink to Clabject -> no Literal -> Attribute
			if (((WeavingLink) element.eContainer()).getModelElement() instanceof Attribute) {
				Attribute attribute = (Attribute) ((WeavingLink) element
						.eContainer()).getModelElement();
				Clabject clab = null;
				WeavingLink weavingLink = null;
				if (((WeavingLink) element.eContainer()).getModelElement()
						.eContainer() instanceof Clabject) {
					clab = (Clabject) ((WeavingLink) element.eContainer())
							.getModelElement().eContainer();
					weavingLink = (WeavingLink) element.eContainer();
				}
				if (attribute.getEnumeration() != null) {
					Enumeration enumeration = attribute.getEnumeration();
					List<String> enumerationList = enumeration.getLiteral();
					Annotation enumAnnotation = new Annotation(
							"org.melanee.textdsl.modeleditor.enumtype", false,
							"Hello World");
					annotationModel.addAnnotation(
							enumAnnotation,
							new Position(element.getOffset(), element
									.getLength()));
					// if mouseEvent then we move the caret to create a new
					// caret event.
					if (eventType == "mouseEvent") {
						sourceViewer.getTextWidget().setCaretOffset(
								element.getOffset() + element.getLength());
						sourceViewer.getTextWidget().setSelectionRange(
								element.getOffset() + element.getLength(), 0);
						sourceViewer.setRangeIndication(element.getOffset(),
								element.getLength(), true);
						return;
					}
					enumAnnotations.add(enumAnnotation);
					IContentAssistant assistant = getContentAssistant(
							sourceViewer, enumerationList, weavingLink, clab);
					assistant.showPossibleCompletions();
				}
			}
	}

	private IContentAssistant getContentAssistant(ISourceViewer sourceViewer,
			List<String> enumerationList, WeavingLink weavingLink, Clabject clab) {

		ContentAssistant assistant = new ContentAssistant();
		assistant.enableAutoActivation(true);
		assistant.enableAutoInsert(false);
		assistant.install(sourceViewer);

		IContentAssistProcessor processor = new EnumContentAssistProcessor(
				enumerationList, weavingLink, clab, textEditor);

		assistant.setContentAssistProcessor(processor,
				IDocument.DEFAULT_CONTENT_TYPE);
		return assistant;
	}

	@Override
	public void mouseDoubleClick(MouseEvent e) {

	}

	@Override
	public void mouseDown(MouseEvent e) {
	}

	@Override
	public void mouseUp(MouseEvent e) {
		StyledText source = (StyledText) e.getSource();
		int offset = source.getCaretOffset();
		String eventType = "mouseEvent";
		decorateEnum(offset, eventType);
	}

}
