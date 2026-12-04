package com.project.password.manager.scope;

import org.jetbrains.annotations.NotNull;

import com.project.password.manager.model.IEntity;
import com.project.password.manager.service.EntityServiceFactory;

public abstract class AbstractScope implements IScope {

	@NotNull
	private String entityId;

	public AbstractScope(@NotNull String entityId) {
		this.entityId = entityId;
	}

	@NotNull
	protected Object getEntityService(@NotNull Class<? extends IEntity> entityClass) {
		return EntityServiceFactory.getService(entityClass);
	}
}
