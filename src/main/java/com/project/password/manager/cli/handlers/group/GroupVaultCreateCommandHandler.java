package com.project.password.manager.cli.handlers.group;

import org.jetbrains.annotations.NotNull;

import com.google.inject.Inject;
import com.project.password.manager.cli.commands.group.GroupVaultCreateCommand;
import com.project.password.manager.cli.handlers.AbstractAuthorizedCommandHandler;
import com.project.password.manager.cli.runtime.CliOutput;
import com.project.password.manager.cli.runtime.CliSession;
import com.project.password.manager.cli.runtime.CliTheme;
import com.project.password.manager.middleware.RequireAuthorization;
import com.project.password.manager.service.UserService;
import com.project.password.manager.service.VaultService;

public class GroupVaultCreateCommandHandler extends AbstractAuthorizedCommandHandler<GroupVaultCreateCommand.Request> {
	private final VaultService vaultService;

	@Inject
	public GroupVaultCreateCommandHandler(CliSession session, UserService userService, VaultService vaultService,
			CliOutput output) {
		super(session, userService, output);
		this.vaultService = vaultService;
	}

	@Override
	@RequireAuthorization
	public void handle(@NotNull GroupVaultCreateCommand.Request request) {
		String vaultId = vaultService.createGroupVault(currentUserId(), request.groupId(), request.vaultName());
		output.info(CliTheme.success("Created group vault " + request.vaultName() + " (" + vaultId + ")"));
	}
}
