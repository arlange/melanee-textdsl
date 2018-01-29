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

import org.eclipse.emf.ecore.EObject;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Aspect</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.melanee.textdsl.models.definition.textdef.Aspect#getName <em>Name</em>}</li>
 *   <li>{@link org.melanee.textdsl.models.definition.textdef.Aspect#getCondition <em>Condition</em>}</li>
 *   <li>{@link org.melanee.textdsl.models.definition.textdef.Aspect#getKind <em>Kind</em>}</li>
 *   <li>{@link org.melanee.textdsl.models.definition.textdef.Aspect#getContent <em>Content</em>}</li>
 * </ul>
 *
 * @see org.melanee.textdsl.models.definition.textdef.TextdefPackage#getAspect()
 * @model
 * @generated
 */
public interface Aspect extends EObject {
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
	 * @see org.melanee.textdsl.models.definition.textdef.TextdefPackage#getAspect_Name()
	 * @model
	 * @generated
	 */
	String getName();

	/**
	 * Sets the value of the '{@link org.melanee.textdsl.models.definition.textdef.Aspect#getName <em>Name</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Name</em>' attribute.
	 * @see #getName()
	 * @generated
	 */
	void setName(String value);

	/**
	 * Returns the value of the '<em><b>Condition</b></em>' attribute.
	 * The default value is <code>"true"</code>.
	 * <!-- begin-user-doc -->
	 * <p>
	 * If the meaning of the '<em>Condition</em>' attribute isn't clear,
	 * there really should be more of a description here...
	 * </p>
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Condition</em>' attribute.
	 * @see #setCondition(String)
	 * @see org.melanee.textdsl.models.definition.textdef.TextdefPackage#getAspect_Condition()
	 * @model default="true"
	 * @generated
	 */
	String getCondition();

	/**
	 * Sets the value of the '{@link org.melanee.textdsl.models.definition.textdef.Aspect#getCondition <em>Condition</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Condition</em>' attribute.
	 * @see #getCondition()
	 * @generated
	 */
	void setCondition(String value);

	/**
	 * Returns the value of the '<em><b>Kind</b></em>' attribute.
	 * The literals are from the enumeration {@link org.melanee.textdsl.models.definition.textdef.AspectKind}.
	 * <!-- begin-user-doc -->
	 * <p>
	 * If the meaning of the '<em>Kind</em>' attribute isn't clear,
	 * there really should be more of a description here...
	 * </p>
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Kind</em>' attribute.
	 * @see org.melanee.textdsl.models.definition.textdef.AspectKind
	 * @see #setKind(AspectKind)
	 * @see org.melanee.textdsl.models.definition.textdef.TextdefPackage#getAspect_Kind()
	 * @model
	 * @generated
	 */
	AspectKind getKind();

	/**
	 * Sets the value of the '{@link org.melanee.textdsl.models.definition.textdef.Aspect#getKind <em>Kind</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Kind</em>' attribute.
	 * @see org.melanee.textdsl.models.definition.textdef.AspectKind
	 * @see #getKind()
	 * @generated
	 */
	void setKind(AspectKind value);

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
	 * @see org.melanee.textdsl.models.definition.textdef.TextdefPackage#getAspect_Content()
	 * @model containment="true"
	 * @generated
	 */
	EList<TextualVisualizationDescriptor> getContent();

} // Aspect
