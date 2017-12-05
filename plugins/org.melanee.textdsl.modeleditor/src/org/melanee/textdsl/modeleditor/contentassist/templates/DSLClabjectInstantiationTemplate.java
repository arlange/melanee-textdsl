package org.melanee.textdsl.modeleditor.contentassist.templates;

import org.melanee.core.models.plm.PLM.Clabject;
import org.melanee.core.models.plm.PLM.Connection;
import org.melanee.textdsl.models.weaving.M2TWeaving.TextElement;
import org.melanee.textdsl.models.weaving.M2TWeaving.WeavingLink;

/**
 * template for instantiating clabjects in a container
 */
public class DSLClabjectInstantiationTemplate extends DSLClabjectBaseTemplate {
	private Clabject typeClabject;

	public Clabject getTypeClabject() {
		return typeClabject;
	}

	private Clabject containerClabject;

	public Clabject getContainerClabject() {
		return containerClabject;
	}

	private Connection typeConnection;

	private String typeConnectionEnd;

	public String getTypeConnectionEnd() {
		return typeConnectionEnd;
	}

	public Connection getTypeConnection() {
		return typeConnection;
	}

	public DSLClabjectInstantiationTemplate(Clabject typeClabject, Connection typeConnection, String typeConnectionEnd,
			Clabject containerClabject, TextElement editedTextElement, WeavingLink editedModelElementWeavingLink) {
		this.typeClabject = typeClabject;
		this.containerClabject = containerClabject;
		this.typeConnection = typeConnection;
		this.editedModelElementWeavingLink = editedModelElementWeavingLink;
		this.editedTextElement = editedTextElement;
		this.typeConnectionEnd = typeConnectionEnd;
	}

	private TextElement editedTextElement;

	public TextElement getEditedTextElement() {
		return editedTextElement;
	}

	private WeavingLink editedModelElementWeavingLink;

	public WeavingLink getEditedModelElementWeavingLink() {
		return editedModelElementWeavingLink;
	}

	@Override
	public boolean equals(Object obj) {

		if (!(obj instanceof DSLClabjectInstantiationTemplate))
			return false;

		DSLClabjectInstantiationTemplate t2 = (DSLClabjectInstantiationTemplate) obj;

		// Type Clabject is ignored
		return t2.getTypeClabject() == typeClabject && t2.getTypeConnection() == typeConnection;
	}
}