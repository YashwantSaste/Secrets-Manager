package com.project.password.manager.cli.handlers.cache;

import java.util.List;

import com.google.inject.Inject;
import com.project.password.manager.cli.commands.config.cache.GetAllCacheKeysCommand;
import com.project.password.manager.cli.commands.config.cache.GetAllCacheKeysCommand.Request;
import com.project.password.manager.cli.handlers.CommandHandler;
import com.project.password.manager.cli.runtime.CliOutput;
import com.project.password.manager.cli.runtime.CliTheme;
import com.project.password.manager.middleware.RequireAuthorization;
import com.project.password.manager.model.UserRole;
import com.project.password.manager.service.CacheService;

import jakarta.validation.constraints.NotNull;

public class GetAllCacheKeysCommandHandler implements CommandHandler<GetAllCacheKeysCommand.Request>{

	@NotNull
	private final CliOutput output;
	@NotNull
	private final CacheService cacheService;
	
	@Inject
	public GetAllCacheKeysCommandHandler(@NotNull CliOutput output, @NotNull CacheService cacheService) {
		this.output =output;
		this.cacheService =cacheService;
	}
	
	@Override
	@RequireAuthorization(roles = UserRole.ADMIN)
	public void handle(@NotNull Request request) {
		List<String> caches = cacheService.getAllCacheKeys();

		StringBuilder builder = new StringBuilder();
		builder.append(CliTheme.infoPanel("Configured Cache Properties: ",
				CliTheme.key("count") + CliTheme.muted(" : ")
				+ CliTheme.secondary(String.valueOf(caches.size()))));
		builder.append(System.lineSeparator()).append(System.lineSeparator());
		builder.append(CliTheme.title("Known Cache Keys")).append(System.lineSeparator()).append(CliTheme.line());
		for (String key : caches) {
			builder.append(System.lineSeparator())
			.append(CliTheme.secondary(key));
		}
		output.info(builder.toString());
	}

	
}
