package com.project.password.manager.scope;

import org.jetbrains.annotations.NotNull;

import com.project.password.manager.guice.Platform;
import com.project.password.manager.model.IEntity;
import com.project.password.manager.model.IUser;
import com.project.password.manager.service.EntityServiceFactory;
import com.project.password.manager.user.management.IUserPool;

public abstract class AbstractScope implements IScope {

	@NotNull
	private String entityId;

	protected AbstractScope() {
		this("");
	}

	public AbstractScope(@NotNull String entityId) {
		this.entityId = entityId;
	}

	@Override
	@NotNull
	public String getScopeId() {
		return entityId == null ? "" : entityId;
	}

	@NotNull
	public IUser getCurrentUser() {
		return Platform.getPlatformContext().getInstance(IUserPool.class).getCurrentLoggedInUser();
	}

	@NotNull
	protected Object getEntityService(@NotNull Class<? extends IEntity> entityClass) {
		return EntityServiceFactory.getService(entityClass);
	}
}
