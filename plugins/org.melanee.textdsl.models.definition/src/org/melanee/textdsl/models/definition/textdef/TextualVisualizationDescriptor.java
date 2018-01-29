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

import org.eclipse.emf.ecore.EObject;

import org.melanee.core.models.plm.PLM.Element;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Textual Visualization Descriptor</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.melanee.textdsl.models.definition.textdef.TextualVisualizationDescriptor#getName <em>Name</em>}</li>
 *   <li>{@link org.melanee.textdsl.models.definition.textdef.TextualVisualizationDescriptor#getCondition <em>Condition</em>}</li>
 *   <li>{@link org.melanee.textdsl.models.definition.textdef.TextualVisualizationDescriptor#getColor <em>Color</em>}</li>
 * </ul>
 *
 * @see org.melanee.textdsl.models.definition.textdef.TextdefPackage#getTextualVisualizationDescriptor()
 * @model abstract="true"
 * @generated
 */
public interface TextualVisualizationDescriptor extends EObject {
	/**
	 * Returns the value of the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <p>
	 * If the meaning of the '<em>Name</em>' attribute isn't clear,
	 * there really should be more of a description here...
	 * </p>
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Name</em>' attribute.
	 * @see #setName(String)
	 * @see org.melanee.textdsl.models.definition.textdef.TextdefPackage#getTextualVisualizationDescriptor_Name()
	 * @model
	 * @generated
	 */
	String getName();

	/**
	 * Sets the value of the '{@link org.melanee.textdsl.models.definition.textdef.TextualVisualizationDescriptor#getName <em>Name</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Name</em>' attribute.
	 * @see #getName()
	 * @generated
	 */
	void setName(String value);

	/**
	 * Returns the value of the '<em><b>Condition</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <p>
	 * If the meaning of the '<em>Condition</em>' attribute isn't clear,
	 * there really should be more of a description here...
	 * </p>
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Condition</em>' attribute.
	 * @see #setCondition(String)
	 * @see org.melanee.textdsl.models.definition.textdef.TextdefPackage#getTextualVisualizationDescriptor_Condition()
	 * @model
	 * @generated
	 */
	String getCondition();

	/**
	 * Sets the value of the '{@link org.melanee.textdsl.models.definition.textdef.TextualVisualizationDescriptor#getCondition <em>Condition</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Condition</em>' attribute.
	 * @see #getCondition()
	 * @generated
	 */
	void setCondition(String value);

	/**
	 * Returns the value of the '<em><b>Color</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <p>
	 * If the meaning of the '<em>Color</em>' reference isn't clear,
	 * there really should be more of a description here...
	 * </p>
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Color</em>' reference.
	 * @see #setColor(AbstractColor)
	 * @see org.melanee.textdsl.models.definition.textdef.TextdefPackage#getTextualVisualizationDescriptor_Color()
	 * @model
	 * @generated
	 */
	AbstractColor getColor();

	/**
	 * Sets the value of the '{@link org.melanee.textdsl.models.definition.textdef.TextualVisualizationDescriptor#getColor <em>Color</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Color</em>' reference.
	 * @see #getColor()
	 * @generated
	 */
	void setColor(AbstractColor value);

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * Returns the textual visualization of the containing model element
	 * <!-- end-model-doc -->
	 * @model kind="operation" required="true"
	 *        annotation="http://www.eclipse.org/emf/2002/Ecore/OCL body='self.getContainingTextualVisualizer().getContainingPLMElement().oclAsType(PLM::Element)'"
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
	 *        annotation="http://www.eclipse.org/emf/2002/Ecore/OCL body='let container:OclAny = self.oclAsType(ecore::EObject).eContainer()\r\nin\r\nif (container.oclIsTypeOf(TextualVisualizer)) then\r\n\tcontainer.oclAsType(TextualVisualizer)\r\n-- This is the case if a descriptor is stored in a choice\r\nelse\r\n\tif(container.oclIsTypeOf(Aspect)) then\r\n\t\tcontainer.oclAsType(ecore::EObject).eContainer().oclAsType(TextualVisualizer)\r\n\telse\r\n\t\tcontainer.oclAsType(TextualVisualizationDescriptor).getContainingTextualVisualizer()\r\n\tendif\r\nendif'"
	 * @generated
	 */
	TextualVisualizer getContainingTextualVisualizer();

} // TextualVisualizationDescriptor
