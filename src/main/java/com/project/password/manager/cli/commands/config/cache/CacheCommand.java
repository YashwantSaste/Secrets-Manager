package com.project.password.manager.cli.commands.config.cache;

import picocli.CommandLine.Command;

@Command(name = "cache", mixinStandardHelpOptions = true, description = "Inspect and invalidate configured caches.", 
subcommands = {
		GetAllCacheKeysCommand.class,
		InvalidateCacheCommand.class,
		InvalidateAllCachesCommand.class,
		picocli.CommandLine.HelpCommand.class })
public class CacheCommand {

}
