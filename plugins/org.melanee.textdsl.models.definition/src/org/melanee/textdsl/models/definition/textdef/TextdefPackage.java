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

import org.eclipse.emf.ecore.EAttribute;
import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.EEnum;
import org.eclipse.emf.ecore.EOperation;
import org.eclipse.emf.ecore.EPackage;
import org.eclipse.emf.ecore.EReference;

import org.melanee.core.models.plm.PLM.PLMPackage;

/**
 * <!-- begin-user-doc -->
 * The <b>Package</b> for the model.
 * It contains accessors for the meta objects to represent
 * <ul>
 *   <li>each class,</li>
 *   <li>each feature of each class,</li>
 *   <li>each operation of each class,</li>
 *   <li>each enum,</li>
 *   <li>and each data type</li>
 * </ul>
 * <!-- end-user-doc -->
 * @see org.melanee.textdsl.models.definition.textdef.TextdefFactory
 * @model kind="package"
 *        annotation="http://www.eclipse.org/emf/2002/Ecore invocationDelegates='http://www.eclipse.org/emf/2002/Ecore/OCL' settingDelegates='http://www.eclipse.org/emf/2002/Ecore/OCL' validationDelegates='http://www.eclipse.org/emf/2002/Ecore/OCL'"
 * @generated
 */
public interface TextdefPackage extends EPackage {
	/**
	 * The package name.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	String eNAME = "textdef";

	/**
	 * The package namespace URI.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	String eNS_URI = "http://melanee.org/textdef";

	/**
	 * The package namespace name.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	String eNS_PREFIX = "textdef";

	/**
	 * The singleton instance of the package.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	TextdefPackage eINSTANCE = org.melanee.textdsl.models.definition.textdef.impl.TextdefPackageImpl.init();

	/**
	 * The meta object id for the '{@link org.melanee.textdsl.models.definition.textdef.impl.TextualVisualizerImpl <em>Textual Visualizer</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.melanee.textdsl.models.definition.textdef.impl.TextualVisualizerImpl
	 * @see org.melanee.textdsl.models.definition.textdef.impl.TextdefPackageImpl#getTextualVisualizer()
	 * @generated
	 */
	int TEXTUAL_VISUALIZER = 0;

	/**
	 * The feature id for the '<em><b>Instance Level</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TEXTUAL_VISUALIZER__INSTANCE_LEVEL = PLMPackage.ABSTRACT_DSL_VISUALIZER__INSTANCE_LEVEL;

	/**
	 * The feature id for the '<em><b>Notation</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TEXTUAL_VISUALIZER__NOTATION = PLMPackage.ABSTRACT_DSL_VISUALIZER__NOTATION;

	/**
	 * The feature id for the '<em><b>Content</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TEXTUAL_VISUALIZER__CONTENT = PLMPackage.ABSTRACT_DSL_VISUALIZER_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Root</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TEXTUAL_VISUALIZER__ROOT = PLMPackage.ABSTRACT_DSL_VISUALIZER_FEATURE_COUNT + 1;

	/**
	 * The feature id for the '<em><b>Aspect</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TEXTUAL_VISUALIZER__ASPECT = PLMPackage.ABSTRACT_DSL_VISUALIZER_FEATURE_COUNT + 2;

	/**
	 * The number of structural features of the '<em>Textual Visualizer</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TEXTUAL_VISUALIZER_FEATURE_COUNT = PLMPackage.ABSTRACT_DSL_VISUALIZER_FEATURE_COUNT + 3;

	/**
	 * The operation id for the '<em>Get Containing PLM Element</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TEXTUAL_VISUALIZER___GET_CONTAINING_PLM_ELEMENT = PLMPackage.ABSTRACT_DSL_VISUALIZER_OPERATION_COUNT + 0;

	/**
	 * The operation id for the '<em>Get Containing LML Visualizer</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TEXTUAL_VISUALIZER___GET_CONTAINING_LML_VISUALIZER = PLMPackage.ABSTRACT_DSL_VISUALIZER_OPERATION_COUNT + 1;

	/**
	 * The operation id for the '<em>Format</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TEXTUAL_VISUALIZER___FORMAT = PLMPackage.ABSTRACT_DSL_VISUALIZER_OPERATION_COUNT + 2;

	/**
	 * The number of operations of the '<em>Textual Visualizer</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TEXTUAL_VISUALIZER_OPERATION_COUNT = PLMPackage.ABSTRACT_DSL_VISUALIZER_OPERATION_COUNT + 3;

	/**
	 * The meta object id for the '{@link org.melanee.textdsl.models.definition.textdef.impl.TextualVisualizationDescriptorImpl <em>Textual Visualization Descriptor</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.melanee.textdsl.models.definition.textdef.impl.TextualVisualizationDescriptorImpl
	 * @see org.melanee.textdsl.models.definition.textdef.impl.TextdefPackageImpl#getTextualVisualizationDescriptor()
	 * @generated
	 */
	int TEXTUAL_VISUALIZATION_DESCRIPTOR = 1;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TEXTUAL_VISUALIZATION_DESCRIPTOR__NAME = 0;

	/**
	 * The feature id for the '<em><b>Condition</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TEXTUAL_VISUALIZATION_DESCRIPTOR__CONDITION = 1;

	/**
	 * The feature id for the '<em><b>Color</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TEXTUAL_VISUALIZATION_DESCRIPTOR__COLOR = 2;

	/**
	 * The number of structural features of the '<em>Textual Visualization Descriptor</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TEXTUAL_VISUALIZATION_DESCRIPTOR_FEATURE_COUNT = 3;

	/**
	 * The operation id for the '<em>Get Containing PLM Element</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TEXTUAL_VISUALIZATION_DESCRIPTOR___GET_CONTAINING_PLM_ELEMENT = 0;

	/**
	 * The operation id for the '<em>Get Containing Textual Visualizer</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TEXTUAL_VISUALIZATION_DESCRIPTOR___GET_CONTAINING_TEXTUAL_VISUALIZER = 1;

	/**
	 * The number of operations of the '<em>Textual Visualization Descriptor</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TEXTUAL_VISUALIZATION_DESCRIPTOR_OPERATION_COUNT = 2;

	/**
	 * The meta object id for the '{@link org.melanee.textdsl.models.definition.textdef.impl.LiteralImpl <em>Literal</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.melanee.textdsl.models.definition.textdef.impl.LiteralImpl
	 * @see org.melanee.textdsl.models.definition.textdef.impl.TextdefPackageImpl#getLiteral()
	 * @generated
	 */
	int LITERAL = 2;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LITERAL__NAME = TEXTUAL_VISUALIZATION_DESCRIPTOR__NAME;

