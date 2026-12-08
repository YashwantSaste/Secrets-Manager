package com.project.password.manager.exceptions;

import jakarta.validation.constraints.NotNull;

public class AccessDeniedException extends RuntimeException {
	private static final long serialVersionUID = 1L;

	public AccessDeniedException(@NotNull String message) {
		super(message);
	}
}
