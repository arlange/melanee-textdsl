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
package org.melanee.textdsl.models.weaving.M2TWeaving.impl;

import org.eclipse.emf.common.notify.Notification;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.InternalEObject;

import org.eclipse.emf.ecore.impl.ENotificationImpl;

import org.melanee.core.models.plm.PLM.Clabject;

import org.melanee.textdsl.models.weaving.M2TWeaving.ExpressionWeavingLink;
import org.melanee.textdsl.models.weaving.M2TWeaving.M2TWeavingPackage;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Expression Weaving Link</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link org.melanee.textdsl.models.weaving.M2TWeaving.impl.ExpressionWeavingLinkImpl#getExpression <em>Expression</em>}</li>
 *   <li>{@link org.melanee.textdsl.models.weaving.M2TWeaving.impl.ExpressionWeavingLinkImpl#getDefinitionContext <em>Definition Context</em>}</li>
 * </ul>
 *
 * @generated
 */
public class ExpressionWeavingLinkImpl extends WeavingLinkImpl implements ExpressionWeavingLink {
	/**
	 * The default value of the '{@link #getExpression() <em>Expression</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getExpression()
	 * @generated
	 * @ordered
	 */
	protected static final String EXPRESSION_EDEFAULT = null;

	/**
	 * The cached value of the '{@link #getExpression() <em>Expression</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getExpression()
	 * @generated
	 * @ordered
	 */
	protected String expression = EXPRESSION_EDEFAULT;

	/**
	 * The cached value of the '{@link #getDefinitionContext() <em>Definition Context</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getDefinitionContext()
	 * @generated
	 * @ordered
	 */
	protected Clabject definitionContext;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected ExpressionWeavingLinkImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return M2TWeavingPackage.Literals.EXPRESSION_WEAVING_LINK;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public String getExpression() {
		return expression;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setExpression(String newExpression) {
		String oldExpression = expression;
		expression = newExpression;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, M2TWeavingPackage.EXPRESSION_WEAVING_LINK__EXPRESSION, oldExpression, expression));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public Clabject getDefinitionContext() {
		if (definitionContext != null && definitionContext.eIsProxy()) {
			InternalEObject oldDefinitionContext = (InternalEObject)definitionContext;
			definitionContext = (Clabject)eResolveProxy(oldDefinitionContext);
			if (definitionContext != oldDefinitionContext) {
				if (eNotificationRequired())
					eNotify(new ENotificationImpl(this, Notification.RESOLVE, M2TWeavingPackage.EXPRESSION_WEAVING_LINK__DEFINITION_CONTEXT, oldDefinitionContext, definitionContext));
			}
		}
		return definitionContext;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public Clabject basicGetDefinitionContext() {
		return definitionContext;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setDefinitionContext(Clabject newDefinitionContext) {
		Clabject oldDefinitionContext = definitionContext;
		definitionContext = newDefinitionContext;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, M2TWeavingPackage.EXPRESSION_WEAVING_LINK__DEFINITION_CONTEXT, oldDefinitionContext, definitionContext));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object eGet(int featureID, boolean resolve, boolean coreType) {
		switch (featureID) {
			case M2TWeavingPackage.EXPRESSION_WEAVING_LINK__EXPRESSION:
				return getExpression();
			case M2TWeavingPackage.EXPRESSION_WEAVING_LINK__DEFINITION_CONTEXT:
				if (resolve) return getDefinitionContext();
				return basicGetDefinitionContext();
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
			case M2TWeavingPackage.EXPRESSION_WEAVING_LINK__EXPRESSION:
				setExpression((String)newValue);
				return;
			case M2TWeavingPackage.EXPRESSION_WEAVING_LINK__DEFINITION_CONTEXT:
				setDefinitionContext((Clabject)newValue);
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
			case M2TWeavingPackage.EXPRESSION_WEAVING_LINK__EXPRESSION:
				setExpression(EXPRESSION_EDEFAULT);
				return;
			case M2TWeavingPackage.EXPRESSION_WEAVING_LINK__DEFINITION_CONTEXT:
				setDefinitionContext((Clabject)null);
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
			case M2TWeavingPackage.EXPRESSION_WEAVING_LINK__EXPRESSION:
				return EXPRESSION_EDEFAULT == null ? expression != null : !EXPRESSION_EDEFAULT.equals(expression);
			case M2TWeavingPackage.EXPRESSION_WEAVING_LINK__DEFINITION_CONTEXT:
				return definitionContext != null;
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
		result.append(" (expression: ");
		result.append(expression);
		result.append(')');
		return result.toString();
	}

} //ExpressionWeavingLinkImpl
