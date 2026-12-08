package com.project.password.manager.cli.commands.group;

import com.project.password.manager.cli.runtime.CliTheme;

import picocli.CommandLine.Command;

@Command(name = "vault", description = "Manage group vaults.", subcommands = {
		GroupVaultCreateCommand.class, picocli.CommandLine.HelpCommand.class })
public class GroupVaultCommand implements Runnable {
	@Override public void run() {
		System.out.println(CliTheme.hintPanel("Group Vault Commands",
				CliTheme.key("create") + CliTheme.muted(" : ") + CliTheme.secondary("group vault create <groupId> <vaultName>")));
	}
}