	/**
	 * The feature id for the '<em><b>Condition</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LITERAL__CONDITION = TEXTUAL_VISUALIZATION_DESCRIPTOR__CONDITION;

	/**
	 * The feature id for the '<em><b>Color</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LITERAL__COLOR = TEXTUAL_VISUALIZATION_DESCRIPTOR__COLOR;

	/**
	 * The feature id for the '<em><b>Lower</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LITERAL__LOWER = TEXTUAL_VISUALIZATION_DESCRIPTOR_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Upper</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LITERAL__UPPER = TEXTUAL_VISUALIZATION_DESCRIPTOR_FEATURE_COUNT + 1;

	/**
	 * The feature id for the '<em><b>Literal</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LITERAL__LITERAL = TEXTUAL_VISUALIZATION_DESCRIPTOR_FEATURE_COUNT + 2;

	/**
	 * The number of structural features of the '<em>Literal</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LITERAL_FEATURE_COUNT = TEXTUAL_VISUALIZATION_DESCRIPTOR_FEATURE_COUNT + 3;

	/**
	 * The operation id for the '<em>Get Containing PLM Element</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LITERAL___GET_CONTAINING_PLM_ELEMENT = TEXTUAL_VISUALIZATION_DESCRIPTOR___GET_CONTAINING_PLM_ELEMENT;

	/**
	 * The operation id for the '<em>Get Containing Textual Visualizer</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LITERAL___GET_CONTAINING_TEXTUAL_VISUALIZER = TEXTUAL_VISUALIZATION_DESCRIPTOR___GET_CONTAINING_TEXTUAL_VISUALIZER;

	/**
	 * The number of operations of the '<em>Literal</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LITERAL_OPERATION_COUNT = TEXTUAL_VISUALIZATION_DESCRIPTOR_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link org.melanee.textdsl.models.definition.textdef.impl.ValueImpl <em>Value</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.melanee.textdsl.models.definition.textdef.impl.ValueImpl
	 * @see org.melanee.textdsl.models.definition.textdef.impl.TextdefPackageImpl#getValue()
	 * @generated
	 */
	int VALUE = 3;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int VALUE__NAME = TEXTUAL_VISUALIZATION_DESCRIPTOR__NAME;

	/**
	 * The feature id for the '<em><b>Condition</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int VALUE__CONDITION = TEXTUAL_VISUALIZATION_DESCRIPTOR__CONDITION;

	/**
	 * The feature id for the '<em><b>Color</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int VALUE__COLOR = TEXTUAL_VISUALIZATION_DESCRIPTOR__COLOR;

	/**
	 * The number of structural features of the '<em>Value</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int VALUE_FEATURE_COUNT = TEXTUAL_VISUALIZATION_DESCRIPTOR_FEATURE_COUNT + 0;

	/**
	 * The operation id for the '<em>Get Containing PLM Element</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int VALUE___GET_CONTAINING_PLM_ELEMENT = TEXTUAL_VISUALIZATION_DESCRIPTOR___GET_CONTAINING_PLM_ELEMENT;

	/**
	 * The operation id for the '<em>Get Containing Textual Visualizer</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int VALUE___GET_CONTAINING_TEXTUAL_VISUALIZER = TEXTUAL_VISUALIZATION_DESCRIPTOR___GET_CONTAINING_TEXTUAL_VISUALIZER;

	/**
	 * The operation id for the '<em>Is Attribute</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int VALUE___IS_ATTRIBUTE = TEXTUAL_VISUALIZATION_DESCRIPTOR_OPERATION_COUNT + 0;

	/**
	 * The number of operations of the '<em>Value</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int VALUE_OPERATION_COUNT = TEXTUAL_VISUALIZATION_DESCRIPTOR_OPERATION_COUNT + 1;

	/**
	 * The meta object id for the '{@link org.melanee.textdsl.models.definition.textdef.impl.ConnectionValueImpl <em>Connection Value</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.melanee.textdsl.models.definition.textdef.impl.ConnectionValueImpl
	 * @see org.melanee.textdsl.models.definition.textdef.impl.TextdefPackageImpl#getConnectionValue()
	 * @generated
	 */
	int CONNECTION_VALUE = 4;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CONNECTION_VALUE__NAME = VALUE__NAME;

	/**
	 * The feature id for the '<em><b>Condition</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CONNECTION_VALUE__CONDITION = VALUE__CONDITION;

	/**
	 * The feature id for the '<em><b>Color</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CONNECTION_VALUE__COLOR = VALUE__COLOR;

	/**
	 * The feature id for the '<em><b>Connection End</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CONNECTION_VALUE__CONNECTION_END = VALUE_FEATURE_COUNT + 0;

	/**
	 * The number of structural features of the '<em>Connection Value</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CONNECTION_VALUE_FEATURE_COUNT = VALUE_FEATURE_COUNT + 1;

	/**
	 * The operation id for the '<em>Get Containing PLM Element</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CONNECTION_VALUE___GET_CONTAINING_PLM_ELEMENT = VALUE___GET_CONTAINING_PLM_ELEMENT;

	/**
	 * The operation id for the '<em>Get Containing Textual Visualizer</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CONNECTION_VALUE___GET_CONTAINING_TEXTUAL_VISUALIZER = VALUE___GET_CONTAINING_TEXTUAL_VISUALIZER;

	/**
	 * The operation id for the '<em>Is Attribute</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CONNECTION_VALUE___IS_ATTRIBUTE = VALUE___IS_ATTRIBUTE;

	/**
	 * The number of operations of the '<em>Connection Value</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CONNECTION_VALUE_OPERATION_COUNT = VALUE_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link org.melanee.textdsl.models.definition.textdef.impl.ExpressionValueImpl <em>Expression Value</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.melanee.textdsl.models.definition.textdef.impl.ExpressionValueImpl
	 * @see org.melanee.textdsl.models.definition.textdef.impl.TextdefPackageImpl#getExpressionValue()
	 * @generated
	 */
	int EXPRESSION_VALUE = 5;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EXPRESSION_VALUE__NAME = VALUE__NAME;

	/**
	 * The feature id for the '<em><b>Condition</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EXPRESSION_VALUE__CONDITION = VALUE__CONDITION;

	/**
	 * The feature id for the '<em><b>Color</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EXPRESSION_VALUE__COLOR = VALUE__COLOR;

	/**
	 * The feature id for the '<em><b>Expression</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EXPRESSION_VALUE__EXPRESSION = VALUE_FEATURE_COUNT + 0;

	/**
	 * The number of structural features of the '<em>Expression Value</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EXPRESSION_VALUE_FEATURE_COUNT = VALUE_FEATURE_COUNT + 1;

	/**
	 * The operation id for the '<em>Get Containing PLM Element</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EXPRESSION_VALUE___GET_CONTAINING_PLM_ELEMENT = VALUE___GET_CONTAINING_PLM_ELEMENT;

	/**
	 * The operation id for the '<em>Get Containing Textual Visualizer</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EXPRESSION_VALUE___GET_CONTAINING_TEXTUAL_VISUALIZER = VALUE___GET_CONTAINING_TEXTUAL_VISUALIZER;

	/**
	 * The operation id for the '<em>Is Attribute</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EXPRESSION_VALUE___IS_ATTRIBUTE = VALUE___IS_ATTRIBUTE;

	/**
	 * The number of operations of the '<em>Expression Value</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EXPRESSION_VALUE_OPERATION_COUNT = VALUE_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link org.melanee.textdsl.models.definition.textdef.impl.AttributeValueImpl <em>Attribute Value</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.melanee.textdsl.models.definition.textdef.impl.AttributeValueImpl
	 * @see org.melanee.textdsl.models.definition.textdef.impl.TextdefPackageImpl#getAttributeValue()
	 * @generated
	 */
	int ATTRIBUTE_VALUE = 6;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ATTRIBUTE_VALUE__NAME = VALUE__NAME;

