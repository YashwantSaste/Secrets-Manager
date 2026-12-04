package com.project.password.manager.scope;

import org.jetbrains.annotations.NotNull;

import com.project.password.manager.model.IEntity;
import com.project.password.manager.model.ITeam;
import com.project.password.manager.service.EntityServiceFactory;
import com.project.password.manager.service.UserGroupService;

public class UserGroupScope extends AbstractScope {

	@NotNull
	private final String userGroupId;

	public UserGroupScope(@NotNull String userGroupId) {
		super(userGroupId);
		this.userGroupId = userGroupId;
	}

	@Override
	@NotNull
	public IEntity getScopedEntity() {
		UserGroupService service = (UserGroupService) EntityServiceFactory.getService(ITeam.class);
		return service.getGroup(userGroupId);
	}
}
