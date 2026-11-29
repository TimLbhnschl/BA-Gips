package runningdinnerwsrunner.utils;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.LinkedHashSet;
import java.util.Objects;
import java.util.Set;

public final class FileUtils {

	private FileUtils() {
	}

	public static Path resolveDatasetDirectory(final String argument) throws IOException {
		Objects.requireNonNull(argument, "Dataset argument must not be null.");
		if (argument.isBlank()) {
			throw new IllegalArgumentException("Dataset argument must not be blank.");
		}

		final Path requested = Path.of(argument).normalize();
		final Set<Path> candidates = new LinkedHashSet<>();
		candidates.add(requested);
		candidates.add(Path.of("resources").resolve(requested).normalize());
		candidates.add(Path.of("runningdinnermetamodel", "resources").resolve(requested).normalize());
		candidates.add(Path.of("..", "runningdinnermetamodel").resolve(requested).normalize());
		candidates.add(Path.of("..", "runningdinnermetamodel", "resources").resolve(requested).normalize());

		for (final Path candidate : candidates) {
			if (Files.isDirectory(candidate)
					&& Files.isRegularFile(candidate.resolve("inputCsvTeams.csv"))
					&& Files.isRegularFile(candidate.resolve("inputCsvWayMatrix.csv"))
					&& Files.isRegularFile(candidate.resolve("distanceToParty.csv"))) {
				return candidate.toAbsolutePath().normalize();
			}
		}

		throw new IOException("No dataset directory containing inputCsvTeams.csv, "
				+ "inputCsvWayMatrix.csv and distanceToParty.csv was found. Checked: " + candidates);
	}

	public static boolean containsFiles(final Path root, final String... relativePaths) {
		Objects.requireNonNull(root);
		Objects.requireNonNull(relativePaths);
		for (final String relativePath : relativePaths) {
			if (!Files.isRegularFile(root.resolve(relativePath))) {
				return false;
			}
		}
		return true;
	}

	public static Path copyClasspathResource(final Class<?> resourceAnchor, final String resourcePath,
			final Path destinationRoot) throws IOException {
		Objects.requireNonNull(resourceAnchor);
		Objects.requireNonNull(resourcePath);
		Objects.requireNonNull(destinationRoot);

		final Path destination = destinationRoot.resolve(resourcePath).normalize();
		if (!destination.startsWith(destinationRoot.normalize())) {
			throw new IOException("Resource path escapes its destination: " + resourcePath);
		}
		Files.createDirectories(destination.getParent());

		try (InputStream resource = resourceAnchor.getResourceAsStream("/" + resourcePath)) {
			if (resource == null) {
				throw new IOException("Classpath resource not found: " + resourcePath);
			}
			Files.copy(resource, destination, StandardCopyOption.REPLACE_EXISTING);
		}
		destination.toFile().deleteOnExit();
		return destination;
	}

}
