package com.project.password.manager.workspace;

import java.io.File;
import java.io.FileNotFoundException;

import org.jetbrains.annotations.NotNull;

public interface IWorkspaceLocator {

	@NotNull
	String USERS_WORKSPACE_FOLDER = "users";

	@NotNull
	String VAULTS_WORKSPACE_FOLDER = "vaults";

	@NotNull
	String ENTRIES_WORKSPACE_FOLDER = "entries";

	@NotNull
	String LOGS_WORKSPACE_FOLDER = "logs";

	@NotNull
	String USER_GROUPS_WORKSPACE_FOLDER = "user_groups";

	@NotNull
	String REVISIONS_WORKSPACE_FOLDER = "revisions";

	@NotNull
	String TEAMS_WORKSPACE_FOLDER = "teams";

	@NotNull
	IWorkspace getWorkspace();

	@NotNull
	File getLocationOfFolder(@NotNull String folderName);

	@NotNull
	File getLocationOfFolderIfExists(@NotNull String folderName) throws FileNotFoundException;

	@NotNull
	File getWorkspaceRoot();

	@NotNull
	File getUserWorkspaceLocation();

	@NotNull
	File getVaultWorkspaceLocation();

	@NotNull
	File getEntriesWorkspaceLocation();

	@NotNull
	File getLogsWorkspaceLocation();

	@NotNull
	File getRevisionsWorkspaceLocation();

	@NotNull
	File getUserGroupsWorkspaceLocation();

	@NotNull
	File getTeamsWorkspaceLocation();
}
