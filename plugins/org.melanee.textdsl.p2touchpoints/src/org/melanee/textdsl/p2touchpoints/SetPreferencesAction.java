package org.melanee.textdsl.p2touchpoints;

import java.util.Map;

import org.eclipse.core.runtime.IStatus;
import org.eclipse.core.runtime.Status;
import org.eclipse.equinox.p2.engine.spi.ProvisioningAction;
import org.eclipse.jface.dialogs.MessageDialog;
import org.eclipse.jface.preference.IPreferenceStore;
import org.eclipse.swt.widgets.Display;
import org.melanee.core.workbench.preferences.PreferenceConstants;

public class SetPreferencesAction extends ProvisioningAction {

	private static final String TEXTUAL_DSL_EXTENSION_POINT_ID = "org.melanee.textdsl.service";
	
	@Override
	public IStatus execute(Map<String, Object> parameters) {
		
		IPreferenceStore store = org.melanee.core.workbench.Activator.getDefault().getPreferenceStore();
//		//Set the textual dsl service active
//		store.setValue(PreferenceConstants.P_ACTIVE_TEXTUAL_VISUALIZATION_ENGINE, TEXTUAL_DSL_EXTENSION_POINT_ID);
		
		if (Display.getDefault() != null)   
			   Display.getDefault().asyncExec(new Runnable() {   
			  
			    @Override  
			    public void run() {
			     MessageDialog.openInformation(Display.getDefault().getActiveShell(), "Feature installation",   
			       "Your feature is in the process of being installed.");
			    }   
			   }); 
		
		return Status.OK_STATUS;
	}

	@Override
	public IStatus undo(Map<String, Object> parameters) {
		
		 if (Display.getDefault() != null)   
			   Display.getDefault().asyncExec(new Runnable() {   
			  
			    @Override  
			    public void run() {
			     MessageDialog.openInformation(Display.getDefault().getActiveShell(), "Feature installation",   
			       "Your feature is in the process of being uninstalled.");
			    }   
			   }); 
		
		 
//		 IPreferenceStore store = org.melanee.core.workbench.Activator.getDefault().getPreferenceStore();
//		//If the textual dsl service was set active remove it
//		if (TEXTUAL_DSL_EXTENSION_POINT_ID.equals(store.getString(PreferenceConstants.P_ACTIVE_TEXTUAL_VISUALIZATION_ENGINE)))
//				store.setValue(PreferenceConstants.P_ACTIVE_TEXTUAL_VISUALIZATION_ENGINE, TEXTUAL_DSL_EXTENSION_POINT_ID);
		
		return Status.OK_STATUS;
	}

}
