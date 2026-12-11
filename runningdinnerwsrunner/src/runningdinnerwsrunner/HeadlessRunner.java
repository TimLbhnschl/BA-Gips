package runningdinnerwsrunner;

import java.io.IOException;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.util.logging.Logger;

import org.emoflon.gips.core.milp.SolverOutput;

import runningdinnergipssolution.api.gips.RunningdinnergipssolutionGipsAPI;
import runningdinnermetamodel.CsvToModel;
import runningdinnerwsrunner.utils.FileUtils;
import runningdinnerwsrunner.utils.LoggerUtils;
import runningdinnerwsrunner.utils.XmiSetupUtil;

public class HeadlessRunner {

	private static final Logger logger = Logger.getLogger(HeadlessRunner.class.getName());

	public static void main(String[] args) {
		if (args.length != 5) {
			throw new IllegalArgumentException(
					"Expected five arguments: <dataset folder> <thread count> <time limit> <age multiplier> <distance multiplier>.");
		}
		
		LoggerUtils.configureLogging(logger);
		final Path datasetDirectory;
		try {
			datasetDirectory = FileUtils.resolveDatasetDirectory(args[0]);
		} catch (final IOException e) {
			throw new IllegalArgumentException("Could not locate the dataset directory.", e);
		}
		final String ageMultiplier = args[3];
		final String distanceMultiplier = args[4];
		final Path inputModel = datasetDirectory.resolve("model-in.xmi");
		final Path outputModel = datasetDirectory.resolve("model-out.xmi");
		final CsvToModel converter = new CsvToModel();
		try {
			converter.convertCsvToModel(
					datasetDirectory.resolve("inputCsvTeams.csv").toString(),
					datasetDirectory.resolve("inputCsvWayMatrix.csv").toString(),
					datasetDirectory.resolve("distanceToParty.csv").toString(),
					ageMultiplier,
					distanceMultiplier);
			converter.save(inputModel.toString());
		} catch (final IOException e) {
			throw new IllegalStateException("Could not create the input model.", e);
		}

		final RunningdinnergipssolutionGipsAPI gipsApi = new RunningdinnergipssolutionGipsAPI();
		boolean initialized = false;
		try {
			XmiSetupUtil.initialize(gipsApi, inputModel);
			initialized = true;
			
			gipsApi.getSolverConfig().setEnableThreadCount(true);
			gipsApi.getSolverConfig().setThreadCount(Integer.valueOf(args[1])); // TODO
			gipsApi.getSolverConfig().setEnableTimeLimit(true);
			gipsApi.getSolverConfig().setTimeLimit(Double.valueOf(args[2])); // TODO
			System.out.println("Building the Problem startet at:" + LocalDateTime.now());
			gipsApi.buildProblem(true);
			System.out.println("Building the Problem endet at:" + LocalDateTime.now());
			try (final SolverOutput output = gipsApi.solveProblem()) {
				logger.info("Solver status: " + output.status());
				if (output.solutionCount() == 0) {
					throw new IllegalStateException("GIPS did not find a solution.");
				}
				logger.info("Objective value: " + output.objectiveValue());
			}

			gipsApi.applyAllNonZeroMappings();
			gipsApi.saveResult(outputModel.toString());
			logger.info("Optimized model saved to " + outputModel.toAbsolutePath());
		} catch (final IOException e) {
			throw new IllegalStateException("Could not save the optimized model.", e);
		} finally {
			if (initialized) {
				gipsApi.terminate();
			}
		}
	}
}
