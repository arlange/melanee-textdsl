package org.melanee.textdsl.modeleditor.contentassist.templates;

import org.eclipse.emf.ecore.EClass;
import org.melanee.core.models.plm.PLM.Clabject;
import org.melanee.textdsl.models.weaving.M2TWeaving.TextElement;
import org.melanee.textdsl.models.weaving.M2TWeaving.WeavingLink;

public class DSLLinguisticTemplate extends DSLClabjectBaseTemplate {

	private EClass typeEClass;

	public EClass getTypeEClass() {
		return typeEClass;
	}
	
	private Clabject containerClabject;

	public Clabject getContainerClabject() {
		return containerClabject;
	}
		
	private TextElement editedTextElement;

	public TextElement getEditedTextElement() {
		return editedTextElement;
	}

	private WeavingLink editedModelElementWeavingLink;

	public WeavingLink getEditedModelElementWeavingLink() {
		return editedModelElementWeavingLink;
	}
	
	public DSLLinguisticTemplate(EClass typeEClass, Clabject containerClabject, TextElement editedTextElement, WeavingLink editedModelElementWeavingLink) {
		this.typeEClass = typeEClass;
		this.containerClabject = containerClabject;
		this.editedModelElementWeavingLink = editedModelElementWeavingLink;
		this.editedTextElement = editedTextElement;
	}
	
	@Override
	public boolean equals(Object obj) {

		if (!(obj instanceof DSLLinguisticTemplate))
			return false;

		DSLLinguisticTemplate t2 = (DSLLinguisticTemplate) obj;

		// Type Clabject is ignored
		return t2.getTypeEClass() == typeEClass;
	}
}
