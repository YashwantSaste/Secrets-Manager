package com.project.password.manager.cli.handlers.cache;

import com.google.inject.Inject;
import com.project.password.manager.cli.commands.config.cache.InvalidateCacheCommand;
import com.project.password.manager.cli.handlers.CommandHandler;
import com.project.password.manager.cli.runtime.CliOutput;
import com.project.password.manager.cli.runtime.CliTheme;
import com.project.password.manager.middleware.RequireAuthorization;
import com.project.password.manager.model.UserRole;
import com.project.password.manager.service.CacheService;

import jakarta.validation.constraints.NotNull;

public class InvalidateCacheCommandHandler implements CommandHandler<InvalidateCacheCommand.Request> {

	@NotNull
	private final CliOutput output;
	@NotNull
	private final CacheService cacheService;
	
	@Inject
	public InvalidateCacheCommandHandler(@NotNull CliOutput output, @NotNull CacheService cacheService) {
		this.output = output;
		this.cacheService = cacheService;
	}
	
	@Override
	@RequireAuthorization(roles = UserRole.ADMIN)
	public void handle(@NotNull InvalidateCacheCommand.Request request) {
		String key = request.getCacheKey();
		cacheService.clearCache(key);
		
		output.info(CliTheme.success("Cache '") + CliTheme.secondary(key) + CliTheme.success("' has been invalidated successfully."));
	}
}
