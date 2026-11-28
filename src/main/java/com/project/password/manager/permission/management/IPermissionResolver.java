package com.project.password.manager.permission.management;

import com.project.password.manager.model.scope.IScope;
import com.project.password.manager.permission.IPermission;

import jakarta.validation.constraints.NotNull;

public interface IPermissionResolver {

	@NotNull
	IScope getScope();

	@NotNull
	IPermission getPermissionForScope(@NotNull IScope scope);

	@NotNull
	IPermissionResolver getPermissionResolverForScope(@NotNull IScope scope);
}
