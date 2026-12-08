package com.project.password.manager.cli.handlers.vault;

import org.jetbrains.annotations.NotNull;

import com.google.inject.Inject;
import com.project.password.manager.cli.commands.vault.VaultRoleRevokeCommand;
import com.project.password.manager.cli.handlers.AbstractAuthorizedCommandHandler;
import com.project.password.manager.cli.runtime.CliOutput;
import com.project.password.manager.cli.runtime.CliSession;
import com.project.password.manager.cli.runtime.CliTheme;
import com.project.password.manager.middleware.RequireAuthorization;
import com.project.password.manager.service.UserService;
import com.project.password.manager.service.VaultPermissionService;

public class VaultRoleRevokeCommandHandler extends AbstractAuthorizedCommandHandler<VaultRoleRevokeCommand.Request> {
	private final VaultPermissionService permissionService;

	@Inject
	public VaultRoleRevokeCommandHandler(CliSession session, UserService userService,
			VaultPermissionService permissionService, CliOutput output) {
		super(session, userService, output);
		this.permissionService = permissionService;
	}

	@Override
	@RequireAuthorization
	public void handle(@NotNull VaultRoleRevokeCommand.Request request) {
		boolean removed = permissionService.revokeRole(currentUserId(), request.vaultId(), request.roleId());
		output.info(removed ? CliTheme.success("Removed role " + request.roleId() + " from vault " + request.vaultId())
				: CliTheme.muted("No role was assigned to that principal for the vault."));
	}
}
