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
package org.melanee.textdsl.modeleditor.editor;

import org.eclipse.core.resources.IResource;
import org.eclipse.core.resources.IResourceChangeEvent;
import org.eclipse.core.resources.ResourcesPlugin;
import org.eclipse.emf.transaction.util.TransactionUtil;
import org.eclipse.jface.text.ITextViewerExtension;
import org.eclipse.swt.SWT;
import org.eclipse.swt.custom.StyledText;
import org.eclipse.swt.widgets.Composite;
import org.eclipse.ui.editors.text.TextEditor;
import org.melanee.textdsl.modeleditor.editor.sourceviewerconfiguration.MultiLevelModelViewerConfiguration;
import org.melanee.textdsl.modeleditor.editor.sourceviewerconfiguration.MultilevelColorProvider;
import org.melanee.textdsl.modeleditor.editorsynchronization.CaretOffsetCorrector;
import org.melanee.textdsl.modeleditor.editorsynchronization.ModelToTextSynchronizer;
import org.melanee.textdsl.modeleditor.editorsynchronization.TextSelectionToModelSynchronizer;
import org.melanee.textdsl.modeleditor.editorsynchronization.TextToModelSynchronizer;
import org.melanee.textdsl.models.weaving.M2TWeaving.WeavingModel;

public class MultiLevelModelTextEditor extends TextEditor {

	public final static String ID = "org.melanee.textdsl.modeleditor";

	final private MultilevelColorProvider multilevelColorProvider;
	final private WeavingModel weavingModel;
	final private IResource resource;
	
	private MarkerAnnotationSynchronizer markerAnnotationSynchronizer;

	private int caretOffsetDelta = 0;
	
	public WeavingModel getWeavingModel() {
		return weavingModel;
	}
	
	/**
	 * Gets the offset by which the caret offset shall
	 * be corrected.
	 * 
	 * @return
	 */
	public int getCaretOffsetDelta(){
		return caretOffsetDelta;
	}
	
	/**
	 * Sets the offset by which the caret offset shall
	 * be corrected
	 * 
	 * @param value
	 * @return
	 */
	public void setCaretOffsetDelta(int value){
		caretOffsetDelta = value;
	}
	
	public MultiLevelModelTextEditor() {
		super();

		weavingModel = MultiLevelModelEditorInput.LatestInstance
				.getWeavingModel();

		// Find the platform resource for the currently edited file
		resource = ResourcesPlugin
				.getWorkspace()
				.getRoot()
				.findMember(
						MultiLevelModelEditorInput.LatestInstance
								.getElementToEdit().eResource().getURI()
								.toPlatformString(true));

		multilevelColorProvider = new MultilevelColorProvider();
		setSourceViewerConfiguration(new MultiLevelModelViewerConfiguration(
				multilevelColorProvider, this));

		setDocumentProvider(new MultiLevelModelDocumentProvider());
	}

	@Override
	public void dispose() {
		multilevelColorProvider.dispose();
		resource.getWorkspace().removeResourceChangeListener(
				markerAnnotationSynchronizer);
		super.dispose();
	}

	@Override
	public void createPartControl(Composite parent) {
		super.createPartControl(parent);

		markerAnnotationSynchronizer = new MarkerAnnotationSynchronizer(
				resource, getWeavingModel(), getDocumentProvider(), getEditorInput());
		resource.getWorkspace().addResourceChangeListener(
				markerAnnotationSynchronizer, IResourceChangeEvent.POST_CHANGE);

		// Synchronization from model to text
		TransactionUtil.getEditingDomain(
				MultiLevelModelEditorInput.LatestInstance.getElementToEdit())
				.addResourceSetListener(
						new ModelToTextSynchronizer(getWeavingModel(), this,
								getDocumentProvider().getDocument(
										getEditorInput())));

		// Synchronization from text to model
		((ITextViewerExtension) getSourceViewer())
				.appendVerifyKeyListener(new TextInputVerifyer(
						getSourceViewer(), this));

		// Cannot use IReconcilingStrategy and IReconcilingStrategy extension
		// because dirty regions
		// of model elements which are inserted through text editor.
		getSourceViewer().addTextListener(
				new TextToModelSynchronizer(getSourceViewer(), getWeavingModel(),
						this));

		getSourceViewer().getTextWidget().addCaretListener(
				new TextSelectionToModelSynchronizer(getWeavingModel()));
		// getSourceViewer().getSelectionProvider().addSelectionChangedListener(new
		// LiteralSelectionListener(weavingModel,
		// getSourceViewer().getAnnotationModel()));
		getSourceViewer().getTextWidget().addCaretListener(
				new LiteralSelectionListener(getWeavingModel(), getSourceViewer()
						.getAnnotationModel()));
		// Listener that reacts when the carret is placed over an attribute
		// value
		getSourceViewer().getTextWidget().addCaretListener(
				new ValueSelectionListener(getWeavingModel(), getSourceViewer()));
		// Listener that reacts when the carret is placed over an enumeration
		// value
		getSourceViewer().getTextWidget()
				.addCaretListener(
						new EnumSelectionListener(getWeavingModel(),
								getSourceViewer(), this));
		getSourceViewer().getTextWidget()
				.addMouseListener(
						new EnumSelectionListener(getWeavingModel(),
								getSourceViewer(), this));
		//Fix the caret after automatic calculations
		//are made in the text
		getSourceViewer().getTextWidget()
				.addListener(SWT.Modify, new CaretOffsetCorrector(this, 
						(StyledText)getSourceViewer().getTextWidget()));
	}

	public void invalidateTextPresentation() {
		getSourceViewer().invalidateTextPresentation();
	}

	private static boolean processTextChanged = true;

	/**
	 * This is set true by MultiLevelModelTemplateProposal to prevent updating.
	 * Only valid for one change e.g. applying an template.
	 */
	public void setProcessTextChanged(boolean process) {
		processTextChanged = process;
	}

	public boolean getProcessTextChanged() {
		return processTextChanged;
	}
}