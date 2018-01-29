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
package org.melanee.textdsl.models.weaving.M2TWeaving;

import org.melanee.core.models.plm.PLM.Clabject;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Expression Weaving Link</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.melanee.textdsl.models.weaving.M2TWeaving.ExpressionWeavingLink#getExpression <em>Expression</em>}</li>
 *   <li>{@link org.melanee.textdsl.models.weaving.M2TWeaving.ExpressionWeavingLink#getDefinitionContext <em>Definition Context</em>}</li>
 * </ul>
 *
 * @see org.melanee.textdsl.models.weaving.M2TWeaving.M2TWeavingPackage#getExpressionWeavingLink()
 * @model
 * @generated
 */
public interface ExpressionWeavingLink extends WeavingLink {
	/**
	 * Returns the value of the '<em><b>Expression</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <p>
	 * If the meaning of the '<em>Expression</em>' attribute isn't clear,
	 * there really should be more of a description here...
	 * </p>
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Expression</em>' attribute.
	 * @see #setExpression(String)
	 * @see org.melanee.textdsl.models.weaving.M2TWeaving.M2TWeavingPackage#getExpressionWeavingLink_Expression()
	 * @model
	 * @generated
	 */
	String getExpression();

	/**
	 * Sets the value of the '{@link org.melanee.textdsl.models.weaving.M2TWeaving.ExpressionWeavingLink#getExpression <em>Expression</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Expression</em>' attribute.
	 * @see #getExpression()
	 * @generated
	 */
	void setExpression(String value);

	/**
	 * Returns the value of the '<em><b>Definition Context</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <p>
	 * If the meaning of the '<em>Definition Context</em>' reference isn't clear,
	 * there really should be more of a description here...
	 * </p>
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Definition Context</em>' reference.
	 * @see #setDefinitionContext(Clabject)
	 * @see org.melanee.textdsl.models.weaving.M2TWeaving.M2TWeavingPackage#getExpressionWeavingLink_DefinitionContext()
	 * @model
	 * @generated
	 */
	Clabject getDefinitionContext();

	/**
	 * Sets the value of the '{@link org.melanee.textdsl.models.weaving.M2TWeaving.ExpressionWeavingLink#getDefinitionContext <em>Definition Context</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Definition Context</em>' reference.
	 * @see #getDefinitionContext()
	 * @generated
	 */
	void setDefinitionContext(Clabject value);

} // ExpressionWeavingLink
