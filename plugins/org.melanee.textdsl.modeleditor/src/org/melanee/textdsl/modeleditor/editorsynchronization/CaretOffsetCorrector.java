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
package org.melanee.textdsl.modeleditor.editorsynchronization;

import org.eclipse.swt.custom.StyledText;
import org.eclipse.swt.widgets.Event;
import org.eclipse.swt.widgets.Listener;
import org.melanee.textdsl.modeleditor.editor.MultiLevelModelTextEditor;

/**
 * This class is responsible for correcting the offset if calculated
 * values are changed in the text after a user changed text in
 * the text editor.
 */
public class CaretOffsetCorrector implements Listener {

	private final MultiLevelModelTextEditor textEditor;
	private final StyledText widget;
	
	public  CaretOffsetCorrector(MultiLevelModelTextEditor textEditor, StyledText widget) {
		this.textEditor = textEditor;
		this.widget = widget;
	}
	
	@Override
	public void handleEvent(Event event) {
		if(textEditor.getCaretOffsetDelta() == 0)
			return;
		
		widget.setCaretOffset(widget.getCaretOffset() + textEditor.getCaretOffsetDelta());
		textEditor.setCaretOffsetDelta(0);
	}

}
