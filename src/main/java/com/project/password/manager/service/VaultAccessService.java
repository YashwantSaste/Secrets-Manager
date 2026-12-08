package com.project.password.manager.service;

import java.util.ArrayList;
import java.util.List;

import jakarta.validation.constraints.NotNull;

import com.google.inject.Inject;
import com.project.password.manager.database.DataRepository;
import com.project.password.manager.exceptions.EntityNotFoundException;
import com.project.password.manager.exceptions.AccessDeniedException;
import com.project.password.manager.model.IVault;
import com.project.password.manager.permission.management.IPermission;
import com.project.password.manager.permission.management.IPermissionResolver;

public class VaultAccessService {

	@NotNull
	private final DataRepository<IVault, String> vaultRepository;
	@NotNull
	private final IPermissionResolver permissionResolver;

	@Inject
	public VaultAccessService(@NotNull DataRepository<IVault, String> vaultRepository,
			@NotNull IPermissionResolver permissionResolver) {
		this.vaultRepository = vaultRepository;
		this.permissionResolver = permissionResolver;
	}

	@NotNull
	public List<IVault> findVaultsAccessibleToUser(@NotNull String userId) {
		List<IVault> accessibleVaults = new ArrayList<>();
		for (IVault vault : vaultRepository.findAll()) {
			if (permissionResolver.resolvePermission(userId, vault).canRead()) {
				accessibleVaults.add(vault);
			}
		}
		return accessibleVaults;
	}

	@NotNull
	public IVault requireUserAccessibleVault(@NotNull String userId, @NotNull String vaultId) {
		return requireUserPermission(userId, vaultId, Action.READ);
	}

	@NotNull
	public IVault requireUserPermission(@NotNull String userId, @NotNull String vaultId, @NotNull Action action) {
		IVault vault = vaultRepository.findById(vaultId);
		if (vault == null) {
			throw new EntityNotFoundException("The vault with id " + vaultId + " does not exist");
		}
		if (!allows(permissionResolver.resolvePermission(userId, vault), action)) {
			throw new AccessDeniedException("You do not have " + action.message + " permission for vault " + vaultId + ".");
		}
		return vault;
	}

	public void requireUserCanManageVault(@NotNull String userId, @NotNull IVault vault) {
		if (!permissionResolver.resolvePermission(userId, vault).canManageAccess())
			throw new AccessDeniedException("You do not have permission to manage access for vault " + vault.getId() + ".");
	}

	@NotNull
	public IPermission getEffectivePermission(@NotNull String userId, @NotNull IVault vault) {
		return permissionResolver.resolvePermission(userId, vault);
	}

	@NotNull
	public IPermission getEffectivePermission(@NotNull String userId, @NotNull String vaultId) {
		IVault vault = vaultRepository.findById(vaultId);
		if (vault == null) throw new EntityNotFoundException("The vault with id " + vaultId + " does not exist");
		return permissionResolver.resolvePermission(userId, vault);
	}

	public boolean hasPermission(@NotNull String userId, @NotNull IVault vault, @NotNull Action action) {
		return allows(permissionResolver.resolvePermission(userId, vault), action);
	}

	private boolean allows(@NotNull IPermission permission, @NotNull Action action) {
		return switch (action) {
		case READ -> permission.canRead();
		case CREATE -> permission.canCreate();
		case EDIT -> permission.canEdit();
		case DELETE -> permission.canDelete();
		case MANAGE_ACCESS -> permission.canManageAccess();
		};
	}

	public enum Action {
		READ("read"), CREATE("create"), EDIT("edit"), DELETE("delete"), MANAGE_ACCESS("manage access");
		private final String message;
		Action(String message) { this.message = message; }
	}
}
