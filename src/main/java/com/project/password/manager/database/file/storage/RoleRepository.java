package com.project.password.manager.database.file.storage;

import java.io.File;

import com.project.password.manager.logging.ITransactionLogger;
import com.project.password.manager.model.database.file.storage.Role;
import com.project.password.manager.workspace.IWorkspaceLocator;

import jakarta.validation.constraints.NotNull;

public class RoleRepository extends FileStorageRepository<Role, String> {

	public RoleRepository(@NotNull IWorkspaceLocator workspaceLocator,
			@NotNull ITransactionLogger transactionLogger) {
		super(workspaceLocator, transactionLogger);
	}

	@Override
	@NotNull
	protected File resolveEntityDirectoryInFileSystem(@NotNull String id) {
		return workspaceLocator.getRoleWorkspaceLocation();
	}

	@Override
	@NotNull
	protected Class<Role> getEntityClass() {
		return Role.class;
	}

	@Override
	@NotNull
	protected String getEntityFileName() {
		return "role.json";
	}

}
