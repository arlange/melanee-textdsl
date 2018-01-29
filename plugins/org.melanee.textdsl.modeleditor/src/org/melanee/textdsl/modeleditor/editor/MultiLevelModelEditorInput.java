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

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Collections;

import org.eclipse.core.resources.IStorage;
import org.eclipse.core.resources.ResourcesPlugin;
import org.eclipse.core.runtime.CoreException;
import org.eclipse.core.runtime.IPath;
import org.eclipse.emf.common.util.URI;
import org.eclipse.emf.ecore.resource.Resource;
import org.eclipse.emf.ecore.resource.ResourceSet;
import org.eclipse.emf.ecore.resource.impl.ResourceSetImpl;
import org.eclipse.emf.transaction.TransactionalEditingDomain;
import org.eclipse.emf.transaction.util.TransactionUtil;
import org.eclipse.jface.resource.ImageDescriptor;
import org.eclipse.ui.IPersistableElement;
import org.eclipse.ui.IStorageEditorInput;
import org.melanee.core.models.plm.PLM.Element;
import org.melanee.core.workbench.interfaces.ITextualVisualizationService;
import org.melanee.textdsl.modeleditor.editor.sourceviewerconfiguration.MultiLevelModelColorConstants;
import org.melanee.textdsl.modeleditor.editor.sourceviewerconfiguration.MultiLevelModelPartitionScanner;
import org.melanee.textdsl.modeleditor.editor.sourceviewerconfiguration.MultilevelLiteralScanner;
import org.melanee.textdsl.modeleditor.textualdslmodelinterpreter.TextualDSLModelInterpreter;
import org.melanee.textdsl.models.weaving.M2TWeaving.M2TWeavingFactory;
import org.melanee.textdsl.models.weaving.M2TWeaving.WeavingModel;

/**
 * http://wiki.eclipse.org/
 * FAQ_How_do_I_open_an_editor_on_something_that_is_not_a_file%3F
 */
public class MultiLevelModelEditorInput implements IStorageEditorInput {

	final private IStorage storage;
	final private Element elementToEdit;

	/**
	 * Stores the text that is generated out of the model.
	 */
	private String modelText;

	final private MultiLevelModelPartitionScanner partitionScanner;
	final private MultiLevelModelColorConstants colorConstants;
	final private WeavingModel weavingModel;
	final private MultilevelLiteralScanner keyWordScanner;

	public static MultiLevelModelEditorInput LatestInstance;

	public Element getElementToEdit() {
		return elementToEdit;
	}

	public TransactionalEditingDomain getEditingDomain() {
		return TransactionUtil.getEditingDomain(elementToEdit);
	}

	/**
	 * 
	 * @return
	 * 
	 * @deprecated this variable is not maintained over the life cycle of the 
	 * 					editor
	 */
	public String getModelText() {
		return modelText;
	}

	public WeavingModel getWeavingModel() {
		return weavingModel;
	}

	public MultiLevelModelPartitionScanner getMultiLevelModelPartitionScanner() {
		return partitionScanner;
	}

	public MultilevelLiteralScanner getMultiLevelKeywordScanner() {
		return keyWordScanner;
	}

	public MultiLevelModelEditorInput(Element elementToEdit,
			ITextualVisualizationService visualizationService, String notation) {
		this.elementToEdit = elementToEdit;
		storage = new MultiLevelModelStorage(elementToEdit,visualizationService, notation);
		partitionScanner = new MultiLevelModelPartitionScanner();
		keyWordScanner = new MultilevelLiteralScanner();
		colorConstants = new MultiLevelModelColorConstants();
		weavingModel = M2TWeavingFactory.eINSTANCE.createWeavingModel();
		LatestInstance = this;
	}

	@Override
	public boolean exists() {
		return false;
	}

	@Override
	public ImageDescriptor getImageDescriptor() {
		return null;
	}

	@Override
	public String getName() {
		return elementToEdit.getName();
	}

	@Override
	public IPersistableElement getPersistable() {
		return null;
	}

	@Override
	public String getToolTipText() {
		return elementToEdit.getName();
	}

	@Override
	public Object getAdapter(Class adapter) {
		return null;
	}

	@Override
	public IStorage getStorage() throws CoreException {
		return storage;
	}

	public class MultiLevelModelStorage implements IStorage {

		private final Element elementToEdit;
		private final String notation;
		private final ITextualVisualizationService visualizationService;

		public MultiLevelModelStorage(Element elementToEdit, ITextualVisualizationService visualizationService, String notation) {
			this.elementToEdit = elementToEdit;
			this.visualizationService = visualizationService;
			this.notation = notation;
		}

		@Override
		public Object getAdapter(Class adapter) {
			return null;
		}

		/**
		 * Ths methot interprets the visualizar and generates text + weaving model
		 */
		@Override
		public InputStream getContents() throws CoreException {
			// This method can get called multiple times by the
			// DocumentLineDiffer, thus
			// the weaving model needs to be cleared because TextElements etc.
			// get
			// duplicated on each diff.
			weavingModel.getLinks().clear();
			TextualDSLModelInterpreter interpreter = new TextualDSLModelInterpreter(partitionScanner, keyWordScanner, colorConstants, weavingModel, visualizationService, notation);
			String input = interpreter.getTextFromModel(elementToEdit);
			input = String.format(input);

			// Find the name of the container by searching for the URI in the
			// workspace and ask the resource for the containing project
			String containingProjectName = ResourcesPlugin.getWorkspace().getRoot().findMember(
							elementToEdit.eResource().getURI().toPlatformString(true)).getProject().getName();
			ResourceSet resourceSet = new ResourceSetImpl();
			Resource resource = resourceSet.createResource(URI.createPlatformResourceURI("/" + containingProjectName + "/xxx_tempWeavingModel.m2tweaving", true));
			resource.getContents().add(weavingModel);
			try {
				resource.save(Collections.EMPTY_MAP);
			} catch (IOException e) {
				e.printStackTrace();
			}

			modelText = input;
			return new ByteArrayInputStream((input != "" ? input : "No textual representation found!").getBytes());
		}

		@Override
		public IPath getFullPath() {
			return null;
		}

		@Override
		public String getName() {
			return elementToEdit.getName();
		}

		@Override
		public boolean isReadOnly() {
			return false;
		}
	}
}
