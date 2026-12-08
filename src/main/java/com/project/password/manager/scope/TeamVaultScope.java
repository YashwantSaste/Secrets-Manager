package com.project.password.manager.scope;

import org.jetbrains.annotations.NotNull;

import com.project.password.manager.model.IVault;
import com.project.password.manager.model.VaultScope;

public class TeamVaultScope extends UserVaultScope {

	@NotNull
	private final String teamVaultId;

	public TeamVaultScope(@NotNull String teamVaultId) {
		super(teamVaultId);
		this.teamVaultId = teamVaultId;
		validateScope((IVault) super.getScopedEntity());
	}

	@Override
	protected void validateScope(@NotNull IVault vault) {
		boolean isTeamVault = vault.getScope().equals(VaultScope.TEAM);
		if (!isTeamVault) {
			throw new IllegalArgumentException("Given vault is not team vault");
		}
	}

}
