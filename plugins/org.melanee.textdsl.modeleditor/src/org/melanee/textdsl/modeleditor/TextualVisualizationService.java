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

package org.melanee.textdsl.modeleditor;

import org.eclipse.e4.ui.model.application.ui.basic.MBasicFactory;
import org.eclipse.e4.ui.model.application.ui.basic.MPart;
import org.eclipse.e4.ui.model.application.ui.basic.MPartSashContainer;
import org.eclipse.e4.ui.model.application.ui.basic.MPartStack;
import org.eclipse.e4.ui.workbench.modeling.EPartService;
import org.eclipse.emf.common.notify.AdapterFactory;
import org.eclipse.emf.ecore.EObject;
import org.eclipse.gmf.runtime.diagram.ui.editparts.IGraphicalEditPart;
import org.eclipse.jface.text.BadLocationException;
import org.eclipse.jface.text.IDocument;
import org.eclipse.ui.IWorkbenchPage;
import org.eclipse.ui.PartInitException;
import org.eclipse.ui.PlatformUI;
import org.eclipse.ui.internal.e4.compatibility.CompatibilityEditor;
import org.melanee.core.dsl.service.visualizationsearchalgorithm.AspectAwareVisualizationSearchAlgorithm;
import org.melanee.core.modeleditor.part.PLMDiagramEditor;
import org.melanee.core.models.plm.PLM.AbstractDSLVisualizer;
import org.melanee.core.models.plm.PLM.Element;
import org.melanee.core.models.plm.PLM.LMLVisualizer;
import org.melanee.core.visualization.editor.views.VisualizationEditorView;
import org.melanee.core.workbench.interfaces.ITextualVisualizationService;
import org.melanee.textdsl.modeleditor.editor.MultiLevelModelEditorInput;
import org.melanee.textdsl.modeleditor.editor.MultiLevelModelTextEditor;
import org.melanee.textdsl.modeleditor.editor.sourceviewerconfiguration.MultiLevelModelColorConstants;
import org.melanee.textdsl.modeleditor.editor.sourceviewerconfiguration.MultilevelLiteralScanner;
import org.melanee.textdsl.modeleditor.textualdslmodelinterpreter.TextualDSLModelInterpreter;
import org.melanee.textdsl.models.definition.textdef.AbstractColor;
import org.melanee.textdsl.models.definition.textdef.Aspect;
import org.melanee.textdsl.models.definition.textdef.EnumerationLiteralMapping;
import org.melanee.textdsl.models.definition.textdef.TextdefFactory;
import org.melanee.textdsl.models.definition.textdef.TextualVisualizationDescriptor;
import org.melanee.textdsl.models.definition.textdef.TextualVisualizer;
import org.melanee.textdsl.models.definition.textdef.provider.TextdefItemProviderAdapterFactory;
import org.melanee.textdsl.models.weaving.M2TWeaving.TextElement;
import org.melanee.textdsl.models.weaving.M2TWeaving.WeavingLink;
import org.melanee.textdsl.models.weaving.M2TWeaving.WeavingModel;

public class TextualVisualizationService implements ITextualVisualizationService {

  private MultiLevelModelEditorInput editorInput = null;

  @Override
  public String getVisualizationEditorViewID() {
    return VisualizationEditorView.ID;
  }

  @Override
  public boolean isVisibleInVisualizerEditorView(EObject element) {
    return (element instanceof TextualVisualizer)
        || (element instanceof TextualVisualizationDescriptor) || (element instanceof AbstractColor)
        || (element instanceof Aspect) || (element instanceof EnumerationLiteralMapping)
        || (element instanceof LMLVisualizer);
  }

  @Override
  public AdapterFactory getItemProviderAdapterFactory() {
    return new TextdefItemProviderAdapterFactory();
  }

  @Override
  public AbstractDSLVisualizer createNewSpecificDSLVisualizer() {
    return TextdefFactory.eINSTANCE.createTextualVisualizer();
  }

  @SuppressWarnings("restriction")
  @Override
  public void run(Object host, String notation, boolean notationChanged) {
    IWorkbenchPage page = PlatformUI.getWorkbench().getActiveWorkbenchWindow().getActivePage();
    if (editorInput != null) {
      MultiLevelModelTextEditor editor = (MultiLevelModelTextEditor) page.findEditor(editorInput);
      if (editor != null) {
        updateEditor(host, notation, page, editor);
      } else {
        openNewEditor(host, notation, page);
      }
    } else {
      openNewEditor(host, notation, page);
    }
  }