	/**
	 * The feature id for the '<em><b>Condition</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ATTRIBUTE_VALUE__CONDITION = VALUE__CONDITION;

	/**
	 * The feature id for the '<em><b>Color</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ATTRIBUTE_VALUE__COLOR = VALUE__COLOR;

	/**
	 * The feature id for the '<em><b>Attribute</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ATTRIBUTE_VALUE__ATTRIBUTE = VALUE_FEATURE_COUNT + 0;

	/**
	 * The number of structural features of the '<em>Attribute Value</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ATTRIBUTE_VALUE_FEATURE_COUNT = VALUE_FEATURE_COUNT + 1;

	/**
	 * The operation id for the '<em>Get Containing PLM Element</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ATTRIBUTE_VALUE___GET_CONTAINING_PLM_ELEMENT = VALUE___GET_CONTAINING_PLM_ELEMENT;

	/**
	 * The operation id for the '<em>Get Containing Textual Visualizer</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ATTRIBUTE_VALUE___GET_CONTAINING_TEXTUAL_VISUALIZER = VALUE___GET_CONTAINING_TEXTUAL_VISUALIZER;

	/**
	 * The operation id for the '<em>Is Attribute</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ATTRIBUTE_VALUE___IS_ATTRIBUTE = VALUE___IS_ATTRIBUTE;

	/**
	 * The number of operations of the '<em>Attribute Value</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ATTRIBUTE_VALUE_OPERATION_COUNT = VALUE_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link org.melanee.textdsl.models.definition.textdef.impl.BooleanValueImpl <em>Boolean Value</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.melanee.textdsl.models.definition.textdef.impl.BooleanValueImpl
	 * @see org.melanee.textdsl.models.definition.textdef.impl.TextdefPackageImpl#getBooleanValue()
	 * @generated
	 */
	int BOOLEAN_VALUE = 7;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int BOOLEAN_VALUE__NAME = ATTRIBUTE_VALUE__NAME;

	/**
	 * The feature id for the '<em><b>Condition</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int BOOLEAN_VALUE__CONDITION = ATTRIBUTE_VALUE__CONDITION;

	/**
	 * The feature id for the '<em><b>Color</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int BOOLEAN_VALUE__COLOR = ATTRIBUTE_VALUE__COLOR;

	/**
	 * The feature id for the '<em><b>Attribute</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int BOOLEAN_VALUE__ATTRIBUTE = ATTRIBUTE_VALUE__ATTRIBUTE;

	/**
	 * The feature id for the '<em><b>True Literal</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int BOOLEAN_VALUE__TRUE_LITERAL = ATTRIBUTE_VALUE_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>False Literal</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int BOOLEAN_VALUE__FALSE_LITERAL = ATTRIBUTE_VALUE_FEATURE_COUNT + 1;

	/**
	 * The feature id for the '<em><b>Hide False</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int BOOLEAN_VALUE__HIDE_FALSE = ATTRIBUTE_VALUE_FEATURE_COUNT + 2;

	/**
	 * The number of structural features of the '<em>Boolean Value</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int BOOLEAN_VALUE_FEATURE_COUNT = ATTRIBUTE_VALUE_FEATURE_COUNT + 3;

	/**
	 * The operation id for the '<em>Get Containing PLM Element</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int BOOLEAN_VALUE___GET_CONTAINING_PLM_ELEMENT = ATTRIBUTE_VALUE___GET_CONTAINING_PLM_ELEMENT;

	/**
	 * The operation id for the '<em>Get Containing Textual Visualizer</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int BOOLEAN_VALUE___GET_CONTAINING_TEXTUAL_VISUALIZER = ATTRIBUTE_VALUE___GET_CONTAINING_TEXTUAL_VISUALIZER;

	/**
	 * The operation id for the '<em>Is Attribute</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int BOOLEAN_VALUE___IS_ATTRIBUTE = ATTRIBUTE_VALUE___IS_ATTRIBUTE;

	/**
	 * The number of operations of the '<em>Boolean Value</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int BOOLEAN_VALUE_OPERATION_COUNT = ATTRIBUTE_VALUE_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link org.melanee.textdsl.models.definition.textdef.impl.EnumerationValueImpl <em>Enumeration Value</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.melanee.textdsl.models.definition.textdef.impl.EnumerationValueImpl
	 * @see org.melanee.textdsl.models.definition.textdef.impl.TextdefPackageImpl#getEnumerationValue()
	 * @generated
	 */
	int ENUMERATION_VALUE = 8;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ENUMERATION_VALUE__NAME = ATTRIBUTE_VALUE__NAME;

	/**
	 * The feature id for the '<em><b>Condition</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ENUMERATION_VALUE__CONDITION = ATTRIBUTE_VALUE__CONDITION;

	/**
	 * The feature id for the '<em><b>Color</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ENUMERATION_VALUE__COLOR = ATTRIBUTE_VALUE__COLOR;

	/**
	 * The feature id for the '<em><b>Attribute</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ENUMERATION_VALUE__ATTRIBUTE = ATTRIBUTE_VALUE__ATTRIBUTE;

	/**
	 * The feature id for the '<em><b>Mappings</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ENUMERATION_VALUE__MAPPINGS = ATTRIBUTE_VALUE_FEATURE_COUNT + 0;

	/**
	 * The number of structural features of the '<em>Enumeration Value</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ENUMERATION_VALUE_FEATURE_COUNT = ATTRIBUTE_VALUE_FEATURE_COUNT + 1;

	/**
	 * The operation id for the '<em>Get Containing PLM Element</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ENUMERATION_VALUE___GET_CONTAINING_PLM_ELEMENT = ATTRIBUTE_VALUE___GET_CONTAINING_PLM_ELEMENT;

	/**
	 * The operation id for the '<em>Get Containing Textual Visualizer</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ENUMERATION_VALUE___GET_CONTAINING_TEXTUAL_VISUALIZER = ATTRIBUTE_VALUE___GET_CONTAINING_TEXTUAL_VISUALIZER;

	/**
	 * The operation id for the '<em>Is Attribute</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ENUMERATION_VALUE___IS_ATTRIBUTE = ATTRIBUTE_VALUE___IS_ATTRIBUTE;

	/**
	 * The number of operations of the '<em>Enumeration Value</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ENUMERATION_VALUE_OPERATION_COUNT = ATTRIBUTE_VALUE_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link org.melanee.textdsl.models.definition.textdef.impl.EnumerationLiteralMappingImpl <em>Enumeration Literal Mapping</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.melanee.textdsl.models.definition.textdef.impl.EnumerationLiteralMappingImpl
	 * @see org.melanee.textdsl.models.definition.textdef.impl.TextdefPackageImpl#getEnumerationLiteralMapping()
	 * @generated
	 */
	int ENUMERATION_LITERAL_MAPPING = 9;

	/**
	 * The feature id for the '<em><b>Enumeration Literal</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ENUMERATION_LITERAL_MAPPING__ENUMERATION_LITERAL = 0;

	/**
	 * The feature id for the '<em><b>Literal</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ENUMERATION_LITERAL_MAPPING__LITERAL = 1;

	/**
	 * The number of structural features of the '<em>Enumeration Literal Mapping</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ENUMERATION_LITERAL_MAPPING_FEATURE_COUNT = 2;

	/**
	 * The number of operations of the '<em>Enumeration Literal Mapping</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ENUMERATION_LITERAL_MAPPING_OPERATION_COUNT = 0;

	/**
	 * The meta object id for the '{@link org.melanee.textdsl.models.definition.textdef.impl.AbstractColorImpl <em>Abstract Color</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.melanee.textdsl.models.definition.textdef.impl.AbstractColorImpl
	 * @see org.melanee.textdsl.models.definition.textdef.impl.TextdefPackageImpl#getAbstractColor()
	 * @generated
	 */
	int ABSTRACT_COLOR = 10;

