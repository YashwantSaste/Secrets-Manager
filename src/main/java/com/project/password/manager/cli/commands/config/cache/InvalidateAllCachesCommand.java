package com.project.password.manager.cli.commands.config.cache;

import picocli.CommandLine.Command;

@Command(name = "clear-all", mixinStandardHelpOptions = true, description = "Invalidate all caches")
public class InvalidateAllCachesCommand {

	public static final class Request {
		
	}
}
