package runningdinnergipssolution.api;

import org.emoflon.ibex.gt.hipe.runtime.HiPEGTEngine;

/**
 * An application using the RunningdinnergipssolutionAPI with HiPE.
 */
public class RunningdinnergipssolutionHiPEApp extends RunningdinnergipssolutionApp {

	/**
	 * Creates the application with HiPE.
	 */
	public RunningdinnergipssolutionHiPEApp() {
		super(new HiPEGTEngine());
	}

	/**
	 * Creates the application with HiPE.
	 * 
	 * @param workspacePath
	 *            the workspace path
	 */
	public RunningdinnergipssolutionHiPEApp(final String workspacePath) {
		super(new HiPEGTEngine(), workspacePath);
	}
}
