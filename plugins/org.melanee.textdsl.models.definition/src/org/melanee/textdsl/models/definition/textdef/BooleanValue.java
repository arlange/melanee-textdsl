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


/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Boolean Value</b></em>'.
 * <!-- end-user-doc -->
 *
 * <!-- begin-model-doc -->
 * This is used for setting a boolean variable true or false. E.g. a class attribute has a boolean attribute called static that is true if in the textual syntax static is written and false if this is missing.
 * <!-- end-model-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.melanee.textdsl.models.definition.textdef.BooleanValue#getTrueLiteral <em>True Literal</em>}</li>
 *   <li>{@link org.melanee.textdsl.models.definition.textdef.BooleanValue#getFalseLiteral <em>False Literal</em>}</li>
 *   <li>{@link org.melanee.textdsl.models.definition.textdef.BooleanValue#isHideFalse <em>Hide False</em>}</li>
 * </ul>
 *
 * @see org.melanee.textdsl.models.definition.textdef.TextdefPackage#getBooleanValue()
 * @model
 * @generated
 */
public interface BooleanValue extends AttributeValue {
	/**
	 * Returns the value of the '<em><b>True Literal</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <p>
	 * If the meaning of the '<em>True Literal</em>' attribute isn't clear,
	 * there really should be more of a description here...
	 * </p>
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>True Literal</em>' attribute.
	 * @see #setTrueLiteral(String)
	 * @see org.melanee.textdsl.models.definition.textdef.TextdefPackage#getBooleanValue_TrueLiteral()
	 * @model
	 * @generated
	 */
	String getTrueLiteral();

	/**
	 * Sets the value of the '{@link org.melanee.textdsl.models.definition.textdef.BooleanValue#getTrueLiteral <em>True Literal</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>True Literal</em>' attribute.
	 * @see #getTrueLiteral()
	 * @generated
	 */
	void setTrueLiteral(String value);

	/**
	 * Returns the value of the '<em><b>False Literal</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <p>
	 * If the meaning of the '<em>False Literal</em>' attribute isn't clear,
	 * there really should be more of a description here...
	 * </p>
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>False Literal</em>' attribute.
	 * @see #setFalseLiteral(String)
	 * @see org.melanee.textdsl.models.definition.textdef.TextdefPackage#getBooleanValue_FalseLiteral()
	 * @model
	 * @generated
	 */
	String getFalseLiteral();

	/**
	 * Sets the value of the '{@link org.melanee.textdsl.models.definition.textdef.BooleanValue#getFalseLiteral <em>False Literal</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>False Literal</em>' attribute.
	 * @see #getFalseLiteral()
	 * @generated
	 */
	void setFalseLiteral(String value);

	/**
	 * Returns the value of the '<em><b>Hide False</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <p>
	 * If the meaning of the '<em>Hide False</em>' attribute isn't clear,
	 * there really should be more of a description here...
	 * </p>
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Hide False</em>' attribute.
	 * @see #setHideFalse(boolean)
	 * @see org.melanee.textdsl.models.definition.textdef.TextdefPackage#getBooleanValue_HideFalse()
	 * @model
	 * @generated
	 */
	boolean isHideFalse();

	/**
	 * Sets the value of the '{@link org.melanee.textdsl.models.definition.textdef.BooleanValue#isHideFalse <em>Hide False</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Hide False</em>' attribute.
	 * @see #isHideFalse()
	 * @generated
	 */
	void setHideFalse(boolean value);

} // BooleanValue
