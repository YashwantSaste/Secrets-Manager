package com.project.password.manager.cli.commands.config.cache;

import picocli.CommandLine.Command;

@Command(name = "get", mixinStandardHelpOptions = true, description = "Gets all the keys of the configured caches")
public class GetAllCacheKeysCommand {

	
	public static final class Request{
		
	}
}
