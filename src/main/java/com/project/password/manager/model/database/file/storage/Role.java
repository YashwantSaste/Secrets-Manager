package com.project.password.manager.model.database.file.storage;

import org.jetbrains.annotations.NotNull;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.project.password.manager.model.IRole;
import com.project.password.manager.model.IMetadata;
import com.project.password.manager.permission.management.Permission;
import com.project.password.manager.permission.management.IPermission;
import com.project.password.manager.scope.IScope;

@JsonIgnoreProperties(ignoreUnknown = true)
public class Role implements IRole, IFileStorableEntity {

	private String id;
	private String name;
	private IScope scope;
	@JsonDeserialize(as = Permission.class)
	private IPermission permission = Permission.builder().allFalse().build();
	private IMetadata metadata = new Metadata();

	public Role() {
		// For Jackson.
	}

	public Role(@NotNull String id, @NotNull String name, @NotNull IScope scope,
			@NotNull IPermission permission) {
		this.id = id;
		this.name = name;
		this.scope = scope;
		this.permission = permission;
	}

	@Override
	@NotNull
	public String getId() {
		return id == null ? "" : id;
	}

	@Override
	@NotNull
	public String getName() {
		return name == null ? "" : name;
	}

	@Override
	@NotNull
	public IScope getScope() {
		if (scope == null) {
			throw new IllegalStateException("Role scope has not been set");
		}
		return scope;
	}

	@Override
	@NotNull
	public IPermission getPermission() {
		if (permission == null) {
			permission = Permission.builder().allFalse().build();
		}
		return permission;
	}

	@Override
	@NotNull
	public IMetadata metadata() {
		if (metadata == null) {
			metadata = new Metadata();
		}
		return metadata;
	}

	@Override
	public void setId(@NotNull String id) {
		this.id = id;
	}

	public void setName(@NotNull String name) {
		this.name = name;
	}

	@Override
	public void setScope(@NotNull IScope scope) {
		this.scope = scope;
	}

	@Override
	public void setPermission(@NotNull IPermission permission) {
		this.permission = permission;
	}

	@Override
	public void setMetadata(@NotNull IMetadata metadata) {
		this.metadata = metadata;
	}

	@Override
	@NotNull
	public String getFileName() {
		return "role.json";
	}

	@Override
	@NotNull
	public Class<?> entityClassType() {
		return IRole.class;
	}
}
