package com.project.password.manager.service;

import java.util.List;
import java.util.UUID;

import org.jetbrains.annotations.NotNull;

import com.project.password.manager.database.DataRepository;
import com.project.password.manager.exceptions.AccessDeniedException;
import com.project.password.manager.exceptions.EntityNotFoundException;
import com.project.password.manager.model.IEntity;
import com.project.password.manager.model.IRole;
import com.project.password.manager.model.ITeam;
import com.project.password.manager.model.IUser;
import com.project.password.manager.model.IUserGroup;
import com.project.password.manager.permission.management.IPermission;
import com.project.password.manager.scope.IScope;
import com.project.password.manager.scope.TeamScope;
import com.project.password.manager.scope.UserGroupScope;
import com.project.password.manager.scope.UserScope;

/** Manages custom roles stored in each vault's permissions.json file. */
public class VaultPermissionService {
	private final VaultPermissionStorageService permissionStorageService;
	private final VaultAccessService accessService;
	private final DataRepository<IUser, String> userRepository;
	private final DataRepository<ITeam, String> teamRepository;
	private final DataRepository<IUserGroup, String> groupRepository;

	public VaultPermissionService(@NotNull VaultPermissionStorageService permissionStorageService,
			@NotNull VaultAccessService accessService, @NotNull DataRepository<IUser, String> userRepository,
			@NotNull DataRepository<ITeam, String> teamRepository,
			@NotNull DataRepository<IUserGroup, String> groupRepository) {
		this.permissionStorageService = permissionStorageService;
		this.accessService = accessService;
		this.userRepository = userRepository;
		this.teamRepository = teamRepository;
		this.groupRepository = groupRepository;
	}

	public void assignRole(@NotNull String actorUserId, @NotNull String vaultId, @NotNull IRole role) {
		accessService.requireUserPermission(actorUserId, vaultId, VaultAccessService.Action.MANAGE_ACCESS);
		IScope scope = role.getScope();
		validateScope(scope);
		validatePrincipalExists(scope);
		if (role.getPermission() == null) {
			throw new IllegalArgumentException("Role permissions are required.");
		}
		IPermission actorPermission = accessService.getEffectivePermission(actorUserId, vaultId);
		if (!isSubset(role.getPermission(), actorPermission)) {
			throw new AccessDeniedException(
					"You cannot assign permissions that exceed your own vault permissions.");
		}
		if (role.getId() == null || role.getId().isBlank()) {
			role.setId(UUID.randomUUID().toString());
		}

		List<IRole> roles = new java.util.ArrayList<>(permissionStorageService.getRoles(vaultId));
		roles.removeIf(existing -> existing.getId().equals(role.getId()));
		roles.add(role);
		permissionStorageService.saveRoles(vaultId, roles);
	}

	public boolean revokeRole(@NotNull String actorUserId, @NotNull String vaultId, @NotNull IScope scope) {
		accessService.requireUserPermission(actorUserId, vaultId, VaultAccessService.Action.MANAGE_ACCESS);
		validateScope(scope);
		List<IRole> roles = new java.util.ArrayList<>(permissionStorageService.getRoles(vaultId));
		boolean removed = roles.removeIf(role -> samePrincipal(role.getScope(), scope));
		if (removed) {
			permissionStorageService.saveRoles(vaultId, roles);
		}
		return removed;
	}

	public boolean revokeRole(@NotNull String actorUserId, @NotNull String vaultId, @NotNull String roleId) {
		accessService.requireUserPermission(actorUserId, vaultId, VaultAccessService.Action.MANAGE_ACCESS);
		List<IRole> roles = new java.util.ArrayList<>(permissionStorageService.getRoles(vaultId));
		boolean removed = roles.removeIf(role -> roleId.equals(role.getId()));
		if (removed) {
			permissionStorageService.saveRoles(vaultId, roles);
		}
		return removed;
	}

	@NotNull
	public List<IRole> getRoles(@NotNull String actorUserId, @NotNull String vaultId) {
		accessService.requireUserPermission(actorUserId, vaultId, VaultAccessService.Action.MANAGE_ACCESS);
		return permissionStorageService.getRoles(vaultId);
	}

	/** Creates the permission file for a newly-created vault if it does not exist. */
	public void initializeVault(@NotNull String vaultId) {
		permissionStorageService.initializeVault(vaultId);
	}

	/** Adds a built-in role during vault creation, before access is exposed to users. */
	public void addBuiltInRole(@NotNull String vaultId, @NotNull IRole role) {
		List<IRole> roles = new java.util.ArrayList<>(permissionStorageService.getRoles(vaultId));
		roles.removeIf(existing -> existing.getId().equals(role.getId()));
		roles.add(role);
		permissionStorageService.saveRoles(vaultId, roles);
	}

	/** Internal permission lookup for the resolver; callers cannot bypass access checks through it. */
	@NotNull
	public List<IRole> getRolesForResolution(@NotNull String vaultId) {
		return permissionStorageService.getRoles(vaultId);
	}

	private void validateScope(@NotNull IScope scope) {
		if (!(scope instanceof UserScope || scope instanceof TeamScope || scope instanceof UserGroupScope)) {
			throw new IllegalArgumentException("Vault roles must be scoped to a user, team, or user group.");
		}
		if (scope.getScopeId().isBlank()) {
			throw new IllegalArgumentException("Role scope id is required.");
		}
	}

	private void validatePrincipalExists(@NotNull IScope scope) {
		IEntity entity;
		if (scope instanceof UserScope) {
			entity = userRepository.findById(scope.getScopeId());
		} else if (scope instanceof TeamScope) {
			entity = teamRepository.findById(scope.getScopeId());
		} else {
			entity = groupRepository.findById(scope.getScopeId());
		}
		if (entity == null) {
			throw new EntityNotFoundException("The role's scoped user, team, or group does not exist.");
		}
	}

	private boolean samePrincipal(@NotNull IScope left, @NotNull IScope right) {
		return left.getClass().equals(right.getClass()) && left.getScopeId().equals(right.getScopeId());
	}

	private boolean isSubset(@NotNull IPermission requested, @NotNull IPermission actor) {
		return (!requested.canRead() || actor.canRead()) && (!requested.canCreate() || actor.canCreate())
				&& (!requested.canEdit() || actor.canEdit()) && (!requested.canDelete() || actor.canDelete())
				&& (!requested.canManageAccess() || actor.canManageAccess());
	}
}
