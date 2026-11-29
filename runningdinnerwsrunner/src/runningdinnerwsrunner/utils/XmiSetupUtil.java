package runningdinnerwsrunner.utils;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Objects;

import org.eclipse.emf.common.util.URI;

import hipe.engine.config.HiPEPathOptions;
import runningdinnergipssolution.api.gips.RunningdinnergipssolutionGipsAPI;

public final class XmiSetupUtil {

	private static final String GIPS_MODEL = "runningdinnergipssolution/api/gips/gips-model.xmi";
	private static final String IBEX_PATTERNS = "runningdinnergipssolution/api/ibex-patterns.xmi";
	private static final String HIPE_NETWORK = "runningdinnergipssolution/hipe/engine/hipe-network.xmi";
	private static final String HIPE_PATTERNS = "runningdinnergipssolution/hipe/engine/hipe-patterns.xmi";
	private static final String HIPE_ENGINE_CLASS = "runningdinnergipssolution.hipe.engine.HiPEEngine";
	private static final String[] REQUIRED_RESOURCES = {
			GIPS_MODEL, IBEX_PATTERNS, HIPE_NETWORK, HIPE_PATTERNS
	};

	private XmiSetupUtil() {
	}

	public static void initialize(final RunningdinnergipssolutionGipsAPI gipsApi, final Path inputModel)
			throws IOException {
		Objects.requireNonNull(gipsApi, "GIPS API must not be null.");
		Objects.requireNonNull(inputModel, "Input model path must not be null.");
		if (!Files.isRegularFile(inputModel)) {
			throw new IOException("Input model does not exist: " + inputModel);
		}

		final Path resourceRoot = resolveResourceRoot();
		final Path gipsModel = resourceRoot.resolve(GIPS_MODEL);
		final Path ibexPatterns = resourceRoot.resolve(IBEX_PATTERNS);
		final Path hipeNetwork = resourceRoot.resolve(HIPE_NETWORK);

		HiPEPathOptions.getInstance().setNetworkPath(toEmfUri(hipeNetwork));
		HiPEPathOptions.getInstance().setEngineClassName(HIPE_ENGINE_CLASS);
		gipsApi.init(toEmfUri(gipsModel), toEmfUri(inputModel), toEmfUri(ibexPatterns));
	}

	private static Path resolveResourceRoot() throws IOException {
		final Path[] roots = {
				Path.of("runningdinnergipssolution", "src-gen"),
				Path.of("runningdinnergipssolution", "bin"),
				Path.of("src-gen"),
				Path.of("bin"),
				Path.of(".")
		};
		for (final Path root : roots) {
			if (FileUtils.containsFiles(root, REQUIRED_RESOURCES)) {
				return root.toAbsolutePath().normalize();
			}
		}

		final Path extractedRoot = Files.createTempDirectory("runningdinner-gips-");
		extractedRoot.toFile().deleteOnExit();
		try {
			for (final String resource : REQUIRED_RESOURCES) {
				FileUtils.copyClasspathResource(RunningdinnergipssolutionGipsAPI.class, resource, extractedRoot);
			}
			return extractedRoot;
		} catch (final IOException e) {
			throw new IOException("Could not resolve the generated GIPS/HiPE XMI resources.", e);
		}
	}

	private static URI toEmfUri(final Path path) {
		return URI.createFileURI(path.toAbsolutePath().normalize().toString());
	}
}
