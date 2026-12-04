package com.project.password.manager.logging;

import org.jetbrains.annotations.NotNull;

import com.project.password.manager.event.IEvent;

public interface IEventLogger extends ILogger {
	void logEvent(@NotNull IEvent event, @NotNull String level);
}
