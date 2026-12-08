package com.project.password.manager.permission.management;

import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.project.password.manager.model.IRole;
import com.project.password.manager.model.database.file.storage.IFileStorableEntity;
import com.project.password.manager.model.database.file.storage.Role;

@JsonIgnoreProperties(ignoreUnknown = true)
public class VaultPermissions implements IFileStorableEntity {

	private String id;
	@JsonDeserialize(contentAs = Role.class)
	private List<IRole> roles = new ArrayList<>();

	public VaultPermissions() {

	}

	public VaultPermissions(String vaultId) {
		this.id = vaultId;
	}

	@Override
	public String getId() {
		return id == null ? "" : id;
	}

	public void setId(String id) {
		this.id = id;
	}

	@Override
	public String getFileName() {
		return "permissions.json";
	}

	public List<IRole> getRoles() {
		if (roles == null) {
			roles = new ArrayList<>();
		}
		return roles;
	}

	public void setRoles(List<IRole> roles) {
		this.roles = roles == null ? new ArrayList<>() : new ArrayList<>(roles);
	}

	@Override
	public Class<?> entityClassType() {
		return VaultPermissions.class;
	}
}
