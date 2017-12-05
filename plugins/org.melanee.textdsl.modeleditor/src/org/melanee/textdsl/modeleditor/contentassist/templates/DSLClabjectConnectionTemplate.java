package org.melanee.textdsl.modeleditor.contentassist.templates;

import org.melanee.core.models.plm.PLM.Clabject;
import org.melanee.core.models.plm.PLM.Connection;
import org.melanee.textdsl.models.weaving.M2TWeaving.TextElement;
import org.melanee.textdsl.models.weaving.M2TWeaving.WeavingLink;

/**
 * template for connecting clabjects
 */
public class DSLClabjectConnectionTemplate extends DSLClabjectBaseTemplate {
	private Clabject targetClabject;

	public Clabject getTargetClabject() {
		return targetClabject;
	}

	private Clabject containerClabject;

	public Clabject getContainerClabject() {
		return containerClabject;
	}

	private Connection typeConnection;

	public Connection getTypeConnection() {
		return typeConnection;
	}
	
	private String typeConnectionEnd;

	public String getTypeConnectionEnd() {
		return typeConnectionEnd;
	}

	public DSLClabjectConnectionTemplate(Clabject targetClabject, Connection typeConnection, String typeConnectionEnd,
			Clabject containerClabject, TextElement editedTextElement, WeavingLink editedModelElementWeavingLink) {
		this.targetClabject = targetClabject;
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

		if (!(obj instanceof DSLClabjectConnectionTemplate))
			return false;

		DSLClabjectConnectionTemplate t2 = (DSLClabjectConnectionTemplate) obj;

		// Type Clabject is ignored
		return t2.getTargetClabject() == targetClabject && t2.getTypeConnection() == typeConnection;
	}
}