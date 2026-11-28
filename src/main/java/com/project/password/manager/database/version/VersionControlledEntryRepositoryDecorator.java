package com.project.password.manager.database.version;

import java.util.List;

import com.project.password.manager.database.EntryDataRepository;
import com.project.password.manager.database.EntryStorageKey;
import com.project.password.manager.model.entry.EncryptedEntryRecord;

import jakarta.validation.constraints.NotNull;

public class VersionControlledEntryRepositoryDecorator extends
		VersionControlledRepositoryDecorator<EncryptedEntryRecord, EntryStorageKey> implements EntryDataRepository {

	@NotNull
	private final EntryDataRepository delegate;

	public VersionControlledEntryRepositoryDecorator(@NotNull EntryDataRepository delegate) {
		super(delegate, EncryptedEntryRecord.class);
		this.delegate = delegate;
	}

	@Override
	@NotNull
	public List<EncryptedEntryRecord> findByVaultId(@NotNull String vaultId) {
		return delegate.findByVaultId(vaultId);
	}
}
