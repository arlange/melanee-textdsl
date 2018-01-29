/*******************************************************************************
 * Copyright (c) 2011-2013 University of Mannheim: Chair for Software Engineering
 * All rights reserved. This program and the accompanying materials
 * are made available under the terms of the Eclipse Public License v1.0
 * which accompanies this distribution, and is available at
 * http://www.eclipse.org/legal/epl-v10.html
 *
 * Contributors:
 *    Ralph Gerbig - initial API and implementation and initial documentation
 *******************************************************************************/
package org.melanee.textdsl.models.definition.textdef;

import org.eclipse.emf.common.util.EList;

import org.melanee.core.models.plm.PLM.AbstractDSLVisualizer;
import org.melanee.core.models.plm.PLM.Clabject;
import org.melanee.core.models.plm.PLM.Element;
import org.melanee.core.models.plm.PLM.LMLVisualizer;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Textual Visualizer</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.melanee.textdsl.models.definition.textdef.TextualVisualizer#getContent <em>Content</em>}</li>
 *   <li>{@link org.melanee.textdsl.models.definition.textdef.TextualVisualizer#getRoot <em>Root</em>}</li>
 *   <li>{@link org.melanee.textdsl.models.definition.textdef.TextualVisualizer#getAspect <em>Aspect</em>}</li>
 * </ul>
 *
 * @see org.melanee.textdsl.models.definition.textdef.TextdefPackage#getTextualVisualizer()
 * @model
 * @generated
 */
public interface TextualVisualizer extends AbstractDSLVisualizer {
	/**
	 * Returns the value of the '<em><b>Content</b></em>' containment reference list.
	 * The list contents are of type {@link org.melanee.textdsl.models.definition.textdef.TextualVisualizationDescriptor}.
	 * <!-- begin-user-doc -->
	 * <p>
	 * If the meaning of the '<em>Content</em>' containment reference list isn't clear,
	 * there really should be more of a description here...
	 * </p>
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Content</em>' containment reference list.
	 * @see org.melanee.textdsl.models.definition.textdef.TextdefPackage#getTextualVisualizer_Content()
	 * @model containment="true"
	 * @generated
	 */
	EList<TextualVisualizationDescriptor> getContent();

	/**
	 * Returns the value of the '<em><b>Root</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * This specifies the root element from which to start visualization if no own
	 * textual syntax is declared. This is used if one want to e.g. render the content
	 * of a model. Leave blank if textual representation is specified.
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>Root</em>' reference.
	 * @see #setRoot(Clabject)
	 * @see org.melanee.textdsl.models.definition.textdef.TextdefPackage#getTextualVisualizer_Root()
	 * @model
	 * @generated
	 */
	Clabject getRoot();

	/**
	 * Sets the value of the '{@link org.melanee.textdsl.models.definition.textdef.TextualVisualizer#getRoot <em>Root</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Root</em>' reference.
	 * @see #getRoot()
	 * @generated
	 */
	void setRoot(Clabject value);

	/**
	 * Returns the value of the '<em><b>Aspect</b></em>' containment reference list.
	 * The list contents are of type {@link org.melanee.textdsl.models.definition.textdef.Aspect}.
	 * <!-- begin-user-doc -->
	 * <p>
	 * If the meaning of the '<em>Aspect</em>' containment reference list isn't clear,
	 * there really should be more of a description here...
	 * </p>
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Aspect</em>' containment reference list.
	 * @see org.melanee.textdsl.models.definition.textdef.TextdefPackage#getTextualVisualizer_Aspect()
	 * @model containment="true"
	 * @generated
	 */
	EList<Aspect> getAspect();

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * Returns the textual visualization of the containing model element
	 * <!-- end-model-doc -->
	 * @model kind="operation" required="true"
	 *        annotation="http://www.eclipse.org/emf/2002/Ecore/OCL body='self.getContainingLMLVisualizer().getContainingElement()'"
	 * @generated
	 */
	Element getContainingPLMElement();

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * Returns the textual visualization of the containing model element
	 * <!-- end-model-doc -->
	 * @model kind="operation" required="true"
	 *        annotation="http://www.eclipse.org/emf/2002/Ecore/OCL body='self.oclAsType(ecore::EObject).eContainer().oclAsType(PLM::LMLVisualizer)'"
	 * @generated
	 */
	LMLVisualizer getContainingLMLVisualizer();

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * Returns for which format the visualizer is responsible
	 * <!-- end-model-doc -->
	 * @model required="true"
	 *        annotation="http://www.eclipse.org/emf/2002/Ecore/OCL body='\'text\''"
	 * @generated
	 */
	String format();

} // TextualVisualizer
