package com.project.password.manager.guice;

import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;

import org.jetbrains.annotations.Nullable;

import com.google.inject.AbstractModule;
import com.google.inject.Provides;
import com.google.inject.Singleton;
import com.google.inject.matcher.Matcher;
import com.google.inject.matcher.Matchers;
import com.project.password.manager.argon.Argon2Encoder;
import com.project.password.manager.auth.session.CliApplicationSession;
import com.project.password.manager.auth.session.ISession;
import com.project.password.manager.auth.token.JwtSessionTokenStrategy;
import com.project.password.manager.auth.token.OAuth2SessionTokenStrategy;
import com.project.password.manager.auth.token.SessionTokenStrategy;
import com.project.password.manager.auth.token.SessionTokenStrategyRegistry;
import com.project.password.manager.cli.commands.auth.LoginCommand;
import com.project.password.manager.cli.commands.auth.LogoutCommand;
import com.project.password.manager.cli.commands.auth.OAuth2LoginCommand;
import com.project.password.manager.cli.commands.auth.PingCommand;
import com.project.password.manager.cli.commands.auth.SignupCommand;
import com.project.password.manager.cli.commands.auth.WhoAmICommand;
import com.project.password.manager.cli.commands.config.ConfigGetCommand;
import com.project.password.manager.cli.commands.config.ConfigListCommand;
import com.project.password.manager.cli.commands.config.ConfigSetCommand;
import com.project.password.manager.cli.commands.entry.EntryCreateCommand;
import com.project.password.manager.cli.commands.entry.EntryDeleteCommand;
import com.project.password.manager.cli.commands.entry.EntryGetCommand;
import com.project.password.manager.cli.commands.entry.EntryListCommand;
import com.project.password.manager.cli.commands.entry.EntrySearchCommand;
import com.project.password.manager.cli.commands.entry.EntryUpdateCommand;
import com.project.password.manager.cli.commands.group.GroupVaultCreateCommand;
import com.project.password.manager.cli.commands.group.UserGroupAddUserCommand;
import com.project.password.manager.cli.commands.group.UserGroupCreateCommand;
import com.project.password.manager.cli.commands.group.UserGroupGetCommand;
import com.project.password.manager.cli.commands.group.UserGroupListCommand;
import com.project.password.manager.cli.commands.group.UserGroupRemoveUserCommand;
import com.project.password.manager.cli.commands.team.CreateTeamCommand;
import com.project.password.manager.cli.commands.team.GetTeamCommand;
import com.project.password.manager.cli.commands.team.ListTeamCommand;
import com.project.password.manager.cli.commands.team.TeamVaultCreateCommand;
import com.project.password.manager.cli.commands.team.TeamVaultListCommand;
import com.project.password.manager.cli.commands.theme.ThemeListCommand;
import com.project.password.manager.cli.commands.theme.ThemePreviewCommand;
import com.project.password.manager.cli.commands.theme.ThemeSetCommand;
import com.project.password.manager.cli.commands.user.UserRoleGrantCommand;
import com.project.password.manager.cli.commands.user.UserRoleListCommand;
import com.project.password.manager.cli.commands.user.UserRoleRevokeCommand;
import com.project.password.manager.cli.commands.vault.VaultCreateCommand;
import com.project.password.manager.cli.commands.vault.VaultDefaultCommand;
import com.project.password.manager.cli.commands.vault.VaultListCommand;
import com.project.password.manager.cli.commands.vault.VaultRoleGrantCommand;
import com.project.password.manager.cli.commands.vault.VaultRoleListCommand;
import com.project.password.manager.cli.commands.vault.VaultRoleRevokeCommand;
import com.project.password.manager.cli.handlers.auth.LoginCommandHandler;
import com.project.password.manager.cli.handlers.auth.LogoutCommandHandler;
import com.project.password.manager.cli.handlers.auth.OAuth2LoginCommandHandler;
import com.project.password.manager.cli.handlers.auth.PingCommandHandler;
import com.project.password.manager.cli.handlers.auth.SignupCommandHandler;
import com.project.password.manager.cli.handlers.auth.WhoAmICommandHandler;
import com.project.password.manager.cli.handlers.config.ConfigGetCommandHandler;
import com.project.password.manager.cli.handlers.config.ConfigListCommandHandler;
import com.project.password.manager.cli.handlers.config.ConfigSetCommandHandler;
import com.project.password.manager.cli.handlers.entry.EntryCreateCommandHandler;
import com.project.password.manager.cli.handlers.entry.EntryDeleteCommandHandler;
import com.project.password.manager.cli.handlers.entry.EntryGetCommandHandler;
import com.project.password.manager.cli.handlers.entry.EntryListCommandHandler;
import com.project.password.manager.cli.handlers.entry.EntrySearchCommandHandler;
import com.project.password.manager.cli.handlers.entry.EntryUpdateCommandHandler;
import com.project.password.manager.cli.handlers.group.GroupVaultCreateCommandHandler;
import com.project.password.manager.cli.handlers.group.UserGroupAddUserCommandHandler;
import com.project.password.manager.cli.handlers.group.UserGroupCreateCommandHandler;
import com.project.password.manager.cli.handlers.group.UserGroupGetCommandHandler;
import com.project.password.manager.cli.handlers.group.UserGroupListCommandHandler;
import com.project.password.manager.cli.handlers.group.UserGroupRemoveUserCommandHandler;
import com.project.password.manager.cli.handlers.team.CreateTeamCommandHandler;
import com.project.password.manager.cli.handlers.team.GetTeamCommandHandler;
import com.project.password.manager.cli.handlers.team.ListTeamCommandHandler;
import com.project.password.manager.cli.handlers.team.TeamVaultCreateCommandHandler;
import com.project.password.manager.cli.handlers.team.TeamVaultListCommandHandler;
import com.project.password.manager.cli.handlers.theme.ThemeListCommandHandler;
import com.project.password.manager.cli.handlers.theme.ThemePreviewCommandHandler;
import com.project.password.manager.cli.handlers.theme.ThemeSetCommandHandler;
import com.project.password.manager.cli.handlers.user.UserRoleGrantCommandHandler;
import com.project.password.manager.cli.handlers.user.UserRoleListCommandHandler;
import com.project.password.manager.cli.handlers.user.UserRoleRevokeCommandHandler;
import com.project.password.manager.cli.handlers.vault.VaultCreateCommandHandler;
import com.project.password.manager.cli.handlers.vault.VaultDefaultCommandHandler;
import com.project.password.manager.cli.handlers.vault.VaultListCommandHandler;
import com.project.password.manager.cli.handlers.vault.VaultRoleGrantCommandHandler;
import com.project.password.manager.cli.handlers.vault.VaultRoleListCommandHandler;
import com.project.password.manager.cli.handlers.vault.VaultRoleRevokeCommandHandler;
import com.project.password.manager.cli.runtime.CliOutput;
import com.project.password.manager.cli.runtime.CliSession;
import com.project.password.manager.cli.runtime.CommandHandlerInvoker;
import com.project.password.manager.cli.runtime.CommandHandlerRegistry;
import com.project.password.manager.cli.runtime.ConsoleCliOutput;
import com.project.password.manager.configuration.AuthenticationType;
import com.project.password.manager.configuration.IApplicationConfiguration;
import com.project.password.manager.configuration.IApplicationConfiguration.ApplicationEnvironment;
import com.project.password.manager.configuration.IAuthenticationConfiguration;
import com.project.password.manager.configuration.IConfiguration;
import com.project.password.manager.configuration.IDatabaseConfiguration;
import com.project.password.manager.configuration.IJwtConfiguration;
import com.project.password.manager.configuration.IOAuth2Configuration;
import com.project.password.manager.configuration.application.Configuration;
import com.project.password.manager.configuration.application.OAuth2Configuration;
import com.project.password.manager.configuration.application.PropertiesReader;
import com.project.password.manager.database.DataRepository;
import com.project.password.manager.database.DataRepositoryFactory;
import com.project.password.manager.database.EntryDataRepository;
import com.project.password.manager.database.EntryStorageKey;
import com.project.password.manager.database.file.storage.VaultPermissionRepository;
import com.project.password.manager.encryption.AesGcmEncryptionService;
import com.project.password.manager.encryption.IEncryptionService;
import com.project.password.manager.event.listener.PersistenceListenerFactory;
import com.project.password.manager.logging.IEventLogger;
import com.project.password.manager.logging.ITransactionLogger;
import com.project.password.manager.logging.Log4jEventLogger;
import com.project.password.manager.logging.WorkspaceTransactionLogger;
import com.project.password.manager.middleware.RequireAuthorization;
import com.project.password.manager.middleware.TokenAuthorizationInterceptor;
import com.project.password.manager.model.IMetadata;
import com.project.password.manager.model.IRevision;
import com.project.password.manager.model.IRole;
import com.project.password.manager.model.ITeam;
import com.project.password.manager.model.IToken;
import com.project.password.manager.model.IUser;
import com.project.password.manager.model.IUserGroup;
import com.project.password.manager.model.IVault;
import com.project.password.manager.model.database.file.storage.Metadata;
import com.project.password.manager.model.database.file.storage.Revision;
import com.project.password.manager.model.database.file.storage.Role;
import com.project.password.manager.model.database.file.storage.Team;
import com.project.password.manager.model.database.file.storage.Token;
import com.project.password.manager.model.database.file.storage.User;
import com.project.password.manager.model.database.file.storage.UserGroup;
import com.project.password.manager.model.database.file.storage.Vault;
import com.project.password.manager.model.database.nosql.UserDocument;
import com.project.password.manager.model.database.sql.JpaToken;
import com.project.password.manager.model.database.sql.JpaUser;
import com.project.password.manager.model.database.sql.JpaVault;
import com.project.password.manager.model.entry.EncryptedEntryRecord;
import com.project.password.manager.permission.management.IPermissionResolver;
import com.project.password.manager.permission.management.VaultPermissionResolver;
import com.project.password.manager.service.AuthService;
import com.project.password.manager.service.EntryService;
import com.project.password.manager.service.OAuth2LoginService;
import com.project.password.manager.service.TeamService;
import com.project.password.manager.service.TokenService;
import com.project.password.manager.service.UserGroupService;
import com.project.password.manager.service.UserService;
import com.project.password.manager.service.VaultAccessService;
import com.project.password.manager.service.VaultPermissionService;
import com.project.password.manager.service.VaultPermissionStorageService;
import com.project.password.manager.service.VaultService;
import com.project.password.manager.util.ModelObjectMapperFactory;
import com.project.password.manager.workspace.IWorkspace;
import com.project.password.manager.workspace.IWorkspaceLocator;
import com.project.password.manager.workspace.Workspace;
import com.project.password.manager.workspace.WorkspaceLocator;

