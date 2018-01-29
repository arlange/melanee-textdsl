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
 * A representation of the model object '<em><b>Standard Color</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.melanee.textdsl.models.definition.textdef.StandardColor#getColor <em>Color</em>}</li>
 * </ul>
 *
 * @see org.melanee.textdsl.models.definition.textdef.TextdefPackage#getStandardColor()
 * @model
 * @generated
 */
public interface StandardColor extends AbstractColor {
	/**
	 * Returns the value of the '<em><b>Color</b></em>' attribute.
	 * The literals are from the enumeration {@link org.melanee.textdsl.models.definition.textdef.ColorEnumeration}.
	 * <!-- begin-user-doc -->
	 * <p>
	 * If the meaning of the '<em>Color</em>' attribute isn't clear,
	 * there really should be more of a description here...
	 * </p>
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Color</em>' attribute.
	 * @see org.melanee.textdsl.models.definition.textdef.ColorEnumeration
	 * @see #setColor(ColorEnumeration)
	 * @see org.melanee.textdsl.models.definition.textdef.TextdefPackage#getStandardColor_Color()
	 * @model
	 * @generated
	 */
	ColorEnumeration getColor();

	/**
	 * Sets the value of the '{@link org.melanee.textdsl.models.definition.textdef.StandardColor#getColor <em>Color</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Color</em>' attribute.
	 * @see org.melanee.textdsl.models.definition.textdef.ColorEnumeration
	 * @see #getColor()
	 * @generated
	 */
	void setColor(ColorEnumeration value);

} // StandardColor
