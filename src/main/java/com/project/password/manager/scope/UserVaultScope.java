package com.project.password.manager.scope;

import org.jetbrains.annotations.NotNull;

import com.project.password.manager.model.IEntity;
import com.project.password.manager.model.IVault;
import com.project.password.manager.model.VaultScope;
import com.project.password.manager.service.EntityServiceFactory;
import com.project.password.manager.service.VaultService;

public class UserVaultScope extends AbstractScope {

	@NotNull
	private final String userVaultId;

	public UserVaultScope(@NotNull String userVaultId) {
		super(userVaultId);
		this.userVaultId = userVaultId;
		validateScope((IVault) getScopedEntity());
	}

	@Override
	@NotNull
	public IEntity getScopedEntity() {
		VaultService service = (VaultService) EntityServiceFactory.getService(IVault.class);
		IVault vault = service.getVault(userVaultId);
		validateScope(vault);
		return vault;
	}

	protected void validateScope(@NotNull IVault vault) {
		boolean isUserVault = vault.getScope().equals(VaultScope.USER);
		if (!isUserVault) {
			throw new IllegalArgumentException("Given vault is not user vault");
		}
	}

}
