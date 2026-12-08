package com.project.password.manager.cli.handlers.vault;

import java.util.StringJoiner;

import org.jetbrains.annotations.NotNull;

import com.google.inject.Inject;
import com.project.password.manager.cli.commands.vault.VaultRoleListCommand;
import com.project.password.manager.cli.handlers.AbstractAuthorizedCommandHandler;
import com.project.password.manager.cli.runtime.CliOutput;
import com.project.password.manager.cli.runtime.CliSession;
import com.project.password.manager.cli.runtime.CliTheme;
import com.project.password.manager.middleware.RequireAuthorization;
import com.project.password.manager.model.IRole;
import com.project.password.manager.permission.management.IPermission;
import com.project.password.manager.service.UserService;
import com.project.password.manager.service.VaultPermissionService;

public class VaultRoleListCommandHandler extends AbstractAuthorizedCommandHandler<VaultRoleListCommand.Request> {
	private final VaultPermissionService permissionService;

	@Inject
	public VaultRoleListCommandHandler(CliSession session, UserService userService,
			VaultPermissionService permissionService, CliOutput output) {
		super(session, userService, output);
		this.permissionService = permissionService;
	}

	@Override
	@RequireAuthorization
	public void handle(@NotNull VaultRoleListCommand.Request request) {
		var roles = permissionService.getRoles(currentUserId(), request.vaultId());
		if (roles.isEmpty()) {
			output.info(CliTheme.muted("No custom roles are assigned to vault " + request.vaultId() + "."));
			return;
		}
		for (IRole role : roles) {
			IPermission p = role.getPermission();
			StringJoiner rights = new StringJoiner(", ");
			if (p.canRead()) {
				rights.add("read");
			}
			if (p.canCreate()) {
				rights.add("create");
			}
			if (p.canEdit()) {
				rights.add("edit");
			}
			if (p.canDelete()) {
				rights.add("delete");
			}
			if (p.canManageAccess()) {
				rights.add("manage-access");
			}
			output.info(role.getName() + " [" + role.getId() + "] -> " + role.getScope().getClass().getSimpleName()
					+ " " + role.getScope().getScopeId() + " : " + rights);
		}
	}
}
