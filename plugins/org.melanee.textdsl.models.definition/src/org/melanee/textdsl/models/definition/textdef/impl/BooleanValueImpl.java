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

import org.melanee.textdsl.models.definition.textdef.BooleanValue;
import org.melanee.textdsl.models.definition.textdef.TextdefPackage;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Boolean Value</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link org.melanee.textdsl.models.definition.textdef.impl.BooleanValueImpl#getTrueLiteral <em>True Literal</em>}</li>
 *   <li>{@link org.melanee.textdsl.models.definition.textdef.impl.BooleanValueImpl#getFalseLiteral <em>False Literal</em>}</li>
 *   <li>{@link org.melanee.textdsl.models.definition.textdef.impl.BooleanValueImpl#isHideFalse <em>Hide False</em>}</li>
 * </ul>
 *
 * @generated
 */
public class BooleanValueImpl extends AttributeValueImpl implements BooleanValue {
	/**
	 * The default value of the '{@link #getTrueLiteral() <em>True Literal</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getTrueLiteral()
	 * @generated
	 * @ordered
	 */
	protected static final String TRUE_LITERAL_EDEFAULT = null;

	/**
	 * The cached value of the '{@link #getTrueLiteral() <em>True Literal</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getTrueLiteral()
	 * @generated
	 * @ordered
	 */
	protected String trueLiteral = TRUE_LITERAL_EDEFAULT;

	/**
	 * The default value of the '{@link #getFalseLiteral() <em>False Literal</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getFalseLiteral()
	 * @generated
	 * @ordered
	 */
	protected static final String FALSE_LITERAL_EDEFAULT = null;

	/**
	 * The cached value of the '{@link #getFalseLiteral() <em>False Literal</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getFalseLiteral()
	 * @generated
	 * @ordered
	 */
	protected String falseLiteral = FALSE_LITERAL_EDEFAULT;

	/**
	 * The default value of the '{@link #isHideFalse() <em>Hide False</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #isHideFalse()
	 * @generated
	 * @ordered
	 */
	protected static final boolean HIDE_FALSE_EDEFAULT = false;

	/**
	 * The cached value of the '{@link #isHideFalse() <em>Hide False</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #isHideFalse()
	 * @generated
	 * @ordered
	 */
	protected boolean hideFalse = HIDE_FALSE_EDEFAULT;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected BooleanValueImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return TextdefPackage.Literals.BOOLEAN_VALUE;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public String getTrueLiteral() {
		return trueLiteral;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setTrueLiteral(String newTrueLiteral) {
		String oldTrueLiteral = trueLiteral;
		trueLiteral = newTrueLiteral;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, TextdefPackage.BOOLEAN_VALUE__TRUE_LITERAL, oldTrueLiteral, trueLiteral));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public String getFalseLiteral() {
		return falseLiteral;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setFalseLiteral(String newFalseLiteral) {
		String oldFalseLiteral = falseLiteral;
		falseLiteral = newFalseLiteral;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, TextdefPackage.BOOLEAN_VALUE__FALSE_LITERAL, oldFalseLiteral, falseLiteral));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean isHideFalse() {
		return hideFalse;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setHideFalse(boolean newHideFalse) {
		boolean oldHideFalse = hideFalse;
		hideFalse = newHideFalse;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, TextdefPackage.BOOLEAN_VALUE__HIDE_FALSE, oldHideFalse, hideFalse));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object eGet(int featureID, boolean resolve, boolean coreType) {
		switch (featureID) {
			case TextdefPackage.BOOLEAN_VALUE__TRUE_LITERAL:
				return getTrueLiteral();
			case TextdefPackage.BOOLEAN_VALUE__FALSE_LITERAL:
				return getFalseLiteral();
			case TextdefPackage.BOOLEAN_VALUE__HIDE_FALSE:
				return isHideFalse();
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
			case TextdefPackage.BOOLEAN_VALUE__TRUE_LITERAL:
				setTrueLiteral((String)newValue);
				return;
			case TextdefPackage.BOOLEAN_VALUE__FALSE_LITERAL:
				setFalseLiteral((String)newValue);
				return;
			case TextdefPackage.BOOLEAN_VALUE__HIDE_FALSE:
				setHideFalse((Boolean)newValue);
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
			case TextdefPackage.BOOLEAN_VALUE__TRUE_LITERAL:
				setTrueLiteral(TRUE_LITERAL_EDEFAULT);
				return;
			case TextdefPackage.BOOLEAN_VALUE__FALSE_LITERAL:
				setFalseLiteral(FALSE_LITERAL_EDEFAULT);
				return;
			case TextdefPackage.BOOLEAN_VALUE__HIDE_FALSE:
				setHideFalse(HIDE_FALSE_EDEFAULT);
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
			case TextdefPackage.BOOLEAN_VALUE__TRUE_LITERAL:
				return TRUE_LITERAL_EDEFAULT == null ? trueLiteral != null : !TRUE_LITERAL_EDEFAULT.equals(trueLiteral);
			case TextdefPackage.BOOLEAN_VALUE__FALSE_LITERAL:
				return FALSE_LITERAL_EDEFAULT == null ? falseLiteral != null : !FALSE_LITERAL_EDEFAULT.equals(falseLiteral);
			case TextdefPackage.BOOLEAN_VALUE__HIDE_FALSE:
				return hideFalse != HIDE_FALSE_EDEFAULT;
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
		result.append(" (trueLiteral: ");
		result.append(trueLiteral);
		result.append(", falseLiteral: ");
		result.append(falseLiteral);
		result.append(", hideFalse: ");
		result.append(hideFalse);
		result.append(')');
		return result.toString();
	}

} //BooleanValueImpl
