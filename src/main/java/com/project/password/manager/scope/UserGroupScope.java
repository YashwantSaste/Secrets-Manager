package com.project.password.manager.scope;

import org.jetbrains.annotations.NotNull;

import com.project.password.manager.model.IEntity;
import com.project.password.manager.model.IUserGroup;
import com.project.password.manager.service.EntityServiceFactory;
import com.project.password.manager.service.UserGroupService;

public class UserGroupScope extends AbstractScope {

	@NotNull
	private String userGroupId;

	public UserGroupScope() {
		this("");
	}

	public UserGroupScope(@NotNull String userGroupId) {
		super(userGroupId);
		this.userGroupId = userGroupId;
	}

	@Override
	@NotNull
	public IEntity getScopedEntity() {
		UserGroupService service = (UserGroupService) EntityServiceFactory.getService(IUserGroup.class);
		return service.getGroup(userGroupId);
	}

	@Override
	@NotNull
	public String getScopeId() {
		return userGroupId == null ? "" : userGroupId;
	}
}
