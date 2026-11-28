package com.project.password.manager.guice;

import org.jetbrains.annotations.NotNull;

import com.project.password.manager.workspace.IWorkspace;
import com.project.password.manager.workspace.IWorkspaceLocator;

public class PlatformWorkspace {

	private PlatformWorkspace() {
		// Workspace related instance provider
	}

	private static final class Holder {
		private static final PlatformWorkspace INSTANCE = new PlatformWorkspace();
	}

	@NotNull
	public static PlatformWorkspace getWorkspaceContext() {
		return Holder.INSTANCE;
	}

	@NotNull
	public IWorkspace getWorkspace() {
		return GuicePlatform.getInstance(IWorkspace.class);
	}

	@NotNull
	public IWorkspaceLocator getLocator() {
		return GuicePlatform.getInstance(IWorkspaceLocator.class);
	}
}
