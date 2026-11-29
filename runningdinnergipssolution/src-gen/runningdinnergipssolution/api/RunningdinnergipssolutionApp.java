package runningdinnergipssolution.api;

import org.eclipse.emf.common.util.URI;
import org.emoflon.ibex.common.operational.IContextPatternInterpreter;
import org.emoflon.ibex.gt.api.GraphTransformationApp;
import runningdinnermetamodel.RunningdinnermetamodelPackage;

/**
 * An application using the RunningdinnergipssolutionAPI.
 */
public class RunningdinnergipssolutionApp extends GraphTransformationApp<RunningdinnergipssolutionAPI> {

	/**
	 * Creates the application with the given engine.
	 * 
	 * @param engine
	 *            the pattern matching engine
	 */
	public RunningdinnergipssolutionApp(final IContextPatternInterpreter engine) {
		super(engine);
	}

	/**
	 * Creates the application with the given engine.
	 * 
	 * @param engine
	 *            the pattern matching engine
	 * @param workspacePath
	 *            the workspace path
	 */
	public RunningdinnergipssolutionApp(final IContextPatternInterpreter engine, final String workspacePath) {
		super(engine, workspacePath);
	}

	@Override
	public void registerMetaModels() {
		registerMetaModel(RunningdinnermetamodelPackage.eINSTANCE);
	}

	@Override
	public RunningdinnergipssolutionAPI initAPI() {
		if (defaultResource.isPresent()) {
			return new RunningdinnergipssolutionAPI(engine, resourceSet, defaultResource.get(), workspacePath);
		}
		return new RunningdinnergipssolutionAPI(engine, resourceSet, workspacePath);
	}
	
	/**
	 * Initializes the API with a given (dynamic) IBeX pattern path (URI).
	 *
	 * @param patternPath
	 *            the (dynamic) IBeX pattern path (URI) to load the XMI file from.
	 */
	@Override
	public RunningdinnergipssolutionAPI initAPI(final URI patternPath) {
		return new RunningdinnergipssolutionAPI(engine, resourceSet, patternPath);
	}
}
