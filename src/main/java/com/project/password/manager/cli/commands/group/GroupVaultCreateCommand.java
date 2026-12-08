package com.project.password.manager.cli.commands.group;

import jakarta.validation.constraints.NotNull;

import com.project.password.manager.cli.commands.DelegatingCliCommand;
import com.project.password.manager.cli.handlers.group.GroupVaultCreateCommandHandler;

import picocli.CommandLine.Command;
import picocli.CommandLine.Parameters;

@Command(name = "create", description = "Creates a vault shared with a user group.")
public class GroupVaultCreateCommand extends DelegatingCliCommand<GroupVaultCreateCommand.Request, GroupVaultCreateCommandHandler> {
	@Parameters(index = "0") private String groupId;
	@Parameters(index = "1") private String vaultName;
	@Override protected Request buildRequest() { return new Request(groupId, vaultName); }
	public record Request(@NotNull String groupId, @NotNull String vaultName) { }
}
