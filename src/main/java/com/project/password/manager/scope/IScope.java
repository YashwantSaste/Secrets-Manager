package com.project.password.manager.scope;

import org.jetbrains.annotations.NotNull;

import com.project.password.manager.model.IEntity;

public interface IScope {

	@NotNull
	IEntity getScopedEntity();

}
