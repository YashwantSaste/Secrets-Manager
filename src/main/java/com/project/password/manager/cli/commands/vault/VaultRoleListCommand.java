package com.project.password.manager.cli.commands.vault;

import com.project.password.manager.cli.commands.DelegatingCliCommand;
import com.project.password.manager.cli.handlers.vault.VaultRoleListCommandHandler;

import picocli.CommandLine.Command;
import picocli.CommandLine.Parameters;

@Command(name = "list", description = "Lists roles assigned to a vault.")
public class VaultRoleListCommand extends DelegatingCliCommand<VaultRoleListCommand.Request, VaultRoleListCommandHandler> {
	@Parameters(index = "0") private String vaultId;
	@Override protected Request buildRequest() { return new Request(vaultId); }
	public record Request(String vaultId) { }
}
