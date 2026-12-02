package runningdinnerwsrunner.utils;

import java.util.Objects;
import java.util.logging.ConsoleHandler;
import java.util.logging.Formatter;
import java.util.logging.LogRecord;
import java.util.logging.Logger;

public final class LoggerUtils {

	private LoggerUtils() {
	}

	public static void configureLogging(final Logger logger) {
		Objects.requireNonNull(logger, "Logger must not be null.");
		logger.setUseParentHandlers(false);
		if (logger.getHandlers().length == 0) {
			final ConsoleHandler handler = new ConsoleHandler();
			handler.setFormatter(new Formatter() {
				@Override
				public String format(final LogRecord record) {
					return record.getMessage() + System.lineSeparator();
				}
			});
			logger.addHandler(handler);
		}
	}
}
