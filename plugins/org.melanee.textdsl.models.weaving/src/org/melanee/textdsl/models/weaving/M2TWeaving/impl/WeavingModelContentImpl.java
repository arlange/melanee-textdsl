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

import org.eclipse.emf.ecore.EClass;

import org.eclipse.emf.ecore.impl.MinimalEObjectImpl;

import org.melanee.textdsl.models.weaving.M2TWeaving.M2TWeavingPackage;
import org.melanee.textdsl.models.weaving.M2TWeaving.WeavingModelContent;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Weaving Model Content</b></em>'.
 * <!-- end-user-doc -->
 *
 * @generated
 */
public abstract class WeavingModelContentImpl extends MinimalEObjectImpl.Container implements WeavingModelContent {
	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected WeavingModelContentImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return M2TWeavingPackage.Literals.WEAVING_MODEL_CONTENT;
	}

} //WeavingModelContentImpl