import jakarta.validation.constraints.NotNull;

public class GuiceModule extends AbstractModule {

	@Override
	protected final void configure() {
		IConfiguration configuration = Configuration.getInstance();
		TokenAuthorizationInterceptor authorizationInterceptor = new TokenAuthorizationInterceptor();
		bind(IConfiguration.class).toInstance(configuration);
		bind(IWorkspace.class).to(Workspace.class).in(Singleton.class);
		bind(IWorkspaceLocator.class).to(WorkspaceLocator.class).in(Singleton.class);
		bind(ITeam.class).to(Team.class);
		bind(IUserGroup.class).to(UserGroup.class);
		bind(IRole.class).to(Role.class);
		bind(IRevision.class).to(Revision.class);
		bind(CliSession.class).in(Singleton.class);
		bind(CliOutput.class).to(ConsoleCliOutput.class).in(Singleton.class);
		requestInjection(authorizationInterceptor);
		bindInterceptor(Matchers.any(), authorizationMethodMatcher(), authorizationInterceptor);
		if (!configuration.databaseConfiguration().databaseEnabled()) {
			bind(IUser.class).to(User.class);
			bind(IVault.class).to(Vault.class);
			bind(IMetadata.class).to(Metadata.class);
			bind(IToken.class).to(Token.class);
		} else {
			switch (configuration.databaseConfiguration().type()) {
			case IDatabaseConfiguration.DATABASE_TYPE_SQL: {
				bind(IUser.class).to(JpaUser.class);
				bind(IVault.class).to(JpaVault.class);
				bind(IToken.class).to(JpaToken.class);
				bind(IMetadata.class).to(Metadata.class);
				break;
			}
			case IDatabaseConfiguration.DATABASE_TYPE_NO_SQL: {
				bind(IUser.class).to(UserDocument.class);
				break;
			}
			default:
				throw new UnsupportedOperationException("Could not bind entities: Error: Unsupported Database Type");
			}
		}
		configureEnvironment(configuration.applicationConfiguration().environment());
	}

