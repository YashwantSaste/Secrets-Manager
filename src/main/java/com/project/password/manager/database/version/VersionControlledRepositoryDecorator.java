package com.project.password.manager.database.version;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

import org.jetbrains.annotations.Nullable;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.project.password.manager.configuration.application.Configuration;
import com.project.password.manager.database.DataRepository;
import com.project.password.manager.database.DataRepositoryFactory;
import com.project.password.manager.guice.Platform;
import com.project.password.manager.guice.PlatformWorkspace;
import com.project.password.manager.model.Action;
import com.project.password.manager.model.IEntity;
import com.project.password.manager.model.IRevision;
import com.project.password.manager.util.Logger;
import com.project.password.manager.util.ModelObjectMapperFactory;

import jakarta.validation.constraints.NotNull;

public class VersionControlledRepositoryDecorator<T extends IEntity, Id> implements DataRepository<T, Id> {

	private static final Logger log = Logger.getLogger(VersionControlledRepositoryDecorator.class);

	private final DataRepository<T, Id> delegate;
	@NotNull
	private final DataRepository<IRevision, String> revisionStorage;
	@NotNull
	@NotNull
	private final ObjectMapper objectMapper;
	@NotNull
	private final Class<T> entityClass;

	public VersionControlledRepositoryDecorator(@NotNull DataRepository<T, Id> delegate,
			@NotNull Class<T> entityClass) {
		this.delegate = delegate;
		this.revisionStorage = new DataRepositoryFactory(Configuration.getInstance(),
				PlatformWorkspace.getWorkspaceContext().getLocator()).getRepository(IRevision.class, String.class);
		this.entityClass = entityClass;
		this.objectMapper = ModelObjectMapperFactory.create();
	}

	@Override
	public void save(@NotNull T entity) {
		delegate.save(entity);
		recordRevision(entity, Action.CREATE);
	}

	@Override
	@Nullable
	public T findById(@NotNull Id id) {
		return delegate.findById(id);
	}

	@Override
	@NotNull
	public List<T> findAll() {
		return delegate.findAll();
	}

	@Override
	public void delete(@NotNull Id id) {
		T existing = delegate.findById(id);
		delegate.delete(id);
		if (existing != null) {
			recordRevision(existing, Action.DELETE);
		}
	}

	@Override
	public void update(@NotNull Id id, @NotNull T entity) {
		delegate.update(id, entity);
		recordRevision(entity, Action.UPDATE);
	}

	private void recordRevision(@NotNull T entity, @NotNull Action action) {
		try {
			String entityId = entity.getId();
			String serializedData = objectMapper.writeValueAsString(entity);
			IRevision revision = Platform.getPlatformContext().getRevision();
			revision.setId(entityClass + "#" + entityId + "#" + UUID.randomUUID().toString());
			revision.setEntityId(entityId);
			revision.setEntityClass(entityClass.getName());
			revision.setAction(action);
			revision.setTimeStamp(LocalDateTime.now());
			revision.setSerializedEntityData(serializedData);
			revisionStorage.save(revision);
		} catch (Exception e) {
			log.error("Failed to serialize entity for version control: " + e.getMessage(), e);
		}
	}
}
