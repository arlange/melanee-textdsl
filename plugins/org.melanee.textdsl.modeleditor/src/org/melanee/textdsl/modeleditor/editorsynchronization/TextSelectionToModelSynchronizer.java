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

import org.eclipse.emf.ecore.EObject;
import org.eclipse.gmf.runtime.diagram.ui.editparts.IGraphicalEditPart;
import org.eclipse.gmf.runtime.emf.core.util.EMFCoreUtil;
import org.eclipse.swt.custom.CaretEvent;
import org.eclipse.swt.custom.CaretListener;
import org.eclipse.ui.IEditorPart;
import org.eclipse.ui.IEditorReference;
import org.eclipse.ui.PlatformUI;
import org.melanee.core.modeleditor.edit.parts.Connection2EditPart;
import org.melanee.core.modeleditor.edit.parts.ConnectionEditPart;
import org.melanee.core.modeleditor.edit.parts.ConnectionEndEditPart;
import org.melanee.core.modeleditor.edit.parts.Entity2EditPart;
import org.melanee.core.modeleditor.edit.parts.EntityEditPart;
import org.melanee.core.modeleditor.edit.parts.LevelEditPart;
import org.melanee.core.modeleditor.part.PLMDiagramEditor;
import org.melanee.core.models.plm.PLM.Attribute;
import org.melanee.core.models.plm.PLM.Clabject;
import org.melanee.core.models.plm.PLM.ConnectionEnd;
import org.melanee.core.models.plm.PLM.Element;
import org.melanee.core.models.plm.PLM.Level;
import org.melanee.textdsl.models.weaving.M2TWeaving.TextElement;
import org.melanee.textdsl.models.weaving.M2TWeaving.WeavingLink;
import org.melanee.textdsl.models.weaving.M2TWeaving.WeavingModel;

public class TextSelectionToModelSynchronizer implements CaretListener {
	
	final private WeavingModel weavingModel;
	
	public TextSelectionToModelSynchronizer(WeavingModel weavingModel){
		this.weavingModel = weavingModel;
	}

	@Override
	public void caretMoved(CaretEvent event) {

		int offSet = event.caretOffset;
		
		List<TextElement> textElements = weavingModel.findTextElementForOffset(offSet);
		
		if (textElements.size() == 0)
			return;
		
		TextElement textElement = textElements.get(0);
		WeavingLink weavingLink = (WeavingLink)textElement.eContainer();
		EObject elementToSelect;
		
		if (weavingLink.getModelElement() instanceof Attribute)
			//DSL mode
			if(((WeavingLink)weavingLink.eContainer()).getModelElement() instanceof Clabject)
				elementToSelect = ((WeavingLink)weavingLink.eContainer()).getModelElement();
			//PDL mode
			else
				elementToSelect = ((WeavingLink)weavingLink.eContainer().eContainer()).getModelElement();
		else if (weavingLink.getModelElement() instanceof ConnectionEnd)
			elementToSelect = ((WeavingLink)weavingLink.eContainer()).getModelElement();
		else if (weavingLink.getModelElement() instanceof Clabject
					|| weavingLink.getModelElement() instanceof Level)
			elementToSelect = (Element)weavingLink.getModelElement();
		else
			return;
		
		if (elementToSelect.eResource() == null)
			return;
		
		String fileName = elementToSelect.eResource().getURI().lastSegment();
		IEditorReference editorReference = null;
		for (IEditorReference reference : PlatformUI.getWorkbench().getActiveWorkbenchWindow().getActivePage().getEditorReferences())
			if (reference.getPartName().equals(fileName.replaceAll("%20", " "))){
				editorReference = reference;
				break;
			}
		
		if (editorReference == null)
			return;
		
		IEditorPart editorPart = editorReference.getEditor(true);
		
		if (! (editorPart instanceof PLMDiagramEditor) )
			return;
		
		PLMDiagramEditor plmDiagramEditor = (PLMDiagramEditor)editorPart;
		
		
		List editParts = plmDiagramEditor.getDiagramGraphicalViewer().findEditPartsForElement(EMFCoreUtil.getProxyID(elementToSelect), EntityEditPart.class);
		editParts = plmDiagramEditor.getDiagramGraphicalViewer().findEditPartsForElement(EMFCoreUtil.getProxyID(elementToSelect), IGraphicalEditPart.class);
		
		//In case of connection ends for containment it can happen that
		//these are not vissible, hence select the container
		if (editParts.size() == 0
				&& elementToSelect instanceof ConnectionEnd){
			elementToSelect = ((WeavingLink)weavingLink.eContainer().eContainer()).getModelElement();
			editParts = plmDiagramEditor.getDiagramGraphicalViewer().findEditPartsForElement(EMFCoreUtil.getProxyID(elementToSelect), IGraphicalEditPart.class);
		}
		if (editParts.size() == 0)
			return;
		
//		if (editParts.size() == 0)
//			editParts = plmDiagramEditor.getDiagramGraphicalViewer().findEditPartsForElement(EMFCoreUtil.getProxyID(elementToSelect), Entity2EditPart.class);
//		if (editParts.size() == 0)
//			editParts = plmDiagramEditor.getDiagramGraphicalViewer().findEditPartsForElement(EMFCoreUtil.getProxyID(elementToSelect), ConnectionEditPart.class);
//		if (editParts.size() == 0)
//			editParts = plmDiagramEditor.getDiagramGraphicalViewer().findEditPartsForElement(EMFCoreUtil.getProxyID(elementToSelect), Connection2EditPart.class);
//		if (editParts.size() == 0)
//			editParts = plmDiagramEditor.getDiagramGraphicalViewer().findEditPartsForElement(EMFCoreUtil.getProxyID(elementToSelect), ConnectionEndEditPart.class);
//		if (editParts.size() == 0)
//			editParts = plmDiagramEditor.getDiagramGraphicalViewer().findEditPartsForElement(EMFCoreUtil.getProxyID(elementToSelect), LevelEditPart.class);
//		if (editParts.size() == 0)
//			return;
		
		IGraphicalEditPart editPart = (IGraphicalEditPart)editParts.get(0);
		plmDiagramEditor.getDiagramGraphicalViewer().select(editPart);
		plmDiagramEditor.getDiagramGraphicalViewer().reveal(editPart);
	}

}
