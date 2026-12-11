package runningdinnergipssolution.runner;

import java.io.IOException;

import org.eclipse.emf.common.util.URI;
import org.emoflon.gips.core.milp.SolverOutput;

import runningdinnergipssolution.api.gips.RunningdinnergipssolutionGipsAPI;

public class Runner {

	public static void main(String[] args) {
		String folder = args[0];
	
		final RunningdinnergipssolutionGipsAPI gipsApi = new RunningdinnergipssolutionGipsAPI();
		gipsApi.init(URI.createFileURI("C:/Studium/BachelorArbeit/Programme/Eclipse_Workspaces/runtime-gipstests/runningdinnermetamodel/resources/" + folder + "/model-in.xmi"));

		//gipsApi.getTracer().enableTracing(true);
		//gipsApi.getEclipseIntegrationConfig().setSolutionValuesSynchronizationEnabled(true);
		
		gipsApi.buildProblem(true);
		final SolverOutput output = gipsApi.solveProblem();
		System.out.println(output.status());
		System.out.println(output.objectiveValue());
		
		//System.out.println(gipsApi.getTeamToGroup	Assignment().getMappings().size());
		//System.out.println(gipsApi.getGuestAssignment().getMappings().size());

		gipsApi.applyAllNonZeroMappings();
		
		try {
			gipsApi.saveResult("C:/Studium/BachelorArbeit/Programme/Eclipse_Workspaces/runtime-gipstests/runningdinnermetamodel/resources/" + folder + "/model-out.xmi");
		} catch (final IOException e) {
			e.printStackTrace();
		}
		
		gipsApi.terminate();
		
	}

}
