package com.project.password.manager;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import org.jetbrains.annotations.NotNull;

import com.project.password.manager.configuration.application.Configuration;
import com.project.password.manager.database.file.storage.UserRepository;
import com.project.password.manager.logging.ITransactionLogger;
import com.project.password.manager.logging.WorkspaceTransactionLogger;
import com.project.password.manager.model.IUser;
import com.project.password.manager.model.Status;
import com.project.password.manager.model.UserRole;
import com.project.password.manager.model.database.file.storage.Metadata;
import com.project.password.manager.model.database.file.storage.User;
import com.project.password.manager.workspace.IWorkspace;
import com.project.password.manager.workspace.IWorkspaceLocator;

import junit.framework.TestCase;

public class MetadataListenerTest extends TestCase {

	public void testRepositorySaveInitializesMissingMetadataFields() throws IOException {
		Path workspace = Files.createTempDirectory("metadata-listener-save");

		try {
			IWorkspaceLocator locator = createWorkspaceLocator(workspace.toFile());
			ITransactionLogger logger = createTransactionLogger(workspace.toFile());

			UserRepository repository = new UserRepository(locator, logger);

			User user = new User("user-1", "alice", "verifier", "salt", "vault-1", new ArrayList<>(),
					List.of(UserRole.USER), new Metadata());

			repository.save(user);

			IUser persistedUser = repository.findById("user-1");

			assertNotNull(persistedUser);
			assertNotNull(persistedUser.metadata().createdAt());
			assertNotNull(persistedUser.metadata().lastAccessedAt());
			assertNull(persistedUser.metadata().updatedAt());
			assertFalse(persistedUser.metadata().version().isBlank());
			assertEquals(Status.ACTIVE, persistedUser.metadata().status());

		} finally {
			deleteRecursively(workspace);
		}
	}

	public void testRepositoryUpdateRefreshesUpdatedAt() throws IOException {
		Path workspace = Files.createTempDirectory("metadata-listener-update");

		try {
			IWorkspaceLocator locator = createWorkspaceLocator(workspace.toFile());
			ITransactionLogger logger = createTransactionLogger(workspace.toFile());

			UserRepository repository = new UserRepository(locator, logger);

			User user = new User("user-1", "alice", "verifier", "salt", "vault-1", new ArrayList<>(),
					List.of(UserRole.USER), new Metadata());

			LocalDateTime originalUpdatedAt = LocalDateTime.of(2026, 4, 27, 12, 1, 0);

			user.metadata().setCreatedAt(LocalDateTime.of(2026, 4, 27, 12, 0, 0));
			user.metadata().setUpdatedAt(originalUpdatedAt);
			user.metadata().setLastAccessedAt(LocalDateTime.of(2026, 4, 27, 12, 0, 0));
			user.metadata().setVersion("1.0");
			user.metadata().setStatus(Status.ACTIVE);

			repository.save(user);
			LocalDateTime createdAtAfterSave = user.metadata().createdAt();

			user.setName("alice-updated");
			repository.update(user.getId(), user);

			IUser persistedUser = repository.findById("user-1");

			assertNotNull(persistedUser);
			assertEquals("alice-updated", persistedUser.getName());
			assertEquals(createdAtAfterSave, persistedUser.metadata().createdAt());
			assertTrue(persistedUser.metadata().updatedAt().isAfter(originalUpdatedAt));
			assertEquals(Status.ACTIVE, persistedUser.metadata().status());

		} finally {
			deleteRecursively(workspace);
		}
	}

	@NotNull
	private IWorkspaceLocator createWorkspaceLocator(@NotNull File workspaceRoot) {
		return new IWorkspaceLocator() {

			@Override
			@NotNull
			public File getWorkspaceRoot() {
				return workspaceRoot;
			}

			@Override
			@NotNull
			public File getUserWorkspaceLocation() {
				return new File(workspaceRoot, USERS_WORKSPACE_FOLDER);
			}

			@Override
			@NotNull
			public File getVaultWorkspaceLocation() {
				return new File(workspaceRoot, VAULTS_WORKSPACE_FOLDER);
			}

			@Override
			@NotNull
			public File getEntriesWorkspaceLocation() {
				return new File(workspaceRoot, ENTRIES_WORKSPACE_FOLDER);
			}

			@Override
			@NotNull
			public File getLogsWorkspaceLocation() {
				return new File(workspaceRoot, LOGS_WORKSPACE_FOLDER);
			}

			@Override
			@NotNull
			public File getRevisionsWorkspaceLocation() {
				return new File(workspaceRoot, REVISIONS_WORKSPACE_FOLDER);
			}

			@Override
			@NotNull
			public File getUserGroupsWorkspaceLocation() {
				return new File(workspaceRoot, USER_GROUPS_WORKSPACE_FOLDER);
			}

			@Override
			@NotNull
			public File getTeamsWorkspaceLocation() {
				return new File(workspaceRoot, TEAMS_WORKSPACE_FOLDER);
			}

			@Override
			@NotNull
			public File getLocationOfFolder(String folderName) {
				return new File(workspaceRoot, folderName);
			}

			@Override
			@NotNull
			public File getLocationOfFolderIfExists(String folderName) throws FileNotFoundException {
				File folder = getLocationOfFolder(folderName);
				if (!folder.exists()) {
					throw new FileNotFoundException(folder.getAbsolutePath());
				}
				return folder;
			}

			@Override
			@NotNull
			public IWorkspace getWorkspace() {
				throw new UnsupportedOperationException();
			}
		};
	}

	@NotNull
	private ITransactionLogger createTransactionLogger(@NotNull File workspaceRoot) {
		return new WorkspaceTransactionLogger(Configuration.getInstance().applicationConfiguration(), workspaceRoot);
	}

	private void deleteRecursively(@NotNull Path path) throws IOException {
		if (!Files.exists(path)) {
			return;
		}
		try (var paths = Files.walk(path)) {
			for (Path currentPath : paths.sorted((left, right) -> right.compareTo(left)).toList()) {
				Files.deleteIfExists(currentPath);
			}
		}
	}
}
