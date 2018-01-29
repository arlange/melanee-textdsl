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

import org.melanee.core.models.plm.PLM.ConnectionEnd;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Connection Value</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.melanee.textdsl.models.definition.textdef.ConnectionValue#getConnectionEnd <em>Connection End</em>}</li>
 * </ul>
 *
 * @see org.melanee.textdsl.models.definition.textdef.TextdefPackage#getConnectionValue()
 * @model
 * @generated
 */
public interface ConnectionValue extends Value {
	/**
	 * Returns the value of the '<em><b>Connection End</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <p>
	 * If the meaning of the '<em>Connection End</em>' reference isn't clear,
	 * there really should be more of a description here...
	 * </p>
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Connection End</em>' reference.
	 * @see #setConnectionEnd(ConnectionEnd)
	 * @see org.melanee.textdsl.models.definition.textdef.TextdefPackage#getConnectionValue_ConnectionEnd()
	 * @model keys="kind"
	 * @generated
	 */
	ConnectionEnd getConnectionEnd();

	/**
	 * Sets the value of the '{@link org.melanee.textdsl.models.definition.textdef.ConnectionValue#getConnectionEnd <em>Connection End</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Connection End</em>' reference.
	 * @see #getConnectionEnd()
	 * @generated
	 */
	void setConnectionEnd(ConnectionEnd value);

} // ConnectionValue