	/**
	 * The number of structural features of the '<em>Abstract Color</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ABSTRACT_COLOR_FEATURE_COUNT = 0;

	/**
	 * The number of operations of the '<em>Abstract Color</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ABSTRACT_COLOR_OPERATION_COUNT = 0;

	/**
	 * The meta object id for the '{@link org.melanee.textdsl.models.definition.textdef.impl.StandardColorImpl <em>Standard Color</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.melanee.textdsl.models.definition.textdef.impl.StandardColorImpl
	 * @see org.melanee.textdsl.models.definition.textdef.impl.TextdefPackageImpl#getStandardColor()
	 * @generated
	 */
	int STANDARD_COLOR = 11;

	/**
	 * The feature id for the '<em><b>Color</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int STANDARD_COLOR__COLOR = ABSTRACT_COLOR_FEATURE_COUNT + 0;

	/**
	 * The number of structural features of the '<em>Standard Color</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int STANDARD_COLOR_FEATURE_COUNT = ABSTRACT_COLOR_FEATURE_COUNT + 1;

	/**
	 * The number of operations of the '<em>Standard Color</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int STANDARD_COLOR_OPERATION_COUNT = ABSTRACT_COLOR_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link org.melanee.textdsl.models.definition.textdef.impl.RGBColorImpl <em>RGB Color</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.melanee.textdsl.models.definition.textdef.impl.RGBColorImpl
	 * @see org.melanee.textdsl.models.definition.textdef.impl.TextdefPackageImpl#getRGBColor()
	 * @generated
	 */
	int RGB_COLOR = 12;

	/**
	 * The feature id for the '<em><b>R</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int RGB_COLOR__R = ABSTRACT_COLOR_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>G</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int RGB_COLOR__G = ABSTRACT_COLOR_FEATURE_COUNT + 1;

	/**
	 * The feature id for the '<em><b>B</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int RGB_COLOR__B = ABSTRACT_COLOR_FEATURE_COUNT + 2;

	/**
	 * The number of structural features of the '<em>RGB Color</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int RGB_COLOR_FEATURE_COUNT = ABSTRACT_COLOR_FEATURE_COUNT + 3;

	/**
	 * The number of operations of the '<em>RGB Color</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int RGB_COLOR_OPERATION_COUNT = ABSTRACT_COLOR_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link org.melanee.textdsl.models.definition.textdef.impl.AspectImpl <em>Aspect</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.melanee.textdsl.models.definition.textdef.impl.AspectImpl
	 * @see org.melanee.textdsl.models.definition.textdef.impl.TextdefPackageImpl#getAspect()
	 * @generated
	 */
	int ASPECT = 13;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ASPECT__NAME = 0;

	/**
	 * The feature id for the '<em><b>Condition</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ASPECT__CONDITION = 1;

	/**
	 * The feature id for the '<em><b>Kind</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ASPECT__KIND = 2;

	/**
	 * The feature id for the '<em><b>Content</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ASPECT__CONTENT = 3;

	/**
	 * The number of structural features of the '<em>Aspect</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ASPECT_FEATURE_COUNT = 4;

	/**
	 * The number of operations of the '<em>Aspect</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ASPECT_OPERATION_COUNT = 0;

	/**
	 * The meta object id for the '{@link org.melanee.textdsl.models.definition.textdef.ColorEnumeration <em>Color Enumeration</em>}' enum.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.melanee.textdsl.models.definition.textdef.ColorEnumeration
	 * @see org.melanee.textdsl.models.definition.textdef.impl.TextdefPackageImpl#getColorEnumeration()
	 * @generated
	 */
	int COLOR_ENUMERATION = 14;

	/**
	 * The meta object id for the '{@link org.melanee.textdsl.models.definition.textdef.AspectKind <em>Aspect Kind</em>}' enum.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.melanee.textdsl.models.definition.textdef.AspectKind
	 * @see org.melanee.textdsl.models.definition.textdef.impl.TextdefPackageImpl#getAspectKind()
	 * @generated
	 */
	int ASPECT_KIND = 15;


	/**
	 * Returns the meta object for class '{@link org.melanee.textdsl.models.definition.textdef.TextualVisualizer <em>Textual Visualizer</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Textual Visualizer</em>'.
	 * @see org.melanee.textdsl.models.definition.textdef.TextualVisualizer
	 * @generated
	 */
	EClass getTextualVisualizer();

	/**
	 * Returns the meta object for the containment reference list '{@link org.melanee.textdsl.models.definition.textdef.TextualVisualizer#getContent <em>Content</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Content</em>'.
	 * @see org.melanee.textdsl.models.definition.textdef.TextualVisualizer#getContent()
	 * @see #getTextualVisualizer()
	 * @generated
	 */
	EReference getTextualVisualizer_Content();

	/**
	 * Returns the meta object for the reference '{@link org.melanee.textdsl.models.definition.textdef.TextualVisualizer#getRoot <em>Root</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the reference '<em>Root</em>'.
	 * @see org.melanee.textdsl.models.definition.textdef.TextualVisualizer#getRoot()
	 * @see #getTextualVisualizer()
	 * @generated
	 */
	EReference getTextualVisualizer_Root();

	/**
	 * Returns the meta object for the containment reference list '{@link org.melanee.textdsl.models.definition.textdef.TextualVisualizer#getAspect <em>Aspect</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Aspect</em>'.
	 * @see org.melanee.textdsl.models.definition.textdef.TextualVisualizer#getAspect()
	 * @see #getTextualVisualizer()
	 * @generated
	 */
	EReference getTextualVisualizer_Aspect();

	/**
	 * Returns the meta object for the '{@link org.melanee.textdsl.models.definition.textdef.TextualVisualizer#getContainingPLMElement() <em>Get Containing PLM Element</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>Get Containing PLM Element</em>' operation.
	 * @see org.melanee.textdsl.models.definition.textdef.TextualVisualizer#getContainingPLMElement()
	 * @generated
	 */
	EOperation getTextualVisualizer__GetContainingPLMElement();

	/**
	 * Returns the meta object for the '{@link org.melanee.textdsl.models.definition.textdef.TextualVisualizer#getContainingLMLVisualizer() <em>Get Containing LML Visualizer</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>Get Containing LML Visualizer</em>' operation.
	 * @see org.melanee.textdsl.models.definition.textdef.TextualVisualizer#getContainingLMLVisualizer()
	 * @generated
	 */
	EOperation getTextualVisualizer__GetContainingLMLVisualizer();

	/**
	 * Returns the meta object for the '{@link org.melanee.textdsl.models.definition.textdef.TextualVisualizer#format() <em>Format</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>Format</em>' operation.
	 * @see org.melanee.textdsl.models.definition.textdef.TextualVisualizer#format()
	 * @generated
	 */
	EOperation getTextualVisualizer__Format();

