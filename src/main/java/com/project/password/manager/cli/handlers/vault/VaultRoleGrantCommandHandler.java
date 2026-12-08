package com.project.password.manager.cli.handlers.vault;

import java.util.Locale;
import java.util.UUID;

import org.jetbrains.annotations.NotNull;

import com.google.inject.Inject;
import com.project.password.manager.cli.commands.vault.VaultRoleGrantCommand;
import com.project.password.manager.cli.handlers.AbstractAuthorizedCommandHandler;
import com.project.password.manager.cli.runtime.CliOutput;
import com.project.password.manager.cli.runtime.CliSession;
import com.project.password.manager.cli.runtime.CliTheme;
import com.project.password.manager.exceptions.EntityNotFoundException;
import com.project.password.manager.model.database.file.storage.Role;
import com.project.password.manager.permission.management.Permission;
import com.project.password.manager.scope.IScope;
import com.project.password.manager.scope.TeamScope;
import com.project.password.manager.scope.UserGroupScope;
import com.project.password.manager.scope.UserScope;
import com.project.password.manager.service.UserService;
import com.project.password.manager.service.VaultPermissionService;
import com.project.password.manager.middleware.RequireAuthorization;

public class VaultRoleGrantCommandHandler extends AbstractAuthorizedCommandHandler<VaultRoleGrantCommand.Request> {
	private final VaultPermissionService permissionService;

	@Inject
	public VaultRoleGrantCommandHandler(CliSession session, UserService userService,
			VaultPermissionService permissionService, CliOutput output) {
		super(session, userService, output);
		this.permissionService = permissionService;
	}

	@Override
	@RequireAuthorization
	public void handle(@NotNull VaultRoleGrantCommand.Request request) {
		IScope scope = scope(request.principalType(), request.principalId());
		Role role = new Role(UUID.randomUUID().toString(), request.roleName(), scope,
				Permission.builder().read(request.read()).create(request.create()).edit(request.edit())
						.delete(request.delete()).manageAccess(request.manageAccess()).build());
		permissionService.assignRole(currentUserId(), request.vaultId(), role);
		output.info(CliTheme.success("Assigned role " + request.roleName() + " to " + request.principalType()
				+ " " + request.principalId() + " for vault " + request.vaultId()));
	}

	static IScope scope(@NotNull String type, @NotNull String id) {
		return switch (type.trim().toUpperCase(Locale.ROOT)) {
		case "USER" -> new UserScope(id);
		case "TEAM" -> new TeamScope(id);
		case "GROUP" -> new UserGroupScope(id);
		default -> throw new IllegalArgumentException("Principal type must be USER, TEAM, or GROUP.");
		};
	}
}
