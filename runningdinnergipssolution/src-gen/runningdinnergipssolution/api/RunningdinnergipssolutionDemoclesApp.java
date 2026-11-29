package runningdinnergipssolution.api;

import org.emoflon.ibex.gt.democles.runtime.DemoclesGTEngine;

/**
 * An application using the RunningdinnergipssolutionAPI with Democles.
 */
public class RunningdinnergipssolutionDemoclesApp extends RunningdinnergipssolutionApp {

	/**
	 * Creates the application with Democles.
	 */
	public RunningdinnergipssolutionDemoclesApp() {
		super(new DemoclesGTEngine());
	}

	/**
	 * Creates the application with Democles.
	 * 
	 * @param workspacePath
	 *            the workspace path
	 */
	public RunningdinnergipssolutionDemoclesApp(final String workspacePath) {
		super(new DemoclesGTEngine(), workspacePath);
	}
}