	/**
	 * Returns the meta object for class '{@link org.melanee.textdsl.models.definition.textdef.TextualVisualizationDescriptor <em>Textual Visualization Descriptor</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Textual Visualization Descriptor</em>'.
	 * @see org.melanee.textdsl.models.definition.textdef.TextualVisualizationDescriptor
	 * @generated
	 */
	EClass getTextualVisualizationDescriptor();

	/**
	 * Returns the meta object for the attribute '{@link org.melanee.textdsl.models.definition.textdef.TextualVisualizationDescriptor#getName <em>Name</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Name</em>'.
	 * @see org.melanee.textdsl.models.definition.textdef.TextualVisualizationDescriptor#getName()
	 * @see #getTextualVisualizationDescriptor()
	 * @generated
	 */
	EAttribute getTextualVisualizationDescriptor_Name();

	/**
	 * Returns the meta object for the attribute '{@link org.melanee.textdsl.models.definition.textdef.TextualVisualizationDescriptor#getCondition <em>Condition</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Condition</em>'.
	 * @see org.melanee.textdsl.models.definition.textdef.TextualVisualizationDescriptor#getCondition()
	 * @see #getTextualVisualizationDescriptor()
	 * @generated
	 */
	EAttribute getTextualVisualizationDescriptor_Condition();

	/**
	 * Returns the meta object for the reference '{@link org.melanee.textdsl.models.definition.textdef.TextualVisualizationDescriptor#getColor <em>Color</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the reference '<em>Color</em>'.
	 * @see org.melanee.textdsl.models.definition.textdef.TextualVisualizationDescriptor#getColor()
	 * @see #getTextualVisualizationDescriptor()
	 * @generated
	 */
	EReference getTextualVisualizationDescriptor_Color();

	/**
	 * Returns the meta object for the '{@link org.melanee.textdsl.models.definition.textdef.TextualVisualizationDescriptor#getContainingPLMElement() <em>Get Containing PLM Element</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>Get Containing PLM Element</em>' operation.
	 * @see org.melanee.textdsl.models.definition.textdef.TextualVisualizationDescriptor#getContainingPLMElement()
	 * @generated
	 */
	EOperation getTextualVisualizationDescriptor__GetContainingPLMElement();

	/**
	 * Returns the meta object for the '{@link org.melanee.textdsl.models.definition.textdef.TextualVisualizationDescriptor#getContainingTextualVisualizer() <em>Get Containing Textual Visualizer</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>Get Containing Textual Visualizer</em>' operation.
	 * @see org.melanee.textdsl.models.definition.textdef.TextualVisualizationDescriptor#getContainingTextualVisualizer()
	 * @generated
	 */
	EOperation getTextualVisualizationDescriptor__GetContainingTextualVisualizer();

	/**
	 * Returns the meta object for class '{@link org.melanee.textdsl.models.definition.textdef.Literal <em>Literal</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Literal</em>'.
	 * @see org.melanee.textdsl.models.definition.textdef.Literal
	 * @generated
	 */
	EClass getLiteral();

	/**
	 * Returns the meta object for the attribute '{@link org.melanee.textdsl.models.definition.textdef.Literal#getLower <em>Lower</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Lower</em>'.
	 * @see org.melanee.textdsl.models.definition.textdef.Literal#getLower()
	 * @see #getLiteral()
	 * @generated
	 */
	EAttribute getLiteral_Lower();

	/**
	 * Returns the meta object for the attribute '{@link org.melanee.textdsl.models.definition.textdef.Literal#getUpper <em>Upper</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Upper</em>'.
	 * @see org.melanee.textdsl.models.definition.textdef.Literal#getUpper()
	 * @see #getLiteral()
	 * @generated
	 */
	EAttribute getLiteral_Upper();

	/**
	 * Returns the meta object for the attribute '{@link org.melanee.textdsl.models.definition.textdef.Literal#getLiteral <em>Literal</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Literal</em>'.
	 * @see org.melanee.textdsl.models.definition.textdef.Literal#getLiteral()
	 * @see #getLiteral()
	 * @generated
	 */
	EAttribute getLiteral_Literal();

	/**
	 * Returns the meta object for class '{@link org.melanee.textdsl.models.definition.textdef.Value <em>Value</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Value</em>'.
	 * @see org.melanee.textdsl.models.definition.textdef.Value
	 * @generated
	 */
	EClass getValue();

	/**
	 * Returns the meta object for the '{@link org.melanee.textdsl.models.definition.textdef.Value#isAttribute() <em>Is Attribute</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>Is Attribute</em>' operation.
	 * @see org.melanee.textdsl.models.definition.textdef.Value#isAttribute()
	 * @generated
	 */
	EOperation getValue__IsAttribute();

	/**
	 * Returns the meta object for class '{@link org.melanee.textdsl.models.definition.textdef.ConnectionValue <em>Connection Value</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Connection Value</em>'.
	 * @see org.melanee.textdsl.models.definition.textdef.ConnectionValue
	 * @generated
	 */
	EClass getConnectionValue();

	/**
	 * Returns the meta object for the reference '{@link org.melanee.textdsl.models.definition.textdef.ConnectionValue#getConnectionEnd <em>Connection End</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the reference '<em>Connection End</em>'.
	 * @see org.melanee.textdsl.models.definition.textdef.ConnectionValue#getConnectionEnd()
	 * @see #getConnectionValue()
	 * @generated
	 */
	EReference getConnectionValue_ConnectionEnd();

	/**
	 * Returns the meta object for class '{@link org.melanee.textdsl.models.definition.textdef.ExpressionValue <em>Expression Value</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Expression Value</em>'.
	 * @see org.melanee.textdsl.models.definition.textdef.ExpressionValue
	 * @generated
	 */
	EClass getExpressionValue();

	/**
	 * Returns the meta object for the attribute '{@link org.melanee.textdsl.models.definition.textdef.ExpressionValue#getExpression <em>Expression</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Expression</em>'.
	 * @see org.melanee.textdsl.models.definition.textdef.ExpressionValue#getExpression()
	 * @see #getExpressionValue()
	 * @generated
	 */
	EAttribute getExpressionValue_Expression();

	/**
	 * Returns the meta object for class '{@link org.melanee.textdsl.models.definition.textdef.AttributeValue <em>Attribute Value</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Attribute Value</em>'.
	 * @see org.melanee.textdsl.models.definition.textdef.AttributeValue
	 * @generated
	 */
	EClass getAttributeValue();

	/**
	 * Returns the meta object for the reference '{@link org.melanee.textdsl.models.definition.textdef.AttributeValue#getAttribute <em>Attribute</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the reference '<em>Attribute</em>'.
	 * @see org.melanee.textdsl.models.definition.textdef.AttributeValue#getAttribute()
	 * @see #getAttributeValue()
	 * @generated
	 */
	EReference getAttributeValue_Attribute();

	/**
	 * Returns the meta object for class '{@link org.melanee.textdsl.models.definition.textdef.BooleanValue <em>Boolean Value</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Boolean Value</em>'.
	 * @see org.melanee.textdsl.models.definition.textdef.BooleanValue
	 * @generated
	 */
	EClass getBooleanValue();

	/**
	 * Returns the meta object for the attribute '{@link org.melanee.textdsl.models.definition.textdef.BooleanValue#getTrueLiteral <em>True Literal</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>True Literal</em>'.
	 * @see org.melanee.textdsl.models.definition.textdef.BooleanValue#getTrueLiteral()
	 * @see #getBooleanValue()
	 * @generated
	 */
	EAttribute getBooleanValue_TrueLiteral();

