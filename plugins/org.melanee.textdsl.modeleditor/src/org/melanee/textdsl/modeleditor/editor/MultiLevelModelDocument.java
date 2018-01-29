/*******************************************************************************
 * Copyright (c) 2016 University of Mannheim: Chair for Software Engineering
 * All rights reserved. This program and the accompanying materials
 * are made available under the terms of the Eclipse Public License v1.0
 * which accompanies this distribution, and is available at
 * http://www.eclipse.org/legal/epl-v10.html
 *
 * Contributors:
 *    Ralph Gerbig - initial API and implementation and initial documentation
 *******************************************************************************/
package org.melanee.textdsl.modeleditor.editor;

import org.eclipse.jface.text.Document;
import org.eclipse.jface.text.DocumentEvent;
import org.eclipse.jface.text.IDocumentListener;
import org.eclipse.ui.internal.texteditor.quickdiff.DocumentLineDiffer;

/**
 * When changing text in the document while type the line differ crashes.
 * This version of Document can switch of the line differ.
 *
 */
public class MultiLevelModelDocument extends Document {
	
	private DocumentLineDiffer lineDiffer;
	
	private boolean noLineDiffer = false;
	
	public void setNoLineDiffer(boolean value){
		noLineDiffer = value;
	}
	
	@Override
	public void addDocumentListener(IDocumentListener listener) {
		if(lineDiffer == null &&
				listener instanceof DocumentLineDiffer)
			lineDiffer = (DocumentLineDiffer)listener;
		super.addDocumentListener(listener);
	}
	
	@Override
	protected void fireDocumentAboutToBeChanged(DocumentEvent event) {
		if (noLineDiffer &&
				lineDiffer != null)
			removeDocumentListener(lineDiffer);
		super.fireDocumentAboutToBeChanged(event);
		if(noLineDiffer &&
				lineDiffer != null)
			addDocumentListener(lineDiffer);
		
		noLineDiffer = false;
	}
}
