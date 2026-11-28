package com.project.password.manager.guice;

import org.jetbrains.annotations.NotNull;

import com.google.inject.Guice;
import com.google.inject.Injector;
import com.project.password.manager.configuration.IApplicationConfiguration.ApplicationEnvironment;
import com.project.password.manager.configuration.application.Configuration;

public class GuicePlatform {

	private GuicePlatform() {
	}

	private static final class HOLDER {
		private static final Injector INJECTOR = Guice
				.createInjector(moduleFor(Configuration.getInstance().applicationConfiguration().environment()));
	}

	@NotNull
	public static Injector getInjector() {
		return HOLDER.INJECTOR;
	}

	@NotNull
	public static <T> T getInstance(@NotNull Class<T> type) {
		return getInjector().getInstance(type);
	}

	public static void injectMembers(@NotNull Object object) {
		getInjector().injectMembers(object);
	}

	@NotNull
	private static GuiceModule moduleFor(@NotNull ApplicationEnvironment environment) {
		return switch (environment) {
		case DEV -> new DevGuiceModule();
		case TEST -> new TestGuiceModule();
		case PROD -> new ProdGuiceModule();
		};
	}

	@NotNull
	private static Injector injector() {
		return HOLDER.INJECTOR;
	}

}
