package com.project.password.manager.logging;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public interface ITransactionLogger extends ILogger {

	void logRepositoryOperation(boolean databaseOperation, @NotNull String repositoryName, @NotNull String operation,
			@NotNull String entityType, @Nullable String entityId, @NotNull String status, @Nullable String details);
}
