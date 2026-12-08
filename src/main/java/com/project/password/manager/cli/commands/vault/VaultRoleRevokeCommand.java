package com.project.password.manager.cli.commands.vault;

import com.project.password.manager.cli.commands.DelegatingCliCommand;
import com.project.password.manager.cli.handlers.vault.VaultRoleRevokeCommandHandler;

import picocli.CommandLine.Command;
import picocli.CommandLine.Parameters;

@Command(name = "revoke", description = "Removes a role assignment from a vault by role id.")
public class VaultRoleRevokeCommand extends DelegatingCliCommand<VaultRoleRevokeCommand.Request, VaultRoleRevokeCommandHandler> {
	@Parameters(index = "0") private String vaultId;
	@Parameters(index = "1") private String roleId;
	@Override protected Request buildRequest() { return new Request(vaultId, roleId); }
	public record Request(String vaultId, String roleId) { }
}
