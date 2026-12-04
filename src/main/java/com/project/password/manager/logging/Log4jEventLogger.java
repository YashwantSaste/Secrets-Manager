package com.project.password.manager.logging;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.jetbrains.annotations.NotNull;

import com.project.password.manager.event.IEvent;

public final class Log4jEventLogger implements IEventLogger {
	private static final Logger INFO_LOGGER = LogManager.getLogger("events.info");
	private static final Logger ERROR_LOGGER = LogManager.getLogger("events.error");

	@Override
	public void logEvent(@NotNull IEvent event, @NotNull String level) {
		log(level, event.toString());
	}

	@Override
	public void log(@NotNull String level, @NotNull String message) {
		Logger target = level.equalsIgnoreCase("ERROR") || level.equalsIgnoreCase("FATAL") ? ERROR_LOGGER : INFO_LOGGER;
		switch (level.toUpperCase()) {
		case "ERROR":
		case "FATAL":
			target.error(message);
			break;
		case "WARN":
			target.warn(message);
			break;
		case "DEBUG":
			target.debug(message);
			break;
		case "TRACE":
			target.trace(message);
			break;
		default:
			target.info(message);
		}
	}
}
