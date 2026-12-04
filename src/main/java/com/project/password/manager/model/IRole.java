package com.project.password.manager.model;

import org.jetbrains.annotations.NotNull;

import com.project.password.manager.scope.IScope;

public interface IRole extends IEntity {

	@NotNull
	String DEFAULT_ADMIN_ROLE = "Admin";

	@NotNull
	String DEFAULT_USER_ROLE = "User";

	@NotNull
	IScope getScope();

	void setScope(@NotNull IScope scope);

}