	/**
	 * Returns the meta object for the attribute '{@link org.melanee.textdsl.models.definition.textdef.BooleanValue#getFalseLiteral <em>False Literal</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>False Literal</em>'.
	 * @see org.melanee.textdsl.models.definition.textdef.BooleanValue#getFalseLiteral()
	 * @see #getBooleanValue()
	 * @generated
	 */
	EAttribute getBooleanValue_FalseLiteral();

	/**
	 * Returns the meta object for the attribute '{@link org.melanee.textdsl.models.definition.textdef.BooleanValue#isHideFalse <em>Hide False</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Hide False</em>'.
	 * @see org.melanee.textdsl.models.definition.textdef.BooleanValue#isHideFalse()
	 * @see #getBooleanValue()
	 * @generated
	 */
	EAttribute getBooleanValue_HideFalse();

	/**
	 * Returns the meta object for class '{@link org.melanee.textdsl.models.definition.textdef.EnumerationValue <em>Enumeration Value</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Enumeration Value</em>'.
	 * @see org.melanee.textdsl.models.definition.textdef.EnumerationValue
	 * @generated
	 */
	EClass getEnumerationValue();

	/**
	 * Returns the meta object for the containment reference list '{@link org.melanee.textdsl.models.definition.textdef.EnumerationValue#getMappings <em>Mappings</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Mappings</em>'.
	 * @see org.melanee.textdsl.models.definition.textdef.EnumerationValue#getMappings()
	 * @see #getEnumerationValue()
	 * @generated
	 */
	EReference getEnumerationValue_Mappings();

	/**
	 * Returns the meta object for class '{@link org.melanee.textdsl.models.definition.textdef.EnumerationLiteralMapping <em>Enumeration Literal Mapping</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Enumeration Literal Mapping</em>'.
	 * @see org.melanee.textdsl.models.definition.textdef.EnumerationLiteralMapping
	 * @generated
	 */
	EClass getEnumerationLiteralMapping();

	/**
	 * Returns the meta object for the attribute '{@link org.melanee.textdsl.models.definition.textdef.EnumerationLiteralMapping#getEnumerationLiteral <em>Enumeration Literal</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Enumeration Literal</em>'.
	 * @see org.melanee.textdsl.models.definition.textdef.EnumerationLiteralMapping#getEnumerationLiteral()
	 * @see #getEnumerationLiteralMapping()
	 * @generated
	 */
	EAttribute getEnumerationLiteralMapping_EnumerationLiteral();

	/**
	 * Returns the meta object for the attribute '{@link org.melanee.textdsl.models.definition.textdef.EnumerationLiteralMapping#getLiteral <em>Literal</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Literal</em>'.
	 * @see org.melanee.textdsl.models.definition.textdef.EnumerationLiteralMapping#getLiteral()
	 * @see #getEnumerationLiteralMapping()
	 * @generated
	 */
	EAttribute getEnumerationLiteralMapping_Literal();

	/**
	 * Returns the meta object for class '{@link org.melanee.textdsl.models.definition.textdef.AbstractColor <em>Abstract Color</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Abstract Color</em>'.
	 * @see org.melanee.textdsl.models.definition.textdef.AbstractColor
	 * @generated
	 */
	EClass getAbstractColor();

	/**
	 * Returns the meta object for class '{@link org.melanee.textdsl.models.definition.textdef.StandardColor <em>Standard Color</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Standard Color</em>'.
	 * @see org.melanee.textdsl.models.definition.textdef.StandardColor
	 * @generated
	 */
	EClass getStandardColor();

	/**
	 * Returns the meta object for the attribute '{@link org.melanee.textdsl.models.definition.textdef.StandardColor#getColor <em>Color</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Color</em>'.
	 * @see org.melanee.textdsl.models.definition.textdef.StandardColor#getColor()
	 * @see #getStandardColor()
	 * @generated
	 */
	EAttribute getStandardColor_Color();

	/**
	 * Returns the meta object for class '{@link org.melanee.textdsl.models.definition.textdef.RGBColor <em>RGB Color</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>RGB Color</em>'.
	 * @see org.melanee.textdsl.models.definition.textdef.RGBColor
	 * @generated
	 */
	EClass getRGBColor();

	/**
	 * Returns the meta object for the attribute '{@link org.melanee.textdsl.models.definition.textdef.RGBColor#getR <em>R</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>R</em>'.
	 * @see org.melanee.textdsl.models.definition.textdef.RGBColor#getR()
	 * @see #getRGBColor()
	 * @generated
	 */
	EAttribute getRGBColor_R();

	/**
	 * Returns the meta object for the attribute '{@link org.melanee.textdsl.models.definition.textdef.RGBColor#getG <em>G</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>G</em>'.
	 * @see org.melanee.textdsl.models.definition.textdef.RGBColor#getG()
	 * @see #getRGBColor()
	 * @generated
	 */
	EAttribute getRGBColor_G();

	/**
	 * Returns the meta object for the attribute '{@link org.melanee.textdsl.models.definition.textdef.RGBColor#getB <em>B</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>B</em>'.
	 * @see org.melanee.textdsl.models.definition.textdef.RGBColor#getB()
	 * @see #getRGBColor()
	 * @generated
	 */
	EAttribute getRGBColor_B();

	/**
	 * Returns the meta object for class '{@link org.melanee.textdsl.models.definition.textdef.Aspect <em>Aspect</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Aspect</em>'.
	 * @see org.melanee.textdsl.models.definition.textdef.Aspect
	 * @generated
	 */
	EClass getAspect();

	/**
	 * Returns the meta object for the attribute '{@link org.melanee.textdsl.models.definition.textdef.Aspect#getName <em>Name</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Name</em>'.
	 * @see org.melanee.textdsl.models.definition.textdef.Aspect#getName()
	 * @see #getAspect()
	 * @generated
	 */
	EAttribute getAspect_Name();

	/**
	 * Returns the meta object for the attribute '{@link org.melanee.textdsl.models.definition.textdef.Aspect#getCondition <em>Condition</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Condition</em>'.
	 * @see org.melanee.textdsl.models.definition.textdef.Aspect#getCondition()
	 * @see #getAspect()
	 * @generated
	 */
	EAttribute getAspect_Condition();

	/**
	 * Returns the meta object for the attribute '{@link org.melanee.textdsl.models.definition.textdef.Aspect#getKind <em>Kind</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Kind</em>'.
	 * @see org.melanee.textdsl.models.definition.textdef.Aspect#getKind()
	 * @see #getAspect()
	 * @generated
	 */
	EAttribute getAspect_Kind();

	/**
	 * Returns the meta object for the containment reference list '{@link org.melanee.textdsl.models.definition.textdef.Aspect#getContent <em>Content</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Content</em>'.
	 * @see org.melanee.textdsl.models.definition.textdef.Aspect#getContent()
	 * @see #getAspect()
	 * @generated
	 */
	EReference getAspect_Content();

	/**
	 * Returns the meta object for enum '{@link org.melanee.textdsl.models.definition.textdef.ColorEnumeration <em>Color Enumeration</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for enum '<em>Color Enumeration</em>'.
	 * @see org.melanee.textdsl.models.definition.textdef.ColorEnumeration
	 * @generated
	 */
	EEnum getColorEnumeration();

