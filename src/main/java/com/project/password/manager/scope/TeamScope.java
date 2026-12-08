package com.project.password.manager.scope;

import org.jetbrains.annotations.NotNull;

import com.project.password.manager.model.IEntity;
import com.project.password.manager.model.ITeam;
import com.project.password.manager.service.EntityServiceFactory;
import com.project.password.manager.service.TeamService;

/** A role assigned to every member of a team. */
public class TeamScope extends AbstractScope {
	private String teamId;

	public TeamScope() {
		this("");
	}

	public TeamScope(@NotNull String teamId) {
		super(teamId);
		this.teamId = teamId;
	}

	@Override
	@NotNull
	public IEntity getScopedEntity() {
		return ((TeamService) EntityServiceFactory.getService(ITeam.class)).getTeam(getScopeId());
	}

	@Override
	@NotNull
	public String getScopeId() {
		return teamId == null ? "" : teamId;
	}
}