	/** Environment-specific extension point for bindings and overrides. */
	protected void configureEnvironment(@NotNull ApplicationEnvironment environment) {
		// Shared production-ready bindings are defined above. Environment modules can
		// extend this hook.
	}

	@NotNull
	private Matcher<Method> authorizationMethodMatcher() {
		return new Matcher<Method>() {
			@Override
			public boolean matches(Method method) {
				return !method.isSynthetic() && method.isAnnotationPresent(RequireAuthorization.class);
			}
		};
	}

	@Provides
	@Singleton
	IOAuth2Configuration provideOAuth2Configuration() {
		return new OAuth2Configuration(PropertiesReader.getInstance());
	}

	@Provides
	@Singleton
	Argon2Encoder provideArgon2Encoder(IConfiguration configuration) {
		return new Argon2Encoder(configuration.argon2Configuration());
	}

	@Provides
	@Singleton
	ITransactionLogger provideTransactionLogger(IWorkspaceLocator locator) {
		return new WorkspaceTransactionLogger(locator);
	}

	@Provides
	@Singleton
	DataRepository<IUser, String> provideUserRepository(IConfiguration configuration, IWorkspaceLocator locator,
			ITransactionLogger logger) {
		return new DataRepositoryFactory(configuration, locator, logger).getRepository(IUser.class, String.class);
	}