	/**
	 * Returns the meta object for enum '{@link org.melanee.textdsl.models.definition.textdef.AspectKind <em>Aspect Kind</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for enum '<em>Aspect Kind</em>'.
	 * @see org.melanee.textdsl.models.definition.textdef.AspectKind
	 * @generated
	 */
	EEnum getAspectKind();

	/**
	 * Returns the factory that creates the instances of the model.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the factory that creates the instances of the model.
	 * @generated
	 */
	TextdefFactory getTextdefFactory();

	/**
	 * <!-- begin-user-doc -->
	 * Defines literals for the meta objects that represent
	 * <ul>
	 *   <li>each class,</li>
	 *   <li>each feature of each class,</li>
	 *   <li>each operation of each class,</li>
	 *   <li>each enum,</li>
	 *   <li>and each data type</li>
	 * </ul>
	 * <!-- end-user-doc -->
	 * @generated
	 */
	interface Literals {
		/**
		 * The meta object literal for the '{@link org.melanee.textdsl.models.definition.textdef.impl.TextualVisualizerImpl <em>Textual Visualizer</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.melanee.textdsl.models.definition.textdef.impl.TextualVisualizerImpl
		 * @see org.melanee.textdsl.models.definition.textdef.impl.TextdefPackageImpl#getTextualVisualizer()
		 * @generated
		 */
		EClass TEXTUAL_VISUALIZER = eINSTANCE.getTextualVisualizer();

		/**
		 * The meta object literal for the '<em><b>Content</b></em>' containment reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference TEXTUAL_VISUALIZER__CONTENT = eINSTANCE.getTextualVisualizer_Content();

		/**
		 * The meta object literal for the '<em><b>Root</b></em>' reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference TEXTUAL_VISUALIZER__ROOT = eINSTANCE.getTextualVisualizer_Root();

		/**
		 * The meta object literal for the '<em><b>Aspect</b></em>' containment reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference TEXTUAL_VISUALIZER__ASPECT = eINSTANCE.getTextualVisualizer_Aspect();

		/**
		 * The meta object literal for the '<em><b>Get Containing PLM Element</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation TEXTUAL_VISUALIZER___GET_CONTAINING_PLM_ELEMENT = eINSTANCE.getTextualVisualizer__GetContainingPLMElement();

		/**
		 * The meta object literal for the '<em><b>Get Containing LML Visualizer</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation TEXTUAL_VISUALIZER___GET_CONTAINING_LML_VISUALIZER = eINSTANCE.getTextualVisualizer__GetContainingLMLVisualizer();

		/**
		 * The meta object literal for the '<em><b>Format</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation TEXTUAL_VISUALIZER___FORMAT = eINSTANCE.getTextualVisualizer__Format();

		/**
		 * The meta object literal for the '{@link org.melanee.textdsl.models.definition.textdef.impl.TextualVisualizationDescriptorImpl <em>Textual Visualization Descriptor</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.melanee.textdsl.models.definition.textdef.impl.TextualVisualizationDescriptorImpl
		 * @see org.melanee.textdsl.models.definition.textdef.impl.TextdefPackageImpl#getTextualVisualizationDescriptor()
		 * @generated
		 */
		EClass TEXTUAL_VISUALIZATION_DESCRIPTOR = eINSTANCE.getTextualVisualizationDescriptor();

		/**
		 * The meta object literal for the '<em><b>Name</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute TEXTUAL_VISUALIZATION_DESCRIPTOR__NAME = eINSTANCE.getTextualVisualizationDescriptor_Name();

		/**
		 * The meta object literal for the '<em><b>Condition</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute TEXTUAL_VISUALIZATION_DESCRIPTOR__CONDITION = eINSTANCE.getTextualVisualizationDescriptor_Condition();

		/**
		 * The meta object literal for the '<em><b>Color</b></em>' reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference TEXTUAL_VISUALIZATION_DESCRIPTOR__COLOR = eINSTANCE.getTextualVisualizationDescriptor_Color();

		/**
		 * The meta object literal for the '<em><b>Get Containing PLM Element</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation TEXTUAL_VISUALIZATION_DESCRIPTOR___GET_CONTAINING_PLM_ELEMENT = eINSTANCE.getTextualVisualizationDescriptor__GetContainingPLMElement();

		/**
		 * The meta object literal for the '<em><b>Get Containing Textual Visualizer</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation TEXTUAL_VISUALIZATION_DESCRIPTOR___GET_CONTAINING_TEXTUAL_VISUALIZER = eINSTANCE.getTextualVisualizationDescriptor__GetContainingTextualVisualizer();

		/**
		 * The meta object literal for the '{@link org.melanee.textdsl.models.definition.textdef.impl.LiteralImpl <em>Literal</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.melanee.textdsl.models.definition.textdef.impl.LiteralImpl
		 * @see org.melanee.textdsl.models.definition.textdef.impl.TextdefPackageImpl#getLiteral()
		 * @generated
		 */
		EClass LITERAL = eINSTANCE.getLiteral();

		/**
		 * The meta object literal for the '<em><b>Lower</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute LITERAL__LOWER = eINSTANCE.getLiteral_Lower();

		/**
		 * The meta object literal for the '<em><b>Upper</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute LITERAL__UPPER = eINSTANCE.getLiteral_Upper();

		/**
		 * The meta object literal for the '<em><b>Literal</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute LITERAL__LITERAL = eINSTANCE.getLiteral_Literal();

		/**
		 * The meta object literal for the '{@link org.melanee.textdsl.models.definition.textdef.impl.ValueImpl <em>Value</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.melanee.textdsl.models.definition.textdef.impl.ValueImpl
		 * @see org.melanee.textdsl.models.definition.textdef.impl.TextdefPackageImpl#getValue()
		 * @generated
		 */
		EClass VALUE = eINSTANCE.getValue();

		/**
		 * The meta object literal for the '<em><b>Is Attribute</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation VALUE___IS_ATTRIBUTE = eINSTANCE.getValue__IsAttribute();

		/**
		 * The meta object literal for the '{@link org.melanee.textdsl.models.definition.textdef.impl.ConnectionValueImpl <em>Connection Value</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.melanee.textdsl.models.definition.textdef.impl.ConnectionValueImpl
		 * @see org.melanee.textdsl.models.definition.textdef.impl.TextdefPackageImpl#getConnectionValue()
		 * @generated
		 */
		EClass CONNECTION_VALUE = eINSTANCE.getConnectionValue();

		/**
		 * The meta object literal for the '<em><b>Connection End</b></em>' reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference CONNECTION_VALUE__CONNECTION_END = eINSTANCE.getConnectionValue_ConnectionEnd();

		/**
		 * The meta object literal for the '{@link org.melanee.textdsl.models.definition.textdef.impl.ExpressionValueImpl <em>Expression Value</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.melanee.textdsl.models.definition.textdef.impl.ExpressionValueImpl
		 * @see org.melanee.textdsl.models.definition.textdef.impl.TextdefPackageImpl#getExpressionValue()
		 * @generated
		 */
		EClass EXPRESSION_VALUE = eINSTANCE.getExpressionValue();

