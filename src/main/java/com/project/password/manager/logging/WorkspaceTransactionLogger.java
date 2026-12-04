package com.project.password.manager.logging;

import java.time.Instant;

import org.apache.logging.log4j.LogManager;
import org.jetbrains.annotations.Nullable;

import com.project.password.manager.configuration.IApplicationConfiguration;
import com.project.password.manager.workspace.IWorkspaceLocator;

import jakarta.validation.constraints.NotNull;

public class WorkspaceTransactionLogger implements ITransactionLogger {

	@NotNull
	private final IWorkspaceLocator locator;

	public WorkspaceTransactionLogger(@NotNull IWorkspaceLocator locator) {
		this.locator = locator;
	}

	@Override
	public void logRepositoryOperation(boolean databaseOperation, @NotNull String repositoryName,
			@NotNull String operation, @NotNull String entityType, @Nullable String entityId, @NotNull String status,
			@Nullable String details) {
		IApplicationConfiguration appConfiguration = getApplicationConfiguratio();
		if (databaseOperation && !appConfiguration.includeDatabaseTransactions()) {
			return;
		}
		if (!appConfiguration.transactionLoggingEnabled())
			return;
		String message = new TransactionLogEntry(Instant.now(), databaseOperation ? "database" : "repository",
				repositoryName, operation, entityType, entityId, status, details).toLine();
		if ("FAILURE".equalsIgnoreCase(status) || "ERROR".equalsIgnoreCase(status)) {
			LogManager.getLogger("transactions.error").error(message);
		} else {
			LogManager.getLogger("transactions.info").info(message);
		}
	}

	@Override
	public void log(@NotNull String level, @NotNull String message) {
		if (!getApplicationConfiguratio().transactionLoggingEnabled()) {
			return;
		}
		if ("ERROR".equalsIgnoreCase(level) || "FATAL".equalsIgnoreCase(level)) {
			LogManager.getLogger("transactions.error").error(message);
		} else {
			LogManager.getLogger("transactions.info").info(message);
		}
	}

	@NotNull
	private IApplicationConfiguration getApplicationConfiguratio() {
		return locator.getWorkspace().getConfiguration().applicationConfiguration();
	}
}