	@Provides
	@Singleton
	DataRepository<ITeam, String> provideTeamRepository(IConfiguration configuration, IWorkspaceLocator locator,
			ITransactionLogger logger) {
		return new DataRepositoryFactory(configuration, locator, logger).getRepository(ITeam.class, String.class);
	}

	@Provides
	@Singleton
	DataRepository<IUserGroup, String> provideUserGroupRepository(IConfiguration configuration,
			IWorkspaceLocator locator, ITransactionLogger logger) {
		return new DataRepositoryFactory(configuration, locator, logger).getRepository(IUserGroup.class, String.class);
	}

	@Provides
	@Singleton
	DataRepository<IRole, String> provideRoleRepository(IConfiguration configuration, IWorkspaceLocator locator,
			ITransactionLogger logger) {
		return new DataRepositoryFactory(configuration, locator, logger).getRepository(IRole.class, String.class);
	}

	@Provides
	@Singleton
	DataRepository<IToken, String> provideTokenRepository(IConfiguration configuration, IWorkspaceLocator locator,
			ITransactionLogger logger) {
		return new DataRepositoryFactory(configuration, locator, logger).getRepository(IToken.class, String.class);
	}

	@Provides
	@Singleton
	TeamService provideTeamService(DataRepository<ITeam, String> teamRepository, UserService userService) {
		return new TeamService(teamRepository, userService);
	}

	@Provides
	@Singleton
	DataRepository<IVault, String> provideVaultRepository(@NotNull IConfiguration configuration,
			IWorkspaceLocator locator, ITransactionLogger logger) {
		return new DataRepositoryFactory(configuration, locator, logger).getRepository(IVault.class, String.class);
	}

	@Provides
	@Singleton
	EntryDataRepository provideEntryRepository(IConfiguration configuration, IWorkspaceLocator locator,
			ITransactionLogger logger) {
		return (EntryDataRepository) new DataRepositoryFactory(configuration, locator, logger)
				.getRepository(EncryptedEntryRecord.class, EntryStorageKey.class);
	}

	@Provides
	@Singleton
	UserService provideUserService(DataRepository<IUser, String> userRepository, TokenService tokenService,
			PersistenceListenerFactory listenerFactory) {
		return new UserService(userRepository, tokenService, listenerFactory);
	}

	@Provides
	@Singleton
	TokenService provideTokenService(SessionTokenStrategyRegistry strategyRegistry,
			DataRepository<IToken, String> tokenRepository) {
		return new TokenService(strategyRegistry, tokenRepository);
	}

	@Provides
	@Singleton
	SessionTokenStrategyRegistry provideSessionTokenStrategyRegistry(IConfiguration configuration) {
		List<SessionTokenStrategy> strategies = new ArrayList<>();
		for (IAuthenticationConfiguration authenticationConfiguration : List.of(configuration.jwtConfiguration(),
				configuration.oauth2Configuration())) {
			SessionTokenStrategy strategy = createSessionTokenStrategy(authenticationConfiguration);
			if (strategy != null) {
				strategies.add(strategy);
			}
		}
		return new SessionTokenStrategyRegistry(strategies);
	}

