package com.project.password.manager.permission.management;

import org.jetbrains.annotations.NotNull;

import com.project.password.manager.model.IVault;

public interface IPermissionResolver {

	@NotNull
	IPermission resolvePermission(@NotNull String userId, @NotNull IVault vault);
}
