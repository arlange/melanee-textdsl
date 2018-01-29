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

import java.lang.reflect.InvocationTargetException;

import java.util.Collection;

import org.eclipse.emf.common.notify.NotificationChain;

import org.eclipse.emf.common.util.BasicEList;
import org.eclipse.emf.common.util.EList;
import org.eclipse.emf.common.util.WrappedException;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.EObject;
import org.eclipse.emf.ecore.EOperation;
import org.eclipse.emf.ecore.InternalEObject;

import org.eclipse.emf.ecore.impl.MinimalEObjectImpl;

import org.eclipse.emf.ecore.util.EObjectContainmentEList;
import org.eclipse.emf.ecore.util.InternalEList;

import org.melanee.textdsl.models.weaving.M2TWeaving.M2TWeavingPackage;
import org.melanee.textdsl.models.weaving.M2TWeaving.SearchStrategy;
import org.melanee.textdsl.models.weaving.M2TWeaving.TextElement;
import org.melanee.textdsl.models.weaving.M2TWeaving.WeavingLink;
import org.melanee.textdsl.models.weaving.M2TWeaving.WeavingModel;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Weaving Model</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link org.melanee.textdsl.models.weaving.M2TWeaving.impl.WeavingModelImpl#getLinks <em>Links</em>}</li>
 * </ul>
 *
 * @generated
 */
public class WeavingModelImpl extends MinimalEObjectImpl.Container implements WeavingModel {
	/**
	 * The cached value of the '{@link #getLinks() <em>Links</em>}' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getLinks()
	 * @generated
	 * @ordered
	 */
	protected EList<WeavingLink> links;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected WeavingModelImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return M2TWeavingPackage.Literals.WEAVING_MODEL;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EList<WeavingLink> getLinks() {
		if (links == null) {
			links = new EObjectContainmentEList<WeavingLink>(WeavingLink.class, this, M2TWeavingPackage.WEAVING_MODEL__LINKS);
		}
		return links;
	}

	/**
	 * The cached invocation delegate for the '{@link #findModelElementWeavingLinkForPLMElement(org.eclipse.emf.ecore.EObject) <em>Find Model Element Weaving Link For PLM Element</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #findModelElementWeavingLinkForPLMElement(org.eclipse.emf.ecore.EObject)
	 * @generated
	 * @ordered
	 */
	protected static final EOperation.Internal.InvocationDelegate FIND_MODEL_ELEMENT_WEAVING_LINK_FOR_PLM_ELEMENT_EOBJECT__EINVOCATION_DELEGATE = ((EOperation.Internal)M2TWeavingPackage.Literals.WEAVING_MODEL___FIND_MODEL_ELEMENT_WEAVING_LINK_FOR_PLM_ELEMENT__EOBJECT).getInvocationDelegate();

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<WeavingLink> findModelElementWeavingLinkForPLMElement(EObject element) {
		try {
			return (EList<WeavingLink>)FIND_MODEL_ELEMENT_WEAVING_LINK_FOR_PLM_ELEMENT_EOBJECT__EINVOCATION_DELEGATE.dynamicInvoke(this, new BasicEList.UnmodifiableEList<Object>(1, new Object[]{element}));
		}
		catch (InvocationTargetException ite) {
			throw new WrappedException(ite);
		}
	}

	/**
	 * The cached invocation delegate for the '{@link #findTraitWeavingLinkForPLMElement(org.eclipse.emf.ecore.EObject) <em>Find Trait Weaving Link For PLM Element</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #findTraitWeavingLinkForPLMElement(org.eclipse.emf.ecore.EObject)
	 * @generated
	 * @ordered
	 */
	protected static final EOperation.Internal.InvocationDelegate FIND_TRAIT_WEAVING_LINK_FOR_PLM_ELEMENT_EOBJECT__EINVOCATION_DELEGATE = ((EOperation.Internal)M2TWeavingPackage.Literals.WEAVING_MODEL___FIND_TRAIT_WEAVING_LINK_FOR_PLM_ELEMENT__EOBJECT).getInvocationDelegate();

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<WeavingLink> findTraitWeavingLinkForPLMElement(EObject element) {
		try {
			return (EList<WeavingLink>)FIND_TRAIT_WEAVING_LINK_FOR_PLM_ELEMENT_EOBJECT__EINVOCATION_DELEGATE.dynamicInvoke(this, new BasicEList.UnmodifiableEList<Object>(1, new Object[]{element}));
		}
		catch (InvocationTargetException ite) {
			throw new WrappedException(ite);
		}
	}

	/**
	 * The cached invocation delegate for the '{@link #findTextElementForOffset(int) <em>Find Text Element For Offset</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #findTextElementForOffset(int)
	 * @generated
	 * @ordered
	 */
	protected static final EOperation.Internal.InvocationDelegate FIND_TEXT_ELEMENT_FOR_OFFSET_INT__EINVOCATION_DELEGATE = ((EOperation.Internal)M2TWeavingPackage.Literals.WEAVING_MODEL___FIND_TEXT_ELEMENT_FOR_OFFSET__INT).getInvocationDelegate();

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<TextElement> findTextElementForOffset(int offset) {
		try {
			return (EList<TextElement>)FIND_TEXT_ELEMENT_FOR_OFFSET_INT__EINVOCATION_DELEGATE.dynamicInvoke(this, new BasicEList.UnmodifiableEList<Object>(1, new Object[]{offset}));
		}
		catch (InvocationTargetException ite) {
			throw new WrappedException(ite);
		}
	}

	/**
	 * The cached invocation delegate for the '{@link #findTextElementForOffset(int, org.melanee.textdsl.models.weaving.M2TWeaving.SearchStrategy) <em>Find Text Element For Offset</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #findTextElementForOffset(int, org.melanee.textdsl.models.weaving.M2TWeaving.SearchStrategy)
	 * @generated
	 * @ordered
	 */
	protected static final EOperation.Internal.InvocationDelegate FIND_TEXT_ELEMENT_FOR_OFFSET_INT_SEARCH_STRATEGY__EINVOCATION_DELEGATE = ((EOperation.Internal)M2TWeavingPackage.Literals.WEAVING_MODEL___FIND_TEXT_ELEMENT_FOR_OFFSET__INT_SEARCHSTRATEGY).getInvocationDelegate();

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<TextElement> findTextElementForOffset(int offset, SearchStrategy strategy) {
		try {
			return (EList<TextElement>)FIND_TEXT_ELEMENT_FOR_OFFSET_INT_SEARCH_STRATEGY__EINVOCATION_DELEGATE.dynamicInvoke(this, new BasicEList.UnmodifiableEList<Object>(2, new Object[]{offset, strategy}));
		}
		catch (InvocationTargetException ite) {
			throw new WrappedException(ite);
		}
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public NotificationChain eInverseRemove(InternalEObject otherEnd, int featureID, NotificationChain msgs) {
		switch (featureID) {
			case M2TWeavingPackage.WEAVING_MODEL__LINKS:
				return ((InternalEList<?>)getLinks()).basicRemove(otherEnd, msgs);
		}
		return super.eInverseRemove(otherEnd, featureID, msgs);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object eGet(int featureID, boolean resolve, boolean coreType) {
		switch (featureID) {
			case M2TWeavingPackage.WEAVING_MODEL__LINKS:
				return getLinks();
		}
		return super.eGet(featureID, resolve, coreType);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	@Override
	public void eSet(int featureID, Object newValue) {
		switch (featureID) {
			case M2TWeavingPackage.WEAVING_MODEL__LINKS:
				getLinks().clear();
				getLinks().addAll((Collection<? extends WeavingLink>)newValue);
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
			case M2TWeavingPackage.WEAVING_MODEL__LINKS:
				getLinks().clear();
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
			case M2TWeavingPackage.WEAVING_MODEL__LINKS:
				return links != null && !links.isEmpty();
		}
		return super.eIsSet(featureID);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object eInvoke(int operationID, EList<?> arguments) throws InvocationTargetException {
		switch (operationID) {
			case M2TWeavingPackage.WEAVING_MODEL___FIND_MODEL_ELEMENT_WEAVING_LINK_FOR_PLM_ELEMENT__EOBJECT:
				return findModelElementWeavingLinkForPLMElement((EObject)arguments.get(0));
			case M2TWeavingPackage.WEAVING_MODEL___FIND_TRAIT_WEAVING_LINK_FOR_PLM_ELEMENT__EOBJECT:
				return findTraitWeavingLinkForPLMElement((EObject)arguments.get(0));
			case M2TWeavingPackage.WEAVING_MODEL___FIND_TEXT_ELEMENT_FOR_OFFSET__INT:
				return findTextElementForOffset((Integer)arguments.get(0));
			case M2TWeavingPackage.WEAVING_MODEL___FIND_TEXT_ELEMENT_FOR_OFFSET__INT_SEARCHSTRATEGY:
				return findTextElementForOffset((Integer)arguments.get(0), (SearchStrategy)arguments.get(1));
		}
		return super.eInvoke(operationID, arguments);
	}

} //WeavingModelImpl
