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
package org.melanee.textdsl.models.definition.textdef.impl;

import org.eclipse.emf.common.notify.Notification;

import org.eclipse.emf.ecore.EClass;

import org.eclipse.emf.ecore.impl.ENotificationImpl;
import org.eclipse.emf.ecore.impl.MinimalEObjectImpl;

import org.melanee.textdsl.models.definition.textdef.EnumerationLiteralMapping;
import org.melanee.textdsl.models.definition.textdef.TextdefPackage;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Enumeration Literal Mapping</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link org.melanee.textdsl.models.definition.textdef.impl.EnumerationLiteralMappingImpl#getEnumerationLiteral <em>Enumeration Literal</em>}</li>
 *   <li>{@link org.melanee.textdsl.models.definition.textdef.impl.EnumerationLiteralMappingImpl#getLiteral <em>Literal</em>}</li>
 * </ul>
 *
 * @generated
 */
public class EnumerationLiteralMappingImpl extends MinimalEObjectImpl.Container implements EnumerationLiteralMapping {
	/**
	 * The default value of the '{@link #getEnumerationLiteral() <em>Enumeration Literal</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getEnumerationLiteral()
	 * @generated
	 * @ordered
	 */
	protected static final String ENUMERATION_LITERAL_EDEFAULT = null;

	/**
	 * The cached value of the '{@link #getEnumerationLiteral() <em>Enumeration Literal</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getEnumerationLiteral()
	 * @generated
	 * @ordered
	 */
	protected String enumerationLiteral = ENUMERATION_LITERAL_EDEFAULT;

	/**
	 * The default value of the '{@link #getLiteral() <em>Literal</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getLiteral()
	 * @generated
	 * @ordered
	 */
	protected static final String LITERAL_EDEFAULT = null;

	/**
	 * The cached value of the '{@link #getLiteral() <em>Literal</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getLiteral()
	 * @generated
	 * @ordered
	 */
	protected String literal = LITERAL_EDEFAULT;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected EnumerationLiteralMappingImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return TextdefPackage.Literals.ENUMERATION_LITERAL_MAPPING;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public String getEnumerationLiteral() {
		return enumerationLiteral;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setEnumerationLiteral(String newEnumerationLiteral) {
		String oldEnumerationLiteral = enumerationLiteral;
		enumerationLiteral = newEnumerationLiteral;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, TextdefPackage.ENUMERATION_LITERAL_MAPPING__ENUMERATION_LITERAL, oldEnumerationLiteral, enumerationLiteral));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public String getLiteral() {
		return literal;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setLiteral(String newLiteral) {
		String oldLiteral = literal;
		literal = newLiteral;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, TextdefPackage.ENUMERATION_LITERAL_MAPPING__LITERAL, oldLiteral, literal));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object eGet(int featureID, boolean resolve, boolean coreType) {
		switch (featureID) {
			case TextdefPackage.ENUMERATION_LITERAL_MAPPING__ENUMERATION_LITERAL:
				return getEnumerationLiteral();
			case TextdefPackage.ENUMERATION_LITERAL_MAPPING__LITERAL:
				return getLiteral();
		}
		return super.eGet(featureID, resolve, coreType);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void eSet(int featureID, Object newValue) {
		switch (featureID) {
			case TextdefPackage.ENUMERATION_LITERAL_MAPPING__ENUMERATION_LITERAL:
				setEnumerationLiteral((String)newValue);
				return;
			case TextdefPackage.ENUMERATION_LITERAL_MAPPING__LITERAL:
				setLiteral((String)newValue);
				return;
		}
		super.eSet(featureID, newValue);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void eUnset(int featureID) {
		switch (featureID) {
			case TextdefPackage.ENUMERATION_LITERAL_MAPPING__ENUMERATION_LITERAL:
				setEnumerationLiteral(ENUMERATION_LITERAL_EDEFAULT);
				return;
			case TextdefPackage.ENUMERATION_LITERAL_MAPPING__LITERAL:
				setLiteral(LITERAL_EDEFAULT);
				return;
		}
		super.eUnset(featureID);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public boolean eIsSet(int featureID) {
		switch (featureID) {
			case TextdefPackage.ENUMERATION_LITERAL_MAPPING__ENUMERATION_LITERAL:
				return ENUMERATION_LITERAL_EDEFAULT == null ? enumerationLiteral != null : !ENUMERATION_LITERAL_EDEFAULT.equals(enumerationLiteral);
			case TextdefPackage.ENUMERATION_LITERAL_MAPPING__LITERAL:
				return LITERAL_EDEFAULT == null ? literal != null : !LITERAL_EDEFAULT.equals(literal);
		}
		return super.eIsSet(featureID);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String toString() {
		if (eIsProxy()) return super.toString();

		StringBuffer result = new StringBuffer(super.toString());
		result.append(" (enumerationLiteral: ");
		result.append(enumerationLiteral);
		result.append(", literal: ");
		result.append(literal);
		result.append(')');
		return result.toString();
	}

} //EnumerationLiteralMappingImpl
