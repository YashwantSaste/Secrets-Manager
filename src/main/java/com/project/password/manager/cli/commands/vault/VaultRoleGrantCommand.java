package com.project.password.manager.cli.commands.vault;

import jakarta.validation.constraints.NotNull;

import com.project.password.manager.cli.commands.DelegatingCliCommand;
import com.project.password.manager.cli.handlers.vault.VaultRoleGrantCommandHandler;

import picocli.CommandLine.Command;
import picocli.CommandLine.Option;
import picocli.CommandLine.Parameters;

@Command(name = "grant", description = "Assign a custom role and rights to a user, team, or group.")
public class VaultRoleGrantCommand extends DelegatingCliCommand<VaultRoleGrantCommand.Request, VaultRoleGrantCommandHandler> {
	@Parameters(index = "0") private String vaultId;
	@Parameters(index = "1") private String principalType;
	@Parameters(index = "2") private String principalId;
	@Parameters(index = "3") private String roleName;
	@Option(names = "--read") private boolean read;
	@Option(names = "--create") private boolean create;
	@Option(names = "--edit") private boolean edit;
	@Option(names = "--delete") private boolean delete;
	@Option(names = "--manage-access") private boolean manageAccess;

	@Override protected Request buildRequest() {
		return new Request(vaultId, principalType, principalId, roleName, read, create, edit, delete, manageAccess);
	}

	public record Request(String vaultId, String principalType, String principalId, String roleName,
		boolean read, boolean create, boolean edit, boolean delete, boolean manageAccess) { }
}
