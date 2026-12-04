package com.project.password.manager.workspace;

import java.io.File;

import org.jetbrains.annotations.NotNull;

import com.project.password.manager.configuration.IConfiguration;

public interface IWorkspace {

	@NotNull
	IWorkspace getWorkspace();

	@NotNull
	File getRoot();

	boolean workspaceExists();

	boolean fileExists(@NotNull File file);

	void configureWorkSpace();

	void createDirectories(@NotNull String... folders);

	@NotNull
	IConfiguration getConfiguration();

}
