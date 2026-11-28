package com.project.password.manager.cli.commands.config.cache;

import picocli.CommandLine.Command;
import picocli.CommandLine.Option;

@Command(name = "clear", mixinStandardHelpOptions = true, description = "Invalidate a specific cache by key")
public class InvalidateCacheCommand {

	public static final class Request {
		@Option(names = {"--key"}, required = true, description = "The key of the cache to invalidate")
		private String cacheKey;

		public String getCacheKey() {
			return cacheKey;
		}
	}
}
