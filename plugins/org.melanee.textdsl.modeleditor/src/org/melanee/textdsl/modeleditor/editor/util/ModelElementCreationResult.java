package org.melanee.textdsl.modeleditor.editor.util;

import org.melanee.textdsl.models.weaving.M2TWeaving.WeavingLink;

public class ModelElementCreationResult {

	private String text;

	public String getText() {
		return text;
	}
	
	private WeavingLink weavingLink;
	
	public WeavingLink getWeavingLink() {
		return weavingLink;
	}
	
	public ModelElementCreationResult(String text, WeavingLink weavingLink){
		this.text = text;
		this.weavingLink = weavingLink;
	}
}
