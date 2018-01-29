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

import java.lang.reflect.InvocationTargetException;

import java.util.Collection;

import org.eclipse.emf.common.notify.Notification;
import org.eclipse.emf.common.notify.NotificationChain;

import org.eclipse.emf.common.util.EList;
import org.eclipse.emf.common.util.WrappedException;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.EOperation;
import org.eclipse.emf.ecore.InternalEObject;

import org.eclipse.emf.ecore.impl.ENotificationImpl;

import org.eclipse.emf.ecore.util.EObjectContainmentEList;
import org.eclipse.emf.ecore.util.InternalEList;

import org.melanee.core.models.plm.PLM.AbstractDSLVisualizer;
import org.melanee.core.models.plm.PLM.Clabject;
import org.melanee.core.models.plm.PLM.Element;
import org.melanee.core.models.plm.PLM.LMLVisualizer;
import org.melanee.core.models.plm.PLM.PLMPackage;

import org.melanee.core.models.plm.PLM.impl.AbstractDSLVisualizerImpl;

import org.melanee.textdsl.models.definition.textdef.Aspect;
import org.melanee.textdsl.models.definition.textdef.TextdefPackage;
import org.melanee.textdsl.models.definition.textdef.TextualVisualizationDescriptor;
import org.melanee.textdsl.models.definition.textdef.TextualVisualizer;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Textual Visualizer</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link org.melanee.textdsl.models.definition.textdef.impl.TextualVisualizerImpl#getContent <em>Content</em>}</li>
 *   <li>{@link org.melanee.textdsl.models.definition.textdef.impl.TextualVisualizerImpl#getRoot <em>Root</em>}</li>
 *   <li>{@link org.melanee.textdsl.models.definition.textdef.impl.TextualVisualizerImpl#getAspect <em>Aspect</em>}</li>
 * </ul>
 *
 * @generated
 */
public class TextualVisualizerImpl extends AbstractDSLVisualizerImpl implements TextualVisualizer {
	/**
	 * The cached value of the '{@link #getContent() <em>Content</em>}' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getContent()
	 * @generated
	 * @ordered
	 */
	protected EList<TextualVisualizationDescriptor> content;

	/**
	 * The cached value of the '{@link #getRoot() <em>Root</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getRoot()
	 * @generated
	 * @ordered
	 */
	protected Clabject root;

	/**
	 * The cached value of the '{@link #getAspect() <em>Aspect</em>}' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getAspect()
	 * @generated
	 * @ordered
	 */
	protected EList<Aspect> aspect;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected TextualVisualizerImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return TextdefPackage.Literals.TEXTUAL_VISUALIZER;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EList<TextualVisualizationDescriptor> getContent() {
		if (content == null) {
			content = new EObjectContainmentEList<TextualVisualizationDescriptor>(TextualVisualizationDescriptor.class, this, TextdefPackage.TEXTUAL_VISUALIZER__CONTENT);
		}
		return content;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public Clabject getRoot() {
		if (root != null && root.eIsProxy()) {
			InternalEObject oldRoot = (InternalEObject)root;
			root = (Clabject)eResolveProxy(oldRoot);
			if (root != oldRoot) {
				if (eNotificationRequired())
					eNotify(new ENotificationImpl(this, Notification.RESOLVE, TextdefPackage.TEXTUAL_VISUALIZER__ROOT, oldRoot, root));
			}
		}
		return root;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public Clabject basicGetRoot() {
		return root;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setRoot(Clabject newRoot) {
		Clabject oldRoot = root;
		root = newRoot;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, TextdefPackage.TEXTUAL_VISUALIZER__ROOT, oldRoot, root));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EList<Aspect> getAspect() {
		if (aspect == null) {
			aspect = new EObjectContainmentEList<Aspect>(Aspect.class, this, TextdefPackage.TEXTUAL_VISUALIZER__ASPECT);
		}
		return aspect;
	}

	/**
	 * The cached invocation delegate for the '{@link #getContainingPLMElement() <em>Get Containing PLM Element</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getContainingPLMElement()
	 * @generated
	 * @ordered
	 */
	protected static final EOperation.Internal.InvocationDelegate GET_CONTAINING_PLM_ELEMENT__EINVOCATION_DELEGATE = ((EOperation.Internal)TextdefPackage.Literals.TEXTUAL_VISUALIZER___GET_CONTAINING_PLM_ELEMENT).getInvocationDelegate();

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public Element getContainingPLMElement() {
		try {
			return (Element)GET_CONTAINING_PLM_ELEMENT__EINVOCATION_DELEGATE.dynamicInvoke(this, null);
		}
		catch (InvocationTargetException ite) {
			throw new WrappedException(ite);
		}
	}

	/**
	 * The cached invocation delegate for the '{@link #getContainingLMLVisualizer() <em>Get Containing LML Visualizer</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getContainingLMLVisualizer()
	 * @generated
	 * @ordered
	 */
	protected static final EOperation.Internal.InvocationDelegate GET_CONTAINING_LML_VISUALIZER__EINVOCATION_DELEGATE = ((EOperation.Internal)TextdefPackage.Literals.TEXTUAL_VISUALIZER___GET_CONTAINING_LML_VISUALIZER).getInvocationDelegate();

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public LMLVisualizer getContainingLMLVisualizer() {
		try {
			return (LMLVisualizer)GET_CONTAINING_LML_VISUALIZER__EINVOCATION_DELEGATE.dynamicInvoke(this, null);
		}
		catch (InvocationTargetException ite) {
			throw new WrappedException(ite);
		}
	}

	/**
	 * The cached invocation delegate for the '{@link #format() <em>Format</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #format()
	 * @generated
	 * @ordered
	 */
	protected static final EOperation.Internal.InvocationDelegate FORMAT__EINVOCATION_DELEGATE = ((EOperation.Internal)TextdefPackage.Literals.TEXTUAL_VISUALIZER___FORMAT).getInvocationDelegate();

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public String format() {
		try {
			return (String)FORMAT__EINVOCATION_DELEGATE.dynamicInvoke(this, null);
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
			case TextdefPackage.TEXTUAL_VISUALIZER__CONTENT:
				return ((InternalEList<?>)getContent()).basicRemove(otherEnd, msgs);
			case TextdefPackage.TEXTUAL_VISUALIZER__ASPECT:
				return ((InternalEList<?>)getAspect()).basicRemove(otherEnd, msgs);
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
			case TextdefPackage.TEXTUAL_VISUALIZER__CONTENT:
				return getContent();
			case TextdefPackage.TEXTUAL_VISUALIZER__ROOT:
				if (resolve) return getRoot();
				return basicGetRoot();
			case TextdefPackage.TEXTUAL_VISUALIZER__ASPECT:
				return getAspect();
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
			case TextdefPackage.TEXTUAL_VISUALIZER__CONTENT:
				getContent().clear();
				getContent().addAll((Collection<? extends TextualVisualizationDescriptor>)newValue);
				return;
			case TextdefPackage.TEXTUAL_VISUALIZER__ROOT:
				setRoot((Clabject)newValue);
				return;
			case TextdefPackage.TEXTUAL_VISUALIZER__ASPECT:
				getAspect().clear();
				getAspect().addAll((Collection<? extends Aspect>)newValue);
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
			case TextdefPackage.TEXTUAL_VISUALIZER__CONTENT:
				getContent().clear();
				return;
			case TextdefPackage.TEXTUAL_VISUALIZER__ROOT:
				setRoot((Clabject)null);
				return;
			case TextdefPackage.TEXTUAL_VISUALIZER__ASPECT:
				getAspect().clear();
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
			case TextdefPackage.TEXTUAL_VISUALIZER__CONTENT:
				return content != null && !content.isEmpty();
			case TextdefPackage.TEXTUAL_VISUALIZER__ROOT:
				return root != null;
			case TextdefPackage.TEXTUAL_VISUALIZER__ASPECT:
				return aspect != null && !aspect.isEmpty();
		}
		return super.eIsSet(featureID);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public int eDerivedOperationID(int baseOperationID, Class<?> baseClass) {
		if (baseClass == AbstractDSLVisualizer.class) {
			switch (baseOperationID) {
				case PLMPackage.ABSTRACT_DSL_VISUALIZER___FORMAT: return TextdefPackage.TEXTUAL_VISUALIZER___FORMAT;
				default: return super.eDerivedOperationID(baseOperationID, baseClass);
			}
		}
		return super.eDerivedOperationID(baseOperationID, baseClass);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object eInvoke(int operationID, EList<?> arguments) throws InvocationTargetException {
		switch (operationID) {
			case TextdefPackage.TEXTUAL_VISUALIZER___GET_CONTAINING_PLM_ELEMENT:
				return getContainingPLMElement();
			case TextdefPackage.TEXTUAL_VISUALIZER___GET_CONTAINING_LML_VISUALIZER:
				return getContainingLMLVisualizer();
			case TextdefPackage.TEXTUAL_VISUALIZER___FORMAT:
				return format();
		}
		return super.eInvoke(operationID, arguments);
	}

} //TextualVisualizerImpl
