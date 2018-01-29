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

import org.eclipse.emf.ecore.EAttribute;
import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.EEnum;
import org.eclipse.emf.ecore.EOperation;
import org.eclipse.emf.ecore.EPackage;
import org.eclipse.emf.ecore.EReference;
import org.eclipse.emf.ecore.EValidator;

import org.eclipse.emf.ecore.impl.EPackageImpl;

import org.melanee.core.models.plm.PLM.PLMPackage;

import org.melanee.textdsl.models.definition.textdef.AbstractColor;
import org.melanee.textdsl.models.definition.textdef.Aspect;
import org.melanee.textdsl.models.definition.textdef.AspectKind;
import org.melanee.textdsl.models.definition.textdef.AttributeValue;
import org.melanee.textdsl.models.definition.textdef.BooleanValue;
import org.melanee.textdsl.models.definition.textdef.ColorEnumeration;
import org.melanee.textdsl.models.definition.textdef.ConnectionValue;
import org.melanee.textdsl.models.definition.textdef.EnumerationLiteralMapping;
import org.melanee.textdsl.models.definition.textdef.EnumerationValue;
import org.melanee.textdsl.models.definition.textdef.ExpressionValue;
import org.melanee.textdsl.models.definition.textdef.Literal;
import org.melanee.textdsl.models.definition.textdef.RGBColor;
import org.melanee.textdsl.models.definition.textdef.StandardColor;
import org.melanee.textdsl.models.definition.textdef.TextdefFactory;
import org.melanee.textdsl.models.definition.textdef.TextdefPackage;
import org.melanee.textdsl.models.definition.textdef.TextualVisualizationDescriptor;
import org.melanee.textdsl.models.definition.textdef.TextualVisualizer;
import org.melanee.textdsl.models.definition.textdef.Value;

import org.melanee.textdsl.models.definition.textdef.util.TextdefValidator;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model <b>Package</b>.
 * <!-- end-user-doc -->
 * @generated
 */
public class TextdefPackageImpl extends EPackageImpl implements TextdefPackage {
	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass textualVisualizerEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass textualVisualizationDescriptorEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass literalEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass valueEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass connectionValueEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass expressionValueEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass attributeValueEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass booleanValueEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass enumerationValueEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass enumerationLiteralMappingEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass abstractColorEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass standardColorEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass rgbColorEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass aspectEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EEnum colorEnumerationEEnum = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EEnum aspectKindEEnum = null;

