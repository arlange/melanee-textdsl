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
package org.melanee.textdsl.modeleditor.contentassist.processors;

import java.util.List;

import org.eclipse.jface.text.IDocument;
import org.eclipse.jface.text.ITextViewer;
import org.eclipse.jface.text.contentassist.ICompletionProposal;
import org.eclipse.jface.text.contentassist.IContentAssistProcessor;
import org.eclipse.jface.text.contentassist.IContextInformation;
import org.eclipse.jface.text.contentassist.IContextInformationValidator;
import org.eclipse.jface.text.templates.DocumentTemplateContext;
import org.eclipse.jface.text.templates.Template;
import org.eclipse.jface.text.templates.TemplateProposal;
import org.melanee.core.models.plm.PLM.Clabject;
import org.melanee.textdsl.modeleditor.contentassist.MultiLevelTemplateContextType;
import org.melanee.textdsl.modeleditor.contentassist.proposals.EnumTemplateProposal;
import org.melanee.textdsl.modeleditor.editor.MultiLevelModelTextEditor;
import org.melanee.textdsl.models.weaving.M2TWeaving.WeavingLink;

public class EnumContentAssistProcessor implements IContentAssistProcessor {
	private List<String> enumerationList;

	final private WeavingLink weavingLink;
	final private Clabject clab;
	final private MultiLevelModelTextEditor textEditor;

	public EnumContentAssistProcessor(List<String> enumerationList,
			WeavingLink weavingLink, Clabject clab,
			MultiLevelModelTextEditor textEditor) {
		this.enumerationList = enumerationList;
		this.weavingLink = weavingLink;
		this.clab = clab;
		this.textEditor = textEditor;
	}

	@Override
	public ICompletionProposal[] computeCompletionProposals(ITextViewer viewer,
			int offset) {
		ICompletionProposal[] proposals = new ICompletionProposal[enumerationList
				.size()];
		int i = 0;
		for (String enumeration : enumerationList) {
			Template t = new Template(enumeration,
					IDocument.DEFAULT_CONTENT_TYPE, enumeration, enumeration,
					true);
			DocumentTemplateContext context = new DocumentTemplateContext(
					new MultiLevelTemplateContextType(), viewer.getDocument(),
					offset, 0);
			TemplateProposal proposal = new EnumTemplateProposal(t, context,
					viewer.getVisibleRegion(), null, weavingLink, clab, textEditor);
			proposals[i++] = proposal;
		}
		return proposals;
	}

	@Override
	public IContextInformation[] computeContextInformation(ITextViewer viewer,
			int offset) {

		return null;
	}

	@Override
	public char[] getCompletionProposalAutoActivationCharacters() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public char[] getContextInformationAutoActivationCharacters() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public String getErrorMessage() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public IContextInformationValidator getContextInformationValidator() {
		// TODO Auto-generated method stub
		return null;
	}

}
