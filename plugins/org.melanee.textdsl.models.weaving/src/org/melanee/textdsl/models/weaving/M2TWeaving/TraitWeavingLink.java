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

import org.eclipse.emf.ecore.EStructuralFeature;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Trait Weaving Link</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.melanee.textdsl.models.weaving.M2TWeaving.TraitWeavingLink#getTrait <em>Trait</em>}</li>
 * </ul>
 *
 * @see org.melanee.textdsl.models.weaving.M2TWeaving.M2TWeavingPackage#getTraitWeavingLink()
 * @model
 * @generated
 */
public interface TraitWeavingLink extends WeavingLink {
	/**
	 * Returns the value of the '<em><b>Trait</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <p>
	 * If the meaning of the '<em>Trait</em>' reference isn't clear,
	 * there really should be more of a description here...
	 * </p>
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Trait</em>' reference.
	 * @see #setTrait(EStructuralFeature)
	 * @see org.melanee.textdsl.models.weaving.M2TWeaving.M2TWeavingPackage#getTraitWeavingLink_Trait()
	 * @model
	 * @generated
	 */
	EStructuralFeature getTrait();

	/**
	 * Sets the value of the '{@link org.melanee.textdsl.models.weaving.M2TWeaving.TraitWeavingLink#getTrait <em>Trait</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Trait</em>' reference.
	 * @see #getTrait()
	 * @generated
	 */
	void setTrait(EStructuralFeature value);

} // TraitWeavingLink
