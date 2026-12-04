package com.project.password.manager.logging;

import org.jetbrains.annotations.NotNull;

public interface ILogger {

	void log(@NotNull String level, @NotNull String message);
}