  /**
   * Updates the editor in case it is open.
   * 
   * @param host
   * @param notation
   * @param page
   */
  private void updateEditor(Object host, String notation, IWorkbenchPage page,
      MultiLevelModelTextEditor editor) {
    // partitionScanner = new MultiLevelModelPartitionScanner();
    MultilevelLiteralScanner keyWordScanner = new MultilevelLiteralScanner();
    MultiLevelModelColorConstants colorConstants = new MultiLevelModelColorConstants();
    WeavingModel weavingModel = editor.getWeavingModel();
    Element elementToVisualize = (Element) ((IGraphicalEditPart) host).resolveSemanticElement();

    WeavingLink weavingLink = weavingModel
        .findModelElementWeavingLinkForPLMElement(elementToVisualize).get(0);

    // Setup the whole editor as the selected element is not
    // part of the current visualization
    if (weavingLink == null) {
      TextualDSLModelInterpreter interpreter = new TextualDSLModelInterpreter(null, keyWordScanner,
          colorConstants, weavingModel, this, notation);
      String input = interpreter.getTextFromModel(elementToVisualize);
      input = String.format(input);
    }

    IDocument document = editor.getDocumentProvider().getDocument(editor.getEditorInput());
    int startOffset = weavingLink.calculateOffset();
    EObject sibbling = getSiblingOf(weavingLink);
    int endOffset = sibbling instanceof WeavingLink ? ((WeavingLink) sibbling).calculateOffset()
        : ((TextElement) sibbling).getOffset();
    int length = endOffset - startOffset;

    weavingLink.getChildren().clear();
    AspectAwareVisualizationSearchAlgorithm visualizationSearchAlgorithm = new AspectAwareVisualizationSearchAlgorithm(
        new TextualVisualizationSearchAlgorithmHelper(notation));
    TextualDSLModelInterpreter interpreter = new TextualDSLModelInterpreter(null, null, null,
        weavingModel, null, notation);

    String text = interpreter.getTextualRepresentation(elementToVisualize,
        (Element) elementToVisualize.eContainer(), notation);
    text = String.format(text);

    try {
      document.replace(startOffset, length, text);
    } catch (BadLocationException e) {
      e.printStackTrace();
    }
  }

  private EObject getSiblingOf(WeavingLink link) {
    EObject result = null;

    EObject container = (WeavingLink) link.eContainer();
    int linkIndex = container.eContents().indexOf(link);
    if (linkIndex < container.eContents().size() - 1) {
      result = container.eContents().get(linkIndex + 1);
    }

    return result;
  }

  /**
   * Opens a new text editor for the model.
   * 
   * @param host
   * @param notation
   * @param page
   */
  private void openNewEditor(Object host, String notation, IWorkbenchPage page) {
    try {

      // Here the visualizaton algorithm is run
      this.editorInput = new MultiLevelModelEditorInput(
          (Element) ((IGraphicalEditPart) host).resolveSemanticElement(), this, notation);
      // IEditorPart newEditor =
      page.openEditor(editorInput, Activator.PLUGIN_ID, true);

      MPart lmlEditorContainingPart = null;
      MPart textEditorContainingPart = null;
      MPart targetEditorContainingPart = null;

      EPartService service = (EPartService) PlatformUI.getWorkbench()
          .getService(EPartService.class);

      for (MPart part : service.getParts()) {
        // The LML Editor is found
        if (lmlEditorContainingPart == null
            && part.getElementId().equals(CompatibilityEditor.MODEL_ELEMENT_ID)
            && ((CompatibilityEditor) part.getObject()).getEditor().getClass()
                .equals(PLMDiagramEditor.class)) {
          lmlEditorContainingPart = part;
        } else if (textEditorContainingPart == null
            && part.getElementId().equals(CompatibilityEditor.MODEL_ELEMENT_ID)
            && ((CompatibilityEditor) part.getObject()).getEditor().getClass()
                .equals(MultiLevelModelTextEditor.class)) {
          textEditorContainingPart = part;
        } else if (textEditorContainingPart != null
            && part.getElementId().equals(CompatibilityEditor.MODEL_ELEMENT_ID)
            && ((CompatibilityEditor) part.getObject()).getEditor().getClass()
                .equals(MultiLevelModelTextEditor.class)) {
          targetEditorContainingPart = part;
        }
      }
      if (lmlEditorContainingPart == null || textEditorContainingPart == null) { return; }

      MPartStack editorContainingStack = (MPartStack) ((EObject) lmlEditorContainingPart)
          .eContainer();
      editorContainingStack.getChildren().remove(textEditorContainingPart);
      MPartSashContainer container = (MPartSashContainer) ((EObject) editorContainingStack)
          .eContainer();

      if (targetEditorContainingPart == null) {
        // first text editor tab
        container.setHorizontal(false);
        // container.setContainerData("5000");
        MPartStack rightPartStack = MBasicFactory.INSTANCE.createPartStack();
        rightPartStack.getTags().add("newtablook");
        rightPartStack.getTags().add("org.eclipse.e4.primaryDataStack");
        rightPartStack.getTags().add("EditorStack");
        rightPartStack.getTags().add("active");
        rightPartStack.getChildren().add(textEditorContainingPart);
        container.getChildren().add(rightPartStack);
      } else {
        // add text editor tab to existing tabs
        MPartStack rightPartStack = (MPartStack) container.getChildren()
            .get(container.getChildren().size() - 1);
        rightPartStack.getChildren().add(textEditorContainingPart);
      }

      service.activate(textEditorContainingPart);
    } catch (PartInitException e) {
      e.printStackTrace();
    }
  }

  @Override
  public AbstractDSLVisualizer findDSLVisualizerForElement(Element e, String notation,
      boolean mergeAspects) {
    AspectAwareVisualizationSearchAlgorithm searchAlgorithm = new AspectAwareVisualizationSearchAlgorithm(
        new TextualVisualizationSearchAlgorithmHelper(notation));

    return searchAlgorithm.search(e, mergeAspects);
  }

}
