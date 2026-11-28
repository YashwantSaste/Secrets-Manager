package com.project.password.manager.permission.management;

import com.project.password.manager.model.IUser;
import com.project.password.manager.model.scope.IScope;
import com.project.password.manager.model.scope.ScopeType;
import com.project.password.manager.model.scope.UserScope;
import com.project.password.manager.permission.IPermission;

import jakarta.validation.constraints.NotNull;

public class UserScopePermisisonResolver implements IPermissionResolver {

	@NotNull
	private final IScope scope;

	public UserScopePermisisonResolver() {
		if (getScopedUser() == null) {
			throw new IllegalAccessError("No current logged in user found");
		}
		this.scope = new UserScope();
	}

	public UserScopePermisisonResolver(@NotNull IScope scope) {
		if (scope.getType() != ScopeType.USER) {
			throw new IllegalArgumentException("Given scope is not type of " + ScopeType.USER.toString());
		}
		this.scope = scope;
	}

	@Override
	@NotNull
	public IScope getScope() {
		return scope;
	}

	@Override
	@NotNull
	public IPermission getPermissionForScope(@NotNull IScope scope) {
		return getScopedUser().getCustomRoles().getFirst().permission();
	}

	@Override
	public @NotNull IPermissionResolver getPermissionResolverForScope(@NotNull IScope scope) {
		// TODO Auto-generated method stub
		return null;
	}

	private IUser getScopedUser() {
		return (IUser) scope.getScopedEntity();
	}
}
