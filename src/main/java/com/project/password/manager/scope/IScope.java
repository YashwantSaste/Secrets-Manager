package com.project.password.manager.scope;

import org.jetbrains.annotations.NotNull;

import com.project.password.manager.model.IEntity;
import com.project.password.manager.model.IUser;
import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import com.fasterxml.jackson.annotation.JsonIgnore;

@JsonTypeInfo(use = JsonTypeInfo.Id.NAME, property = "scopeType")
@JsonSubTypes({
	@JsonSubTypes.Type(value = UserScope.class, name = "USER"),
	@JsonSubTypes.Type(value = TeamScope.class, name = "TEAM"),
	@JsonSubTypes.Type(value = UserGroupScope.class, name = "GROUP")
})
public interface IScope {

	@NotNull
	@JsonIgnore
	IEntity getScopedEntity();

	@NotNull
	@JsonIgnore
	IUser getCurrentUser();

	@NotNull
	String getScopeId();

}
