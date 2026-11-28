package com.project.password.manager.model.database.file.storage;

import java.time.LocalDateTime;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.project.password.manager.event.Action;
import com.project.password.manager.model.IMetadata;
import com.project.password.manager.model.IRevision;

import jakarta.validation.constraints.NotNull;

@JsonIgnoreProperties(ignoreUnknown = true)
public class Revision implements IRevision, IFileStorableEntity {

	private String id;
	private String entityId;
	private String entityClass;
	private Action action;
	private LocalDateTime timestamp;
	private String serializedEntityData;
	private IMetadata metadata = new Metadata();

	public Revision() {
		// for jackson
	}

	public Revision(String id, String entityId, String entityClass, Action action, LocalDateTime timestamp,
			String serializedEntityData) {
		this.id = id;
		this.entityId = entityId;
		this.entityClass = entityClass;
		this.action = action;
		this.timestamp = timestamp;
		this.serializedEntityData = serializedEntityData;
	}

	public String getEntityId() {
		return entityId;
	}

	@Override
	public void setEntityId(String entityId) {
		this.entityId = entityId;
	}

	public String getEntityClass() {
		return entityClass;
	}

	@Override
	public Action getAction() {
		return action;
	}

	public void setAction(Action action) {
		this.action = action;
	}

	public LocalDateTime getTimestamp() {
		return timestamp;
	}

	public void setTimestamp(LocalDateTime timestamp) {
		this.timestamp = timestamp;
	}

	@Override
	public String getSerializedEntityData() {
		return serializedEntityData;
	}

	public void setSerializedEntityData(String serializedEntityData) {
		this.serializedEntityData = serializedEntityData;
	}

	@Override
	@NotNull
	public Class<?> entityClassType() {
		return Revision.class;
	}

	@Override
	@NotNull
	public LocalDateTime getTimeStamp() {
		return timestamp;
	}

	@Override
	@NotNull
	public String getId() {
		return id;
	}

	@Override
	public void setId(String id) {
		this.id = id;
	}

	@Override
	@NotNull
	public String getFileName() {
		return "revision.json";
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
	public void setMetadata(@NotNull IMetadata metadata) {
		this.metadata = metadata != null ? metadata : new Metadata();
	}

	@Override
	public void setEntityClass(@NotNull String entityClass) {
		this.entityClass = entityClass;
	}

	@Override
	public void setTimeStamp(@NotNull LocalDateTime timeStamp) {
		this.timestamp = timeStamp;
	}
}