	@Nullable
	private SessionTokenStrategy createSessionTokenStrategy(
			@NotNull IAuthenticationConfiguration authenticationConfiguration) {
		try {
			switch (authenticationConfiguration.type()) {
			case OAUTH2:
				return new OAuth2SessionTokenStrategy();
			case JWT:
				return new JwtSessionTokenStrategy((IJwtConfiguration) authenticationConfiguration);
			default:
				return null;
			}
		} catch (RuntimeException exception) {
			if (authenticationConfiguration.type() == AuthenticationType.JWT) {
				return null;
			}
			throw exception;
		}
	}

	@Provides
	@Singleton
	IEventLogger provideEventLogger() {
		return new Log4jEventLogger();
	}

	@Provides
	@Singleton
	IEncryptionService provideEncryptionService(UserService userService, TeamService teamService,
			UserGroupService userGroupService) {
		return new AesGcmEncryptionService(userService, teamService, userGroupService);
	}

	@Provides
	@Singleton
	VaultPermissionRepository provideVaultPermissionRepository(IWorkspaceLocator locator, ITransactionLogger logger) {
		return new VaultPermissionRepository(locator, logger);
	}

	@Provides
	@Singleton
	IPermissionResolver provideVaultPermissionResolver(VaultPermissionService permissionService,
			TeamService teamService, UserGroupService userGroupService) {
		return new VaultPermissionResolver(permissionService, teamService, userGroupService);
	}

	@Provides
	@Singleton
	VaultAccessService provideVaultAccessService(DataRepository<IVault, String> vaultRepository,
			IPermissionResolver permissionResolver) {
		return new VaultAccessService(vaultRepository, permissionResolver);
	}

	@Provides
	@Singleton
	VaultPermissionStorageService provideVaultPermissionStorageService(VaultPermissionRepository permissionRepository) {
		return new VaultPermissionStorageService(permissionRepository);
	}

	@Provides
	@Singleton
	VaultPermissionService provideVaultPermissionService(VaultPermissionStorageService permissionStorageService,
			VaultAccessService accessService, DataRepository<IUser, String> userRepository,
			DataRepository<ITeam, String> teamRepository, DataRepository<IUserGroup, String> groupRepository) {
		return new VaultPermissionService(permissionStorageService, accessService, userRepository, teamRepository,
				groupRepository);
	}

	@Provides
	@Singleton
	VaultService provideVaultService(DataRepository<IUser, String> userRepository,
			DataRepository<IUserGroup, String> groupRepository, DataRepository<ITeam, String> teamRepository,
			DataRepository<IVault, String> vaultRepository, IEncryptionService encryptionService,
			TeamService teamService, PersistenceListenerFactory listenerFactory, VaultAccessService accessService,
			VaultPermissionService permissionService) {
		return new VaultService(userRepository, groupRepository, vaultRepository, encryptionService,
				ModelObjectMapperFactory.create(), teamService, listenerFactory, accessService, permissionService);
	}

	@Provides
	@Singleton
	EntryService provideEntryService(EntryDataRepository entryRepository,
			DataRepository<IVault, String> vaultRepository, IEncryptionService encryptionService,
			VaultAccessService vaultAccessService, PersistenceListenerFactory listenerFactory) {
		return new EntryService(entryRepository, vaultRepository, vaultAccessService, encryptionService,
				listenerFactory);
	}

	@Provides
	@Singleton
	PersistenceListenerFactory providePersistenceListenerFactory(IEventLogger eventLogger) {
		return new PersistenceListenerFactory(
				new com.project.password.manager.event.listener.PersistenceListenerSubscriberManager(),
				new com.project.password.manager.event.EntitySnapshotter(ModelObjectMapperFactory.create()),
				new com.project.password.manager.event.EntityEventFactory(
						com.project.password.manager.event.EntityChangeDetector.getDefault()),
				eventLogger);
	}

	@Provides
	@Singleton
	AuthService provideAuthService(TokenService tokenService, UserService userService, Argon2Encoder argon2Encoder,
			VaultService vaultService) {
		return new AuthService(tokenService, userService, argon2Encoder, vaultService);
	}

