package com.project.password.manager.model;

import org.jetbrains.annotations.NotNull;

import com.project.password.manager.permission.management.IPermission;
import com.project.password.manager.scope.IScope;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.project.password.manager.permission.management.Permission;

public interface IRole extends HasMetadata {

	@NotNull
	String DEFAULT_ADMIN_ROLE = "Admin";

	@NotNull
	String DEFAULT_USER_ROLE = "User";

	@Override
	@NotNull
	default Class<?> entityClassType() {
		return IRole.class;
	}

	@NotNull
	String getName();

	void setId(@NotNull String id);

	void setName(@NotNull String name);

	@NotNull
	IScope getScope();

	void setScope(@NotNull IScope scope);

	@NotNull
	@JsonDeserialize(as = Permission.class)
	IPermission getPermission();

	void setPermission(@NotNull IPermission permission);

}
