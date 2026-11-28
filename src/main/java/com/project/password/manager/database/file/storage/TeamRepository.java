package com.project.password.manager.database.file.storage;

import java.io.File;

import com.project.password.manager.logging.ITransactionLogger;
import com.project.password.manager.model.database.file.storage.Team;
import com.project.password.manager.workspace.IWorkspaceLocator;

import jakarta.validation.constraints.NotNull;

public class TeamRepository extends FileStorageRepository<Team, String> {

	public TeamRepository(@NotNull IWorkspaceLocator workspaceLocator, @NotNull ITransactionLogger transactionLogger) {
		super(workspaceLocator, transactionLogger);
	}

	@Override
	@NotNull
	protected File resolveEntityDirectoryInFileSystem(@NotNull String id) {
		return new File(workspaceLocator.getTeamsWorkspaceLocation(), id);
	}

	@Override
	@NotNull
	protected Class<Team> getEntityClass() {
		return Team.class;
	}

	@Override
	@NotNull
	protected String getEntityFileName() {
		return "team.json";
	}

}
