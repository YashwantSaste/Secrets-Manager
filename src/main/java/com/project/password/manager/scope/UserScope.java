package com.project.password.manager.scope;

import org.jetbrains.annotations.NotNull;

import com.project.password.manager.model.IEntity;
import com.project.password.manager.model.IUser;
import com.project.password.manager.service.EntityServiceFactory;
import com.project.password.manager.service.UserService;

public class UserScope extends AbstractScope {

	@NotNull
	private String userId;

	public UserScope() {
		this("");
	}

	public UserScope(@NotNull String userId) {
		super(userId);
	}

	@Override
	@NotNull
	public IEntity getScopedEntity() {
		UserService service = (UserService) EntityServiceFactory.getService(IUser.class);
		return service.getUser(userId);
	}

	@Override
	@NotNull
	public String getScopeId() {
		return userId == null ? "" : userId;
	}
}
