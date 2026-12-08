package com.project.password.manager.service;

import java.util.List;

import org.jetbrains.annotations.NotNull;

import com.project.password.manager.database.file.storage.VaultPermissionRepository;
import com.project.password.manager.model.IRole;
import com.project.password.manager.permission.management.VaultPermissions;

/** Persistence boundary for per-vault role data. */
public class VaultPermissionStorageService {
	private final VaultPermissionRepository repository;

	public VaultPermissionStorageService(@NotNull VaultPermissionRepository repository) {
		this.repository = repository;
	}

	@NotNull
	public List<IRole> getRoles(@NotNull String vaultId) {
		return List.copyOf(repository.get(vaultId).getRoles());
	}

	public void saveRoles(@NotNull String vaultId, @NotNull List<IRole> roles) {
		VaultPermissions permissions = repository.get(vaultId);
		permissions.setRoles(roles);
		repository.update(vaultId, permissions);
	}

	public void initializeVault(@NotNull String vaultId) {
		if (repository.findById(vaultId) == null) {
			repository.save(new VaultPermissions(vaultId));
		}
	}
}
