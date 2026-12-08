package com.project.password.manager.permission.management;

import java.util.List;

import org.jetbrains.annotations.NotNull;

import com.project.password.manager.exceptions.EntityNotFoundException;
import com.project.password.manager.model.IRole;
import com.project.password.manager.model.IUserGroup;
import com.project.password.manager.model.IVault;
import com.project.password.manager.model.VaultScope;
import com.project.password.manager.scope.TeamScope;
import com.project.password.manager.scope.UserGroupScope;
import com.project.password.manager.scope.UserScope;
import com.project.password.manager.service.TeamService;
import com.project.password.manager.service.UserGroupService;
import com.project.password.manager.service.VaultPermissionService;

public class VaultPermissionResolver implements IPermissionResolver {

	@NotNull
	private final VaultPermissionService vaultPermissionService;
	@NotNull
	private final TeamService teamService;
	@NotNull
	private final UserGroupService userGroupService;

	public VaultPermissionResolver(@NotNull VaultPermissionService vaultPermissionService,
			@NotNull TeamService teamService, @NotNull UserGroupService userGroupService) {
		this.vaultPermissionService = vaultPermissionService;
		this.teamService = teamService;
		this.userGroupService = userGroupService;
	}

	@Override
	@NotNull
	public IPermission resolvePermission(@NotNull String userId, @NotNull IVault vault) {
		Permission effective = Permission.builder().allFalse().build();
		if (vault.getScope() == VaultScope.USER && userId.equals(vault.getScopeId())) {
			return Permission.builder().allTrue().build();
		}
		if (vault.getScope() == VaultScope.TEAM && teamService.isUserOwnerOfTeam(vault.getScopeId(), userId)) {
			return Permission.builder().allTrue().build();
		}

		List<IRole> roles = vaultPermissionService.getRolesForResolution(vault.getId());
		for (IRole role : roles) {
			if (role == null || role.getScope() == null || role.getPermission() == null) {
				continue;
			}
			if (applies(role, userId)) {
				merge(effective, role.getPermission());
			}
		}
		return effective;
	}

	private boolean applies(@NotNull IRole role, @NotNull String userId) {
		if (role.getScope() instanceof UserScope userScope) {
			return userId.equals(userScope.getScopeId());
		}
		if (role.getScope() instanceof TeamScope teamScope) {
			try {
				return teamService.isUserMemberOfTeam(teamScope.getScopeId(), userId);
			} catch (EntityNotFoundException missingTeam) {
				return false;
			}
		}
		if (role.getScope() instanceof UserGroupScope groupScope) {
			IUserGroup group = userGroupService.getGroup(groupScope.getScopeId());
			return group != null && group.getUsers().contains(userId);
		}
		return false;
	}

	private void merge(@NotNull Permission into, @NotNull IPermission from) {
		into.setRead(into.canRead() || from.canRead());
		into.setCreate(into.canCreate() || from.canCreate());
		into.setEdit(into.canEdit() || from.canEdit());
		into.setDelete(into.canDelete() || from.canDelete());
		into.setManageAccess(into.canManageAccess() || from.canManageAccess());
	}
}
