/*******************************************************************************
 * Copyright (c) 2015 University of Mannheim: Chair for Software Engineering
 * All rights reserved. This program and the accompanying materials
 * are made available under the terms of the Eclipse Public License v1.0
 * which accompanies this distribution, and is available at
 * http://www.eclipse.org/legal/epl-v10.html
 *
 * Contributors:
 *    Arne Lange - initial API and implementation and initial documentation
 *******************************************************************************/
package org.melanee.textdsl.modeleditor.contentassist.proposals;

import org.eclipse.emf.common.command.Command;
import org.eclipse.emf.edit.command.SetCommand;
import org.eclipse.emf.transaction.TransactionalEditingDomain;
import org.eclipse.emf.transaction.util.TransactionUtil;
import org.eclipse.jface.text.IDocument;
import org.eclipse.jface.text.IRegion;
import org.eclipse.jface.text.ITextViewer;
import org.eclipse.jface.text.templates.Template;
import org.eclipse.jface.text.templates.TemplateContext;
import org.eclipse.jface.text.templates.TemplateProposal;
import org.eclipse.swt.graphics.Image;
import org.eclipse.swt.graphics.Point;
import org.melanee.core.models.plm.PLM.Attribute;
import org.melanee.core.models.plm.PLM.Clabject;
import org.melanee.core.models.plm.PLM.Element;
import org.melanee.core.models.plm.PLM.PLMPackage;
import org.melanee.textdsl.modeleditor.editor.MultiLevelModelTextEditor;
import org.melanee.textdsl.models.weaving.M2TWeaving.WeavingLink;

public class EnumTemplateProposal extends TemplateProposal {

	final private WeavingLink weavingLink;
	final private Clabject clab;
	final private MultiLevelModelTextEditor textEditor;
	final private int offset;
	private int lenght;

	public EnumTemplateProposal(Template template, TemplateContext context,
			IRegion region, Image image, WeavingLink weavingLink,
			Clabject clab, MultiLevelModelTextEditor textEditor) {
		super(template, context, region, image);
		// TODO Auto-generated constructor stub
		this.weavingLink = weavingLink;
		this.clab = clab;
		this.textEditor = textEditor;
		this.offset = region.getOffset();
	}

	/**
	 * this method overrides the apply method from the TemplateProposal class it
	 * is noteworthy that the invocation of the super implementation mustn't be
	 * called, because the super implementation is trying to write in the
	 * texteditor when the editor is in the read-only state.
	 */
	@Override
	public void apply(ITextViewer viewer, char trigger, int stateMask,
			int offset) {
		TransactionalEditingDomain domain = TransactionUtil.getEditingDomain(clab);
		Attribute attr = clab.getAttributeByName(((Element)weavingLink.getModelElement()).getName());
		Command replaceEnum = SetCommand.create(domain, attr, PLMPackage.eINSTANCE.getAttribute_Value(), this.getTemplate().getContextTypeId());
		textEditor.setProcessTextChanged(false);
		domain.getCommandStack().execute(replaceEnum);
		textEditor.setProcessTextChanged(true);
		lenght = attr.getValue().length();
	}

	/**
	 * the getSelection method has to return the new point of the replaced
	 * attribute. If this method isn't overwritten the application throws
	 * exceptions!
	 */
	@Override
	public Point getSelection(IDocument document) {
		return new Point(this.offset, this.lenght);
	}
}
