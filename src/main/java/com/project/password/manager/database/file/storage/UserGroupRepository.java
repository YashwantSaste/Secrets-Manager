package com.project.password.manager.database.file.storage;

import java.io.File;

import com.project.password.manager.logging.ITransactionLogger;
import com.project.password.manager.model.database.file.storage.UserGroup;
import com.project.password.manager.workspace.IWorkspaceLocator;

import jakarta.validation.constraints.NotNull;

public class UserGroupRepository extends FileStorageRepository<UserGroup, String> {

	public UserGroupRepository(@NotNull IWorkspaceLocator workspaceLocator,
			@NotNull ITransactionLogger transactionLogger) {
		super(workspaceLocator, transactionLogger);
	}

	@Override
	@NotNull
	protected File resolveEntityDirectoryInFileSystem(@NotNull String id) {
		return new File(workspaceLocator.getUserGroupsWorkspaceLocation(), id);
	}

	@Override
	@NotNull
	protected Class<UserGroup> getEntityClass() {
		return UserGroup.class;
	}

	@Override
	@NotNull
	protected String getEntityFileName() {
		return "group.json";
	}
}
