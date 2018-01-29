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

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Enumeration Literal Mapping</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.melanee.textdsl.models.definition.textdef.EnumerationLiteralMapping#getEnumerationLiteral <em>Enumeration Literal</em>}</li>
 *   <li>{@link org.melanee.textdsl.models.definition.textdef.EnumerationLiteralMapping#getLiteral <em>Literal</em>}</li>
 * </ul>
 *
 * @see org.melanee.textdsl.models.definition.textdef.TextdefPackage#getEnumerationLiteralMapping()
 * @model
 * @generated
 */
public interface EnumerationLiteralMapping extends EObject {
	/**
	 * Returns the value of the '<em><b>Enumeration Literal</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <p>
	 * If the meaning of the '<em>Enumeration Literal</em>' attribute isn't clear,
	 * there really should be more of a description here...
	 * </p>
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Enumeration Literal</em>' attribute.
	 * @see #setEnumerationLiteral(String)
	 * @see org.melanee.textdsl.models.definition.textdef.TextdefPackage#getEnumerationLiteralMapping_EnumerationLiteral()
	 * @model
	 * @generated
	 */
	String getEnumerationLiteral();

	/**
	 * Sets the value of the '{@link org.melanee.textdsl.models.definition.textdef.EnumerationLiteralMapping#getEnumerationLiteral <em>Enumeration Literal</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Enumeration Literal</em>' attribute.
	 * @see #getEnumerationLiteral()
	 * @generated
	 */
	void setEnumerationLiteral(String value);

	/**
	 * Returns the value of the '<em><b>Literal</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <p>
	 * If the meaning of the '<em>Literal</em>' attribute isn't clear,
	 * there really should be more of a description here...
	 * </p>
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Literal</em>' attribute.
	 * @see #setLiteral(String)
	 * @see org.melanee.textdsl.models.definition.textdef.TextdefPackage#getEnumerationLiteralMapping_Literal()
	 * @model
	 * @generated
	 */
	String getLiteral();

	/**
	 * Sets the value of the '{@link org.melanee.textdsl.models.definition.textdef.EnumerationLiteralMapping#getLiteral <em>Literal</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Literal</em>' attribute.
	 * @see #getLiteral()
	 * @generated
	 */
	void setLiteral(String value);

} // EnumerationLiteralMapping
