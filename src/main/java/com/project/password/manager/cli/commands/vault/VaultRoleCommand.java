package com.project.password.manager.cli.commands.vault;

import com.project.password.manager.cli.runtime.CliTheme;

import picocli.CommandLine.Command;

@Command(name = "role", description = "Manage roles assigned to vaults.", subcommands = {
		VaultRoleGrantCommand.class, VaultRoleListCommand.class, VaultRoleRevokeCommand.class,
		picocli.CommandLine.HelpCommand.class })
public class VaultRoleCommand implements Runnable {
	@Override
	public void run() {
		System.out.println(CliTheme.hintPanel("Vault Role Commands",
				CliTheme.key("grant") + CliTheme.muted(" : ") + CliTheme.secondary("vault role grant <vaultId> <USER|TEAM|GROUP> <principalId> <roleName> [rights]"),
				CliTheme.key("list") + CliTheme.muted(" : ") + CliTheme.secondary("vault role list <vaultId>"),
				CliTheme.key("revoke") + CliTheme.muted(" : ") + CliTheme.secondary("vault role revoke <vaultId> <roleId>")));
	}
}
