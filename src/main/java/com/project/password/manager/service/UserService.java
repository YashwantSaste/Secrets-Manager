package com.project.password.manager.service;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

import org.jetbrains.annotations.Nullable;
import com.google.inject.Inject;
import com.project.password.manager.database.DataRepository;<<<<<<<HEAD
import com.project.password.manager.event.EntityChangeDetector;
import com.project.password.manager.event.EntityEventFactory;
import com.project.password.manager.event.EntityEventSupport;
import com.project.password.manager.event.EntitySnapshotter;
import com.project.password.manager.event.EventDispatcher;
import com.project.password.manager.event.EventLogger;
import com.project.password.manager.event.IEntityEventSupport;
import com.project.password.manager.event.listener.EventLoggingListener;
import com.project.password.manager.model.IUser;
import com.project.password.manager.model.UserRole;
import com.project.password.manager.util.Logger;
import com.project.password.manager.util.ModelObjectMapperFactory;
import com.project.password.manager.validation.utlis.UserValidationUtils;

import jakarta.validation.constraints.NotNull;=======
import com.project.password.manager.event.EventType;
import com.project.password.manager.event.listener.IPersistenceEventListener;
import com.project.password.manager.event.listener.PersistenceListenerFactory;
import com.project.password.manager.model.IUser;
import com.project.password.manager.model.UserRole;
import com.project.password.manager.util.Logger;>>>>>>>5e1 a41bd3b522642484c0dbea9db69d46e014e37

public class UserService {

	private static final Logger log = Logger.getLogger(UserService.class);
	@NotNull
	private final DataRepository<IUser, String> userRepository;
	@NotNull
	private final TokenService tokenService;
	@NotNull
	private final PersistenceListenerFactory listenerFactory;
	@NotNull
	private final CustomRoleService customRoleService;

	@Inject
	public UserService(@NotNull DataRepository<IUser, String> userRepository, @NotNull TokenService tokenService,
			@NotNull PersistenceListenerFactory listenerFactory, @NotNull CustomRoleService customRoleService) {
		this.userRepository = userRepository;
		this.tokenService = tokenService;
		this.listenerFactory = listenerFactory;
		this.customRoleService = customRoleService;
	}

	@Nullable
	public IUser getUser(@NotNull String id) {
		return userRepository.findById(id);
	}

	@NotNull
	public List<IUser> getUsers() {
		return List.copyOf(userRepository.findAll());
	}

	public void saveUser(@NotNull IUser user) {
		userRepository.save(user);
		IPersistenceEventListener<IUser> listener = listenerFactory.create(user, EventType.CREATE);
		listener.onEvent(listener.createEvent());
	}

	public boolean grantRole(@NotNull String actorUserId, @NotNull String targetUserId, @NotNull UserRole role) {
		IUser actor = requireUser(actorUserId);
		IUser target = requireUser(targetUserId);
		if (actor.getId().equals(target.getId()) && role == UserRole.ADMIN && !hasRole(target, UserRole.ADMIN)) {
			throw new IllegalArgumentException("Users cannot grant themselves the ADMIN role.");
		}
		List<UserRole> updatedRoles = normalizedRoles(target);
		if (updatedRoles.contains(role)) {
			return false;
		}
		updatedRoles.add(role);
		persistRoles(target, updatedRoles);
		log.info("Role granted by user [" + actor.getId() + "] to user [" + target.getId() + "] for role [" + role
				+ "]");
		return true;
	}

	private void persistRoles(@NotNull IUser user, @NotNull List<UserRole> roles) {
		IPersistenceEventListener<IUser> listener = listenerFactory.create(user, EventType.UPDATE);
		user.setRoles(normalizeRoles(roles));
		userRepository.update(user.getId(), user);
		listener.onUpdate(user);
		tokenService.revokeToken(user);
	}

	private boolean isLastAdmin(@NotNull IUser user) {
		if (!hasRole(user, UserRole.ADMIN)) {
			return false;
		}
		long adminCount = getUsers().stream().filter(existingUser -> hasRole(existingUser, UserRole.ADMIN)).count();
		return adminCount <= 1;
	}

	private boolean hasRole(@NotNull IUser user, @NotNull UserRole role) {
		List<UserRole> roles = user.getRoles();
		if (roles.isEmpty()) {
			return role == UserRole.USER;
		}
		return roles.contains(role);
	}

	@NotNull
	public IUser requireUser(@NotNull String userId) {
		return UserValidationUtils.requireUser(userId);
	}

	@NotNull
	private List<UserRole> normalizedRoles(@NotNull IUser user) {
		return new ArrayList<>(normalizeRoles(user.getRoles()));
	}

	@NotNull
	private List<UserRole> normalizeRoles(@NotNull List<UserRole> roles) {
		Set<UserRole> normalizedRoles = new LinkedHashSet<>(roles);
		if (normalizedRoles.isEmpty()) {
			normalizedRoles.add(UserRole.USER);
		}
		return new ArrayList<>(normalizedRoles);
	}
}