	@Provides
	@Singleton
	OAuth2LoginService provideOAuth2LoginService(IOAuth2Configuration oauth2Configuration, AuthService authService,
			TokenService tokenService) {
		return new OAuth2LoginService(oauth2Configuration, authService, tokenService);
	}

	@Provides
	@Singleton
	IApplicationConfiguration provideAppConfiguration(IConfiguration configuration) {
		return configuration.applicationConfiguration();
	}

	@Provides
	@Singleton
	UserGroupService provideUserGroupService(DataRepository<IUserGroup, String> userGroupRepository,
			DataRepository<IUser, String> userRepository, PersistenceListenerFactory listenerFactory) {
		return new UserGroupService(userGroupRepository, userRepository, listenerFactory);
	}

	@Provides
	@Singleton
	CommandHandlerInvoker provideCommandHandlerInvoker() {
		return new CommandHandlerInvoker();
	}

	@Provides
	@Singleton
	ISession provideSession(CliSession cliSession) {
		if (Configuration.getInstance().cliConfiguration().isEnabled()) {
			return new CliApplicationSession(cliSession);
		}
		throw new RuntimeException("CLI is not enabled.");
	}

	@Provides
	@Singleton
	CommandHandlerRegistry provideCommandHandlerRegistry() {
		return new CommandHandlerRegistry().register(ConfigListCommand.class, ConfigListCommandHandler.class)
				.register(ConfigGetCommand.class, ConfigGetCommandHandler.class)
				.register(ConfigSetCommand.class, ConfigSetCommandHandler.class)
				.register(LoginCommand.class, LoginCommandHandler.class)
				.register(OAuth2LoginCommand.class, OAuth2LoginCommandHandler.class)
				.register(SignupCommand.class, SignupCommandHandler.class)
				.register(LogoutCommand.class, LogoutCommandHandler.class)
				.register(WhoAmICommand.class, WhoAmICommandHandler.class)
				.register(PingCommand.class, PingCommandHandler.class)
				.register(UserRoleListCommand.class, UserRoleListCommandHandler.class)
				.register(UserRoleGrantCommand.class, UserRoleGrantCommandHandler.class)
				.register(UserRoleRevokeCommand.class, UserRoleRevokeCommandHandler.class)
				.register(ThemeListCommand.class, ThemeListCommandHandler.class)
				.register(ThemePreviewCommand.class, ThemePreviewCommandHandler.class)
				.register(ThemeSetCommand.class, ThemeSetCommandHandler.class)
				.register(VaultListCommand.class, VaultListCommandHandler.class)
				.register(VaultCreateCommand.class, VaultCreateCommandHandler.class)
				.register(VaultDefaultCommand.class, VaultDefaultCommandHandler.class)
				.register(VaultRoleGrantCommand.class, VaultRoleGrantCommandHandler.class)
				.register(VaultRoleListCommand.class, VaultRoleListCommandHandler.class)
				.register(VaultRoleRevokeCommand.class, VaultRoleRevokeCommandHandler.class)
				.register(ListTeamCommand.class, ListTeamCommandHandler.class)
				.register(GetTeamCommand.class, GetTeamCommandHandler.class)
				.register(CreateTeamCommand.class, CreateTeamCommandHandler.class)
				.register(TeamVaultListCommand.class, TeamVaultListCommandHandler.class)
				.register(TeamVaultCreateCommand.class, TeamVaultCreateCommandHandler.class)
				.register(EntryListCommand.class, EntryListCommandHandler.class)
				.register(EntryGetCommand.class, EntryGetCommandHandler.class)
				.register(EntryCreateCommand.class, EntryCreateCommandHandler.class)
				.register(EntryUpdateCommand.class, EntryUpdateCommandHandler.class)
				.register(EntryDeleteCommand.class, EntryDeleteCommandHandler.class)
				.register(EntrySearchCommand.class, EntrySearchCommandHandler.class)
				.register(UserGroupListCommand.class, UserGroupListCommandHandler.class)
				.register(UserGroupGetCommand.class, UserGroupGetCommandHandler.class)
				.register(UserGroupCreateCommand.class, UserGroupCreateCommandHandler.class)
				.register(UserGroupAddUserCommand.class, UserGroupAddUserCommandHandler.class)
				.register(UserGroupRemoveUserCommand.class, UserGroupRemoveUserCommandHandler.class)
				.register(GroupVaultCreateCommand.class, GroupVaultCreateCommandHandler.class);
	}

}
