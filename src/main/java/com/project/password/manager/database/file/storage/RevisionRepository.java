package com.project.password.manager.database.file.storage;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

import com.project.password.manager.logging.ITransactionLogger;
import com.project.password.manager.model.database.file.storage.Revision;
import com.project.password.manager.workspace.IWorkspaceLocator;

import jakarta.validation.constraints.NotNull;

public class RevisionRepository extends FileStorageRepository<Revision, String> {

	public RevisionRepository(@NotNull IWorkspaceLocator workspaceLocator,
			@NotNull ITransactionLogger transactionLogger) {
		super(workspaceLocator, transactionLogger);
	}

	@Override
	protected File resolveEntityDirectoryInFileSystem(String id) {
		String[] parts = id.split("#");
		File workspace = getLocator().getWorkspaceRoot();
		if (parts.length == 3) {
			String simpleName = parts[0].substring(parts[0].lastIndexOf('.') + 1);
			return new File(workspace, simpleName + File.separator + parts[1] + File.separator + parts[2]);
		}
		return new File(workspace, id);
	}

	@Override
	protected Class<Revision> getEntityClass() {
		return Revision.class;
	}

	@Override
	protected String getEntityFileName() {
		return "revision.json";
	}

	@NotNull
	public List<Revision> getRevisionsByEntityId(@NotNull String entityClass, @NotNull String entityId) {
		String simpleName = entityClass.substring(entityClass.lastIndexOf('.') + 1);
		File entityDirectory = new File(getLocator().getWorkspaceRoot(), simpleName + File.separator + entityId);
		List<Revision> result = new ArrayList<>();
		if (!entityDirectory.exists() || !entityDirectory.isDirectory()) {
			return result;
		}

		File[] revisionDirectories = entityDirectory.listFiles(File::isDirectory);
		if (revisionDirectories != null) {
			for (File revisionDirectory : revisionDirectories) {
				File revisionFile = new File(revisionDirectory, getEntityFileName());
				if (revisionFile.exists()) {
					FileManager<Revision> manager = new FileManager<>(revisionFile, Revision.class);
					Revision revision = manager.readFromFile();
					if (revision != null) {
						result.add(revision);
					}
				}
			}
		}
		logRepositoryOperation("getRevisionsByEntityId", getEntityClass().getSimpleName(), null, "SUCCESS",
				"count=" + result.size());
		result.sort((r1, r2) -> r1.getTimeStamp().compareTo(r2.getTimeStamp()));
		return result;
	}
}
