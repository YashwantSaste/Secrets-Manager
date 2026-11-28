package com.project.password.manager.model;

import java.time.LocalDateTime;

import com.project.password.manager.event.Action;

import jakarta.validation.constraints.NotNull;

public interface IRevision extends HasMetadata {

	@NotNull
	String getId();

	@NotNull
	String getEntityId();

	@NotNull
	String getEntityClass();

	@NotNull
	Action getAction();

	@NotNull
	LocalDateTime getTimeStamp();

	@NotNull
	String getSerializedEntityData();

	void setId(@NotNull String id);

	void setEntityId(@NotNull String entityId);

	void setEntityClass(@NotNull String entityClass);

	void setAction(@NotNull Action action);

	void setTimeStamp(@NotNull LocalDateTime timeStamp);

	void setSerializedEntityData(@NotNull String serializedEntityData);
}