	/**
	 * Creates an instance of the model <b>Package</b>, registered with
	 * {@link org.eclipse.emf.ecore.EPackage.Registry EPackage.Registry} by the package
	 * package URI value.
	 * <p>Note: the correct way to create the package is via the static
	 * factory method {@link #init init()}, which also performs
	 * initialization of the package, or returns the registered package,
	 * if one already exists.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.eclipse.emf.ecore.EPackage.Registry
	 * @see org.melanee.textdsl.models.definition.textdef.TextdefPackage#eNS_URI
	 * @see #init()
	 * @generated
	 */
	private TextdefPackageImpl() {
		super(eNS_URI, TextdefFactory.eINSTANCE);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private static boolean isInited = false;

	/**
	 * Creates, registers, and initializes the <b>Package</b> for this model, and for any others upon which it depends.
	 * 
	 * <p>This method is used to initialize {@link TextdefPackage#eINSTANCE} when that field is accessed.
	 * Clients should not invoke it directly. Instead, they should simply access that field to obtain the package.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #eNS_URI
	 * @see #createPackageContents()
	 * @see #initializePackageContents()
	 * @generated
	 */
	public static TextdefPackage init() {
		if (isInited) return (TextdefPackage)EPackage.Registry.INSTANCE.getEPackage(TextdefPackage.eNS_URI);

		// Obtain or create and register package
		TextdefPackageImpl theTextdefPackage = (TextdefPackageImpl)(EPackage.Registry.INSTANCE.get(eNS_URI) instanceof TextdefPackageImpl ? EPackage.Registry.INSTANCE.get(eNS_URI) : new TextdefPackageImpl());

		isInited = true;

		// Initialize simple dependencies
		PLMPackage.eINSTANCE.eClass();

		// Create package meta-data objects
		theTextdefPackage.createPackageContents();

		// Initialize created meta-data
		theTextdefPackage.initializePackageContents();

		// Register package validator
		EValidator.Registry.INSTANCE.put
			(theTextdefPackage, 
			 new EValidator.Descriptor() {
				 public EValidator getEValidator() {
					 return TextdefValidator.INSTANCE;
				 }
			 });

		// Mark meta-data to indicate it can't be changed
		theTextdefPackage.freeze();

  
		// Update the registry and return the package
		EPackage.Registry.INSTANCE.put(TextdefPackage.eNS_URI, theTextdefPackage);
		return theTextdefPackage;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getTextualVisualizer() {
		return textualVisualizerEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getTextualVisualizer_Content() {
		return (EReference)textualVisualizerEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getTextualVisualizer_Root() {
		return (EReference)textualVisualizerEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getTextualVisualizer_Aspect() {
		return (EReference)textualVisualizerEClass.getEStructuralFeatures().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EOperation getTextualVisualizer__GetContainingPLMElement() {
		return textualVisualizerEClass.getEOperations().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EOperation getTextualVisualizer__GetContainingLMLVisualizer() {
		return textualVisualizerEClass.getEOperations().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EOperation getTextualVisualizer__Format() {
		return textualVisualizerEClass.getEOperations().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getTextualVisualizationDescriptor() {
		return textualVisualizationDescriptorEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getTextualVisualizationDescriptor_Name() {
		return (EAttribute)textualVisualizationDescriptorEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getTextualVisualizationDescriptor_Condition() {
		return (EAttribute)textualVisualizationDescriptorEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getTextualVisualizationDescriptor_Color() {
		return (EReference)textualVisualizationDescriptorEClass.getEStructuralFeatures().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EOperation getTextualVisualizationDescriptor__GetContainingPLMElement() {
		return textualVisualizationDescriptorEClass.getEOperations().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EOperation getTextualVisualizationDescriptor__GetContainingTextualVisualizer() {
		return textualVisualizationDescriptorEClass.getEOperations().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getLiteral() {
		return literalEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getLiteral_Lower() {
		return (EAttribute)literalEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getLiteral_Upper() {
		return (EAttribute)literalEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getLiteral_Literal() {
		return (EAttribute)literalEClass.getEStructuralFeatures().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getValue() {
		return valueEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EOperation getValue__IsAttribute() {
		return valueEClass.getEOperations().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getConnectionValue() {
		return connectionValueEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getConnectionValue_ConnectionEnd() {
		return (EReference)connectionValueEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getExpressionValue() {
		return expressionValueEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getExpressionValue_Expression() {
		return (EAttribute)expressionValueEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getAttributeValue() {
		return attributeValueEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getAttributeValue_Attribute() {
		return (EReference)attributeValueEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getBooleanValue() {
		return booleanValueEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getBooleanValue_TrueLiteral() {
		return (EAttribute)booleanValueEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getBooleanValue_FalseLiteral() {
		return (EAttribute)booleanValueEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getBooleanValue_HideFalse() {
		return (EAttribute)booleanValueEClass.getEStructuralFeatures().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getEnumerationValue() {
		return enumerationValueEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getEnumerationValue_Mappings() {
		return (EReference)enumerationValueEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getEnumerationLiteralMapping() {
		return enumerationLiteralMappingEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getEnumerationLiteralMapping_EnumerationLiteral() {
		return (EAttribute)enumerationLiteralMappingEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getEnumerationLiteralMapping_Literal() {
		return (EAttribute)enumerationLiteralMappingEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getAbstractColor() {
		return abstractColorEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getStandardColor() {
		return standardColorEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getStandardColor_Color() {
		return (EAttribute)standardColorEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getRGBColor() {
		return rgbColorEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getRGBColor_R() {
		return (EAttribute)rgbColorEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getRGBColor_G() {
		return (EAttribute)rgbColorEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getRGBColor_B() {
		return (EAttribute)rgbColorEClass.getEStructuralFeatures().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getAspect() {
		return aspectEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getAspect_Name() {
		return (EAttribute)aspectEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getAspect_Condition() {
		return (EAttribute)aspectEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getAspect_Kind() {
		return (EAttribute)aspectEClass.getEStructuralFeatures().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getAspect_Content() {
		return (EReference)aspectEClass.getEStructuralFeatures().get(3);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EEnum getColorEnumeration() {
		return colorEnumerationEEnum;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EEnum getAspectKind() {
		return aspectKindEEnum;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public TextdefFactory getTextdefFactory() {
		return (TextdefFactory)getEFactoryInstance();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private boolean isCreated = false;

	/**
	 * Creates the meta-model objects for the package.  This method is
	 * guarded to have no affect on any invocation but its first.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void createPackageContents() {
		if (isCreated) return;
		isCreated = true;

		// Create classes and their features
		textualVisualizerEClass = createEClass(TEXTUAL_VISUALIZER);
		createEReference(textualVisualizerEClass, TEXTUAL_VISUALIZER__CONTENT);
		createEReference(textualVisualizerEClass, TEXTUAL_VISUALIZER__ROOT);
		createEReference(textualVisualizerEClass, TEXTUAL_VISUALIZER__ASPECT);
		createEOperation(textualVisualizerEClass, TEXTUAL_VISUALIZER___GET_CONTAINING_PLM_ELEMENT);
		createEOperation(textualVisualizerEClass, TEXTUAL_VISUALIZER___GET_CONTAINING_LML_VISUALIZER);
		createEOperation(textualVisualizerEClass, TEXTUAL_VISUALIZER___FORMAT);

		textualVisualizationDescriptorEClass = createEClass(TEXTUAL_VISUALIZATION_DESCRIPTOR);
		createEAttribute(textualVisualizationDescriptorEClass, TEXTUAL_VISUALIZATION_DESCRIPTOR__NAME);
		createEAttribute(textualVisualizationDescriptorEClass, TEXTUAL_VISUALIZATION_DESCRIPTOR__CONDITION);
		createEReference(textualVisualizationDescriptorEClass, TEXTUAL_VISUALIZATION_DESCRIPTOR__COLOR);
		createEOperation(textualVisualizationDescriptorEClass, TEXTUAL_VISUALIZATION_DESCRIPTOR___GET_CONTAINING_PLM_ELEMENT);
		createEOperation(textualVisualizationDescriptorEClass, TEXTUAL_VISUALIZATION_DESCRIPTOR___GET_CONTAINING_TEXTUAL_VISUALIZER);

		literalEClass = createEClass(LITERAL);
		createEAttribute(literalEClass, LITERAL__LOWER);
		createEAttribute(literalEClass, LITERAL__UPPER);
		createEAttribute(literalEClass, LITERAL__LITERAL);

		valueEClass = createEClass(VALUE);
		createEOperation(valueEClass, VALUE___IS_ATTRIBUTE);

		connectionValueEClass = createEClass(CONNECTION_VALUE);
		createEReference(connectionValueEClass, CONNECTION_VALUE__CONNECTION_END);

		expressionValueEClass = createEClass(EXPRESSION_VALUE);
		createEAttribute(expressionValueEClass, EXPRESSION_VALUE__EXPRESSION);

		attributeValueEClass = createEClass(ATTRIBUTE_VALUE);
		createEReference(attributeValueEClass, ATTRIBUTE_VALUE__ATTRIBUTE);

		booleanValueEClass = createEClass(BOOLEAN_VALUE);
		createEAttribute(booleanValueEClass, BOOLEAN_VALUE__TRUE_LITERAL);
		createEAttribute(booleanValueEClass, BOOLEAN_VALUE__FALSE_LITERAL);
		createEAttribute(booleanValueEClass, BOOLEAN_VALUE__HIDE_FALSE);

		enumerationValueEClass = createEClass(ENUMERATION_VALUE);
		createEReference(enumerationValueEClass, ENUMERATION_VALUE__MAPPINGS);

		enumerationLiteralMappingEClass = createEClass(ENUMERATION_LITERAL_MAPPING);
		createEAttribute(enumerationLiteralMappingEClass, ENUMERATION_LITERAL_MAPPING__ENUMERATION_LITERAL);
		createEAttribute(enumerationLiteralMappingEClass, ENUMERATION_LITERAL_MAPPING__LITERAL);

		abstractColorEClass = createEClass(ABSTRACT_COLOR);

		standardColorEClass = createEClass(STANDARD_COLOR);
		createEAttribute(standardColorEClass, STANDARD_COLOR__COLOR);

		rgbColorEClass = createEClass(RGB_COLOR);
		createEAttribute(rgbColorEClass, RGB_COLOR__R);
		createEAttribute(rgbColorEClass, RGB_COLOR__G);
		createEAttribute(rgbColorEClass, RGB_COLOR__B);

		aspectEClass = createEClass(ASPECT);
		createEAttribute(aspectEClass, ASPECT__NAME);
		createEAttribute(aspectEClass, ASPECT__CONDITION);
		createEAttribute(aspectEClass, ASPECT__KIND);
		createEReference(aspectEClass, ASPECT__CONTENT);

		// Create enums
		colorEnumerationEEnum = createEEnum(COLOR_ENUMERATION);
		aspectKindEEnum = createEEnum(ASPECT_KIND);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private boolean isInitialized = false;

	/**
	 * Complete the initialization of the package and its meta-model.  This
	 * method is guarded to have no affect on any invocation but its first.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void initializePackageContents() {
		if (isInitialized) return;
		isInitialized = true;

		// Initialize package
		setName(eNAME);
		setNsPrefix(eNS_PREFIX);
		setNsURI(eNS_URI);

		// Obtain other dependent packages
		PLMPackage thePLMPackage = (PLMPackage)EPackage.Registry.INSTANCE.getEPackage(PLMPackage.eNS_URI);

		// Create type parameters

		// Set bounds for type parameters

		// Add supertypes to classes
		textualVisualizerEClass.getESuperTypes().add(thePLMPackage.getAbstractDSLVisualizer());
		literalEClass.getESuperTypes().add(this.getTextualVisualizationDescriptor());
		valueEClass.getESuperTypes().add(this.getTextualVisualizationDescriptor());
		connectionValueEClass.getESuperTypes().add(this.getValue());
		expressionValueEClass.getESuperTypes().add(this.getValue());
		attributeValueEClass.getESuperTypes().add(this.getValue());
		booleanValueEClass.getESuperTypes().add(this.getAttributeValue());
		enumerationValueEClass.getESuperTypes().add(this.getAttributeValue());
		standardColorEClass.getESuperTypes().add(this.getAbstractColor());
		rgbColorEClass.getESuperTypes().add(this.getAbstractColor());

		// Initialize classes, features, and operations; add parameters
		initEClass(textualVisualizerEClass, TextualVisualizer.class, "TextualVisualizer", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEReference(getTextualVisualizer_Content(), this.getTextualVisualizationDescriptor(), null, "content", null, 0, -1, TextualVisualizer.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, !IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getTextualVisualizer_Root(), thePLMPackage.getClabject(), null, "root", null, 0, 1, TextualVisualizer.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_COMPOSITE, IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getTextualVisualizer_Aspect(), this.getAspect(), null, "aspect", null, 0, -1, TextualVisualizer.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, !IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEOperation(getTextualVisualizer__GetContainingPLMElement(), thePLMPackage.getElement(), "getContainingPLMElement", 1, 1, IS_UNIQUE, IS_ORDERED);

		initEOperation(getTextualVisualizer__GetContainingLMLVisualizer(), thePLMPackage.getLMLVisualizer(), "getContainingLMLVisualizer", 1, 1, IS_UNIQUE, IS_ORDERED);

		initEOperation(getTextualVisualizer__Format(), ecorePackage.getEString(), "format", 1, 1, IS_UNIQUE, IS_ORDERED);

		initEClass(textualVisualizationDescriptorEClass, TextualVisualizationDescriptor.class, "TextualVisualizationDescriptor", IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getTextualVisualizationDescriptor_Name(), ecorePackage.getEString(), "name", null, 0, 1, TextualVisualizationDescriptor.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getTextualVisualizationDescriptor_Condition(), ecorePackage.getEString(), "condition", null, 0, 1, TextualVisualizationDescriptor.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getTextualVisualizationDescriptor_Color(), this.getAbstractColor(), null, "color", null, 0, 1, TextualVisualizationDescriptor.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_COMPOSITE, IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEOperation(getTextualVisualizationDescriptor__GetContainingPLMElement(), thePLMPackage.getElement(), "getContainingPLMElement", 1, 1, IS_UNIQUE, IS_ORDERED);

		initEOperation(getTextualVisualizationDescriptor__GetContainingTextualVisualizer(), this.getTextualVisualizer(), "getContainingTextualVisualizer", 1, 1, IS_UNIQUE, IS_ORDERED);

		initEClass(literalEClass, Literal.class, "Literal", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getLiteral_Lower(), ecorePackage.getEInt(), "lower", "0", 0, 1, Literal.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getLiteral_Upper(), ecorePackage.getEInt(), "upper", "1", 0, 1, Literal.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getLiteral_Literal(), ecorePackage.getEString(), "literal", null, 0, 1, Literal.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(valueEClass, Value.class, "Value", IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);

		initEOperation(getValue__IsAttribute(), ecorePackage.getEBoolean(), "isAttribute", 1, 1, IS_UNIQUE, IS_ORDERED);

		initEClass(connectionValueEClass, ConnectionValue.class, "ConnectionValue", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEReference(getConnectionValue_ConnectionEnd(), thePLMPackage.getConnectionEnd(), null, "connectionEnd", null, 0, 1, ConnectionValue.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_COMPOSITE, IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		getConnectionValue_ConnectionEnd().getEKeys().add(thePLMPackage.getConnectionEnd_Kind());

		initEClass(expressionValueEClass, ExpressionValue.class, "ExpressionValue", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getExpressionValue_Expression(), ecorePackage.getEString(), "expression", null, 0, 1, ExpressionValue.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(attributeValueEClass, AttributeValue.class, "AttributeValue", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEReference(getAttributeValue_Attribute(), thePLMPackage.getAttribute(), null, "attribute", null, 0, 1, AttributeValue.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_COMPOSITE, IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(booleanValueEClass, BooleanValue.class, "BooleanValue", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getBooleanValue_TrueLiteral(), ecorePackage.getEString(), "trueLiteral", null, 0, 1, BooleanValue.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getBooleanValue_FalseLiteral(), ecorePackage.getEString(), "falseLiteral", null, 0, 1, BooleanValue.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getBooleanValue_HideFalse(), ecorePackage.getEBoolean(), "hideFalse", null, 0, 1, BooleanValue.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(enumerationValueEClass, EnumerationValue.class, "EnumerationValue", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEReference(getEnumerationValue_Mappings(), this.getEnumerationLiteralMapping(), null, "mappings", null, 0, -1, EnumerationValue.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, !IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(enumerationLiteralMappingEClass, EnumerationLiteralMapping.class, "EnumerationLiteralMapping", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getEnumerationLiteralMapping_EnumerationLiteral(), ecorePackage.getEString(), "enumerationLiteral", null, 0, 1, EnumerationLiteralMapping.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getEnumerationLiteralMapping_Literal(), ecorePackage.getEString(), "literal", null, 0, 1, EnumerationLiteralMapping.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(abstractColorEClass, AbstractColor.class, "AbstractColor", IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);

		initEClass(standardColorEClass, StandardColor.class, "StandardColor", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getStandardColor_Color(), this.getColorEnumeration(), "color", null, 0, 1, StandardColor.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(rgbColorEClass, RGBColor.class, "RGBColor", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getRGBColor_R(), ecorePackage.getEInt(), "R", null, 0, 1, RGBColor.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getRGBColor_G(), ecorePackage.getEInt(), "G", null, 0, 1, RGBColor.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getRGBColor_B(), ecorePackage.getEInt(), "B", null, 0, 1, RGBColor.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(aspectEClass, Aspect.class, "Aspect", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getAspect_Name(), ecorePackage.getEString(), "name", null, 0, 1, Aspect.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getAspect_Condition(), ecorePackage.getEString(), "condition", "true", 0, 1, Aspect.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getAspect_Kind(), this.getAspectKind(), "kind", null, 0, 1, Aspect.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getAspect_Content(), this.getTextualVisualizationDescriptor(), null, "content", null, 0, -1, Aspect.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, !IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		// Initialize enums and add enum literals
		initEEnum(colorEnumerationEEnum, ColorEnumeration.class, "ColorEnumeration");
		addEEnumLiteral(colorEnumerationEEnum, ColorEnumeration.BLACK);
		addEEnumLiteral(colorEnumerationEEnum, ColorEnumeration.RED);
		addEEnumLiteral(colorEnumerationEEnum, ColorEnumeration.BLUE);
		addEEnumLiteral(colorEnumerationEEnum, ColorEnumeration.GREEN);

		initEEnum(aspectKindEEnum, AspectKind.class, "AspectKind");
		addEEnumLiteral(aspectKindEEnum, AspectKind.BEFORE);
		addEEnumLiteral(aspectKindEEnum, AspectKind.AFTER);
		addEEnumLiteral(aspectKindEEnum, AspectKind.AROUND);

		// Create resource
		createResource(eNS_URI);

		// Create annotations
		// http://www.eclipse.org/emf/2002/Ecore
		createEcoreAnnotations();
		// http://www.eclipse.org/emf/2002/Ecore/OCL
		createOCLAnnotations();
	}

	/**
	 * Initializes the annotations for <b>http://www.eclipse.org/emf/2002/Ecore</b>.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected void createEcoreAnnotations() {
		String source = "http://www.eclipse.org/emf/2002/Ecore";	
		addAnnotation
		  (this, 
		   source, 
		   new String[] {
			 "invocationDelegates", "http://www.eclipse.org/emf/2002/Ecore/OCL",
			 "settingDelegates", "http://www.eclipse.org/emf/2002/Ecore/OCL",
			 "validationDelegates", "http://www.eclipse.org/emf/2002/Ecore/OCL"
		   });	
		addAnnotation
		  (rgbColorEClass, 
		   source, 
		   new String[] {
			 "constraints", "vaildR vaildG vaildB"
		   });
	}

	/**
	 * Initializes the annotations for <b>http://www.eclipse.org/emf/2002/Ecore/OCL</b>.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected void createOCLAnnotations() {
		String source = "http://www.eclipse.org/emf/2002/Ecore/OCL";	
		addAnnotation
		  (getTextualVisualizer__GetContainingPLMElement(), 
		   source, 
		   new String[] {
			 "body", "self.getContainingLMLVisualizer().getContainingElement()"
		   });	
		addAnnotation
		  (getTextualVisualizer__GetContainingLMLVisualizer(), 
		   source, 
		   new String[] {
			 "body", "self.oclAsType(ecore::EObject).eContainer().oclAsType(PLM::LMLVisualizer)"
		   });	
		addAnnotation
		  (getTextualVisualizer__Format(), 
		   source, 
		   new String[] {
			 "body", "\'text\'"
		   });	
		addAnnotation
		  (getTextualVisualizationDescriptor__GetContainingPLMElement(), 
		   source, 
		   new String[] {
			 "body", "self.getContainingTextualVisualizer().getContainingPLMElement().oclAsType(PLM::Element)"
		   });	
		addAnnotation
		  (getTextualVisualizationDescriptor__GetContainingTextualVisualizer(), 
		   source, 
		   new String[] {
			 "body", "let container:OclAny = self.oclAsType(ecore::EObject).eContainer()\r\nin\r\nif (container.oclIsTypeOf(TextualVisualizer)) then\r\n\tcontainer.oclAsType(TextualVisualizer)\r\n-- This is the case if a descriptor is stored in a choice\r\nelse\r\n\tif(container.oclIsTypeOf(Aspect)) then\r\n\t\tcontainer.oclAsType(ecore::EObject).eContainer().oclAsType(TextualVisualizer)\r\n\telse\r\n\t\tcontainer.oclAsType(TextualVisualizationDescriptor).getContainingTextualVisualizer()\r\n\tendif\r\nendif"
		   });	
		addAnnotation
		  (getValue__IsAttribute(), 
		   source, 
		   new String[] {
			 "body", "self.getContainingTextualVisualizer().getContainingPLMElement().oclAsType(PLM::Clabject).getAttributeByName(self.expression)->size() > 0"
		   });	
		addAnnotation
		  (rgbColorEClass, 
		   source, 
		   new String[] {
			 "vaildR", "self.R <= 255 and self.R >= 0",
			 "vaildR$message", "\'R must be between 0 and 255\'",
			 "vaildG", "self.G <= 255 and self.G >= 0",
			 "vaildG$message", "\'G must be between 0 and 255\'",
			 "vaildB", "self.B <= 255 and self.B >= 0",
			 "vaildB$message", "\'B must be between 0 and 255\'"
		   });
	}

} //TextdefPackageImpl