		/**
		 * The meta object literal for the '<em><b>Expression</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute EXPRESSION_VALUE__EXPRESSION = eINSTANCE.getExpressionValue_Expression();

		/**
		 * The meta object literal for the '{@link org.melanee.textdsl.models.definition.textdef.impl.AttributeValueImpl <em>Attribute Value</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.melanee.textdsl.models.definition.textdef.impl.AttributeValueImpl
		 * @see org.melanee.textdsl.models.definition.textdef.impl.TextdefPackageImpl#getAttributeValue()
		 * @generated
		 */
		EClass ATTRIBUTE_VALUE = eINSTANCE.getAttributeValue();

		/**
		 * The meta object literal for the '<em><b>Attribute</b></em>' reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference ATTRIBUTE_VALUE__ATTRIBUTE = eINSTANCE.getAttributeValue_Attribute();

		/**
		 * The meta object literal for the '{@link org.melanee.textdsl.models.definition.textdef.impl.BooleanValueImpl <em>Boolean Value</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.melanee.textdsl.models.definition.textdef.impl.BooleanValueImpl
		 * @see org.melanee.textdsl.models.definition.textdef.impl.TextdefPackageImpl#getBooleanValue()
		 * @generated
		 */
		EClass BOOLEAN_VALUE = eINSTANCE.getBooleanValue();

		/**
		 * The meta object literal for the '<em><b>True Literal</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute BOOLEAN_VALUE__TRUE_LITERAL = eINSTANCE.getBooleanValue_TrueLiteral();

		/**
		 * The meta object literal for the '<em><b>False Literal</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute BOOLEAN_VALUE__FALSE_LITERAL = eINSTANCE.getBooleanValue_FalseLiteral();

		/**
		 * The meta object literal for the '<em><b>Hide False</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute BOOLEAN_VALUE__HIDE_FALSE = eINSTANCE.getBooleanValue_HideFalse();

		/**
		 * The meta object literal for the '{@link org.melanee.textdsl.models.definition.textdef.impl.EnumerationValueImpl <em>Enumeration Value</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.melanee.textdsl.models.definition.textdef.impl.EnumerationValueImpl
		 * @see org.melanee.textdsl.models.definition.textdef.impl.TextdefPackageImpl#getEnumerationValue()
		 * @generated
		 */
		EClass ENUMERATION_VALUE = eINSTANCE.getEnumerationValue();

		/**
		 * The meta object literal for the '<em><b>Mappings</b></em>' containment reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference ENUMERATION_VALUE__MAPPINGS = eINSTANCE.getEnumerationValue_Mappings();

		/**
		 * The meta object literal for the '{@link org.melanee.textdsl.models.definition.textdef.impl.EnumerationLiteralMappingImpl <em>Enumeration Literal Mapping</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.melanee.textdsl.models.definition.textdef.impl.EnumerationLiteralMappingImpl
		 * @see org.melanee.textdsl.models.definition.textdef.impl.TextdefPackageImpl#getEnumerationLiteralMapping()
		 * @generated
		 */
		EClass ENUMERATION_LITERAL_MAPPING = eINSTANCE.getEnumerationLiteralMapping();

		/**
		 * The meta object literal for the '<em><b>Enumeration Literal</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute ENUMERATION_LITERAL_MAPPING__ENUMERATION_LITERAL = eINSTANCE.getEnumerationLiteralMapping_EnumerationLiteral();

		/**
		 * The meta object literal for the '<em><b>Literal</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute ENUMERATION_LITERAL_MAPPING__LITERAL = eINSTANCE.getEnumerationLiteralMapping_Literal();

		/**
		 * The meta object literal for the '{@link org.melanee.textdsl.models.definition.textdef.impl.AbstractColorImpl <em>Abstract Color</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.melanee.textdsl.models.definition.textdef.impl.AbstractColorImpl
		 * @see org.melanee.textdsl.models.definition.textdef.impl.TextdefPackageImpl#getAbstractColor()
		 * @generated
		 */
		EClass ABSTRACT_COLOR = eINSTANCE.getAbstractColor();

		/**
		 * The meta object literal for the '{@link org.melanee.textdsl.models.definition.textdef.impl.StandardColorImpl <em>Standard Color</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.melanee.textdsl.models.definition.textdef.impl.StandardColorImpl
		 * @see org.melanee.textdsl.models.definition.textdef.impl.TextdefPackageImpl#getStandardColor()
		 * @generated
		 */
		EClass STANDARD_COLOR = eINSTANCE.getStandardColor();

		/**
		 * The meta object literal for the '<em><b>Color</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute STANDARD_COLOR__COLOR = eINSTANCE.getStandardColor_Color();

		/**
		 * The meta object literal for the '{@link org.melanee.textdsl.models.definition.textdef.impl.RGBColorImpl <em>RGB Color</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.melanee.textdsl.models.definition.textdef.impl.RGBColorImpl
		 * @see org.melanee.textdsl.models.definition.textdef.impl.TextdefPackageImpl#getRGBColor()
		 * @generated
		 */
		EClass RGB_COLOR = eINSTANCE.getRGBColor();

		/**
		 * The meta object literal for the '<em><b>R</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute RGB_COLOR__R = eINSTANCE.getRGBColor_R();

		/**
		 * The meta object literal for the '<em><b>G</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute RGB_COLOR__G = eINSTANCE.getRGBColor_G();

		/**
		 * The meta object literal for the '<em><b>B</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute RGB_COLOR__B = eINSTANCE.getRGBColor_B();

		/**
		 * The meta object literal for the '{@link org.melanee.textdsl.models.definition.textdef.impl.AspectImpl <em>Aspect</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.melanee.textdsl.models.definition.textdef.impl.AspectImpl
		 * @see org.melanee.textdsl.models.definition.textdef.impl.TextdefPackageImpl#getAspect()
		 * @generated
		 */
		EClass ASPECT = eINSTANCE.getAspect();

		/**
		 * The meta object literal for the '<em><b>Name</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute ASPECT__NAME = eINSTANCE.getAspect_Name();

		/**
		 * The meta object literal for the '<em><b>Condition</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute ASPECT__CONDITION = eINSTANCE.getAspect_Condition();

		/**
		 * The meta object literal for the '<em><b>Kind</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute ASPECT__KIND = eINSTANCE.getAspect_Kind();

		/**
		 * The meta object literal for the '<em><b>Content</b></em>' containment reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference ASPECT__CONTENT = eINSTANCE.getAspect_Content();

		/**
		 * The meta object literal for the '{@link org.melanee.textdsl.models.definition.textdef.ColorEnumeration <em>Color Enumeration</em>}' enum.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.melanee.textdsl.models.definition.textdef.ColorEnumeration
		 * @see org.melanee.textdsl.models.definition.textdef.impl.TextdefPackageImpl#getColorEnumeration()
		 * @generated
		 */
		EEnum COLOR_ENUMERATION = eINSTANCE.getColorEnumeration();

		/**
		 * The meta object literal for the '{@link org.melanee.textdsl.models.definition.textdef.AspectKind <em>Aspect Kind</em>}' enum.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.melanee.textdsl.models.definition.textdef.AspectKind
		 * @see org.melanee.textdsl.models.definition.textdef.impl.TextdefPackageImpl#getAspectKind()
		 * @generated
		 */
		EEnum ASPECT_KIND = eINSTANCE.getAspectKind();

	}

} //TextdefPackage
