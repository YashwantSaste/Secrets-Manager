package com.project.password.manager.encryption;

import javax.crypto.SecretKey;

import com.project.password.manager.model.ITeam;
import com.project.password.manager.model.IUser;
import com.project.password.manager.model.IVault;
import com.project.password.manager.model.IUserGroup;
import com.project.password.manager.model.VaultScope;
import com.project.password.manager.service.TeamService;
import com.project.password.manager.service.UserService;
import com.project.password.manager.service.UserGroupService;
import com.project.password.manager.util.AesGcmUtils;
import com.project.password.manager.util.KeyGenerator;

import jakarta.validation.constraints.NotNull;

public class AesGcmEncryptionService implements IEncryptionService {

	private final UserService userService;
	private final TeamService teamService;
	private final UserGroupService userGroupService;

	public AesGcmEncryptionService(UserService userService, TeamService teamService, UserGroupService userGroupService) {
		this.userService = userService;
		this.teamService = teamService;
		this.userGroupService = userGroupService;
	}

	@Override
	@NotNull
	public String encrypt(@NotNull String plainText, @NotNull IVault vault) throws Exception {
		SecretKey key = deriveKeyForVault(vault);
		return AesGcmUtils.encrypt(key, plainText);
	}

	@Override
	@NotNull
	public String decrypt(@NotNull String encryptedText, @NotNull IVault vault) throws Exception {
		SecretKey key = deriveKeyForVault(vault);
		return AesGcmUtils.decrypt(key, encryptedText);
	}

	@NotNull
	private SecretKey deriveKeyForVault(@NotNull IVault vault) {
		if (vault.getScope() == VaultScope.USER) {
			IUser user = userService.getUser(vault.getScopeId());
			return KeyGenerator.getSecretKeyFromUserKeySalt(user.getKeySalt());
		}
		if (vault.getScope() == VaultScope.TEAM) {
			ITeam team = teamService.getTeam(vault.getScopeId());
			return KeyGenerator.getSecretKeyFromUserKeySalt(team.getKeySalt());
		}
		if (vault.getScope() == VaultScope.GROUP) {
			IUserGroup group = userGroupService.getGroup(vault.getScopeId());
			return KeyGenerator.getSecretKeyFromUserKeySalt(group.getKeySalt());
		}
		throw new IllegalArgumentException("Unsupported vault scope: " + vault.getScope());
	}

	@NotNull
	private SecretKey deriveKeyForUser(@NotNull IUser user) {
		return KeyGenerator.getSecretKeyFromUserKeySalt(user.getKeySalt());
	}

	@NotNull
	private IUser getUser(@NotNull String userId) {
		return userService.requireUser(userId);
	}
}
