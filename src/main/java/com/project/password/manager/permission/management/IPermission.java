package com.project.password.manager.permission.management;

import org.jetbrains.annotations.NotNull;

public interface IPermission {

	@NotNull
	default IPermission createForApplicationAdmin() {
		return Permission.builder().allTrue().build();
	}

	@NotNull
	default IPermission createForApplicationNewUser() {
		return Permission.builder().allFalse().build();
	}

	boolean canRead();

	boolean canCreate();

	boolean canEdit();

	boolean canDelete();

	boolean canManageAccess();

	void setRead(boolean canRead);

	void setCreate(boolean canCreate);

	void setEdit(boolean canEdit);

	void setDelete(boolean delete);

	void setManageAccess(boolean manageAccess);

}
