package com.project.password.manager.database.file.storage;

import java.io.File;
import java.util.ArrayList;
import java.util.List;
import org.jetbrains.annotations.Nullable;

import org.jetbrains.annotations.NotNull;

import com.project.password.manager.logging.ITransactionLogger;
import com.project.password.manager.permission.management.VaultPermissions;
import com.project.password.manager.workspace.IWorkspaceLocator;

public class VaultPermissionRepository extends FileStorageRepository<VaultPermissions, String> {

	public VaultPermissionRepository(@NotNull IWorkspaceLocator locator, @NotNull ITransactionLogger logger) {
		super(locator, logger);
	}

	/** Returns the permission file for a vault, creating an empty in-memory model when absent. */
	@NotNull
	public VaultPermissions get(@NotNull String vaultId) {
		VaultPermissions permissions = findById(vaultId);
		return permissions == null ? new VaultPermissions(vaultId) : permissions;
	}

	@Override
	@NotNull
	public List<VaultPermissions> findAll() {
		List<VaultPermissions> result = new ArrayList<>();
		File[] vaultDirectories = workspaceLocator.getVaultWorkspaceLocation().listFiles(File::isDirectory);
		if (vaultDirectories == null) {
			return result;
		}
		for (File vaultDirectory : vaultDirectories) {
			VaultPermissions permissions = super.findById(vaultDirectory.getName());
			if (permissions != null) {
				result.add(permissions);
			}
		}
		return result;
	}

	@Override
	protected File resolveEntityDirectoryInFileSystem(@NotNull String vaultId) {
		if (vaultId.isBlank() || vaultId.equals(".") || vaultId.equals("..") || vaultId.contains("/")
				|| vaultId.contains("\\")) {
			throw new IllegalArgumentException("Invalid vault id for permission storage.");
		}
		return new File(workspaceLocator.getVaultWorkspaceLocation(), vaultId);
	}

	@Override
	@NotNull
	protected Class<VaultPermissions> getEntityClass() {
		return VaultPermissions.class;
	}

	@Override
	@NotNull
	protected String getEntityFileName() {
		return "permissions.json";
	}
}
