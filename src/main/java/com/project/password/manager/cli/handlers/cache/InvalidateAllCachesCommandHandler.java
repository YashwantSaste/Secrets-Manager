package com.project.password.manager.cli.handlers.cache;

import com.google.inject.Inject;
import com.project.password.manager.cli.commands.config.cache.InvalidateAllCachesCommand;
import com.project.password.manager.cli.handlers.CommandHandler;
import com.project.password.manager.cli.runtime.CliOutput;
import com.project.password.manager.cli.runtime.CliTheme;
import com.project.password.manager.middleware.RequireAuthorization;
import com.project.password.manager.model.UserRole;
import com.project.password.manager.service.CacheService;

import jakarta.validation.constraints.NotNull;

public class InvalidateAllCachesCommandHandler implements CommandHandler<InvalidateAllCachesCommand.Request> {

	@NotNull
	private final CliOutput output;
	@NotNull
	private final CacheService cacheService;
	
	@Inject
	public InvalidateAllCachesCommandHandler(@NotNull CliOutput output, @NotNull CacheService cacheService) {
		this.output = output;
		this.cacheService = cacheService;
	}
	
	@Override
	@RequireAuthorization(roles = UserRole.ADMIN)
	public void handle(@NotNull InvalidateAllCachesCommand.Request request) {
		cacheService.clearAll();
		output.info(CliTheme.success("All configured caches have been invalidated successfully."));
	}
}
