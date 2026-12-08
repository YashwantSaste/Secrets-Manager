package com.project.password.manager.permission.management;

public class Permission implements IPermission {

	private boolean canRead;
	private boolean canCreate;
	private boolean canEdit;
	private boolean canDelete;
	private boolean canManageAccess;

	public Permission() {
		this(false, false, false, false);
	}

	public Permission(boolean read, boolean create, boolean edit, boolean delete) {
		this(read, create, edit, delete, false);
	}

	public Permission(boolean read, boolean create, boolean edit, boolean delete, boolean manageAccess) {
		this.canRead = read;
		this.canCreate = create;
		this.canEdit = edit;
		this.canDelete = delete;
		this.canManageAccess = manageAccess;
	}

	public static Builder builder() {
		return new Builder();
	}

	public static final class Builder {
		private boolean read;
		private boolean create;
		private boolean edit;
		private boolean delete;
		private boolean manageAccess;

		public Builder read(boolean enabled) {
			read = enabled;
			return this;
		}

		public Builder create(boolean enabled) {
			create = enabled;
			return this;
		}

		public Builder edit(boolean enabled) {
			edit = enabled;
			return this;
		}

		public Builder delete(boolean enabled) {
			delete = enabled;
			return this;
		}

		public Builder manageAccess(boolean enabled) {
			manageAccess = enabled;
			return this;
		}

		public Builder allTrue() {
			read = create = edit = delete = manageAccess = true;
			return this;
		}

		public Builder allFalse() {
			read = create = edit = delete = manageAccess = false;
			return this;
		}

		public Permission build() {
			return new Permission(read, create, edit, delete, manageAccess);
		}
	}

	@Override
	public boolean canRead() {
		return canRead;
	}

	@Override
	public boolean canCreate() {
		return canCreate;
	}

	@Override
	public boolean canEdit() {
		return canEdit;
	}

	@Override
	public boolean canDelete() {
		return canDelete;
	}

	@Override
	public boolean canManageAccess() {
		return canManageAccess;
	}

	@Override
	public void setRead(boolean canRead) {
		this.canRead = canRead;
	}

	@Override
	public void setCreate(boolean canCreate) {
		this.canCreate = canCreate;
	}

	@Override
	public void setEdit(boolean canEdit) {
		this.canEdit = canEdit;
	}

	@Override
	public void setDelete(boolean delete) {
		this.canDelete = delete;
	}

	@Override
	public void setManageAccess(boolean manageAccess) {
		this.canManageAccess = manageAccess;
	}

}
