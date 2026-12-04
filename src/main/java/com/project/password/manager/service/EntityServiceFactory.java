package com.project.password.manager.service;

import java.util.Set;

import org.jetbrains.annotations.NotNull;

import com.project.password.manager.exceptions.ApplicationErrorException;
import com.project.password.manager.guice.Platform;
import com.project.password.manager.model.IEntity;
import com.project.password.manager.model.ITeam;
import com.project.password.manager.model.IUser;
import com.project.password.manager.model.IUserGroup;
import com.project.password.manager.model.IVault;

public class EntityServiceFactory {

	@NotNull
	private final Set<Class<? extends IEntity>> entityClasses = Set.of(IUser.class, IVault.class, ITeam.class,
			IUserGroup.class);

	@NotNull
	public static Object getService(@NotNull Class<? extends IEntity> forClass) {
		if (forClass == IUser.class) {
			return getInstanceOfService(UserService.class);
		}
		if (forClass == ITeam.class) {
			return getInstanceOfService(TeamService.class);
		}
		if (forClass == IVault.class) {
			return getInstanceOfService(VaultService.class);
		}
		if (forClass == IUserGroup.class) {
			return getInstanceOfService(UserGroupService.class);
		}
		throw new ApplicationErrorException("No service registered for this entity class: " + forClass);
	}

	@NotNull
	private static Object getInstanceOfService(@NotNull Class<?> serviceClass) {
		return Platform.getPlatformContext().getInstance(serviceClass);
	}
}
