package com.project.password.manager.cache;

import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;


import com.project.password.manager.model.IUser;

import jakarta.validation.constraints.NotNull;

public class CacheDefintionStore {

	@SuppressWarnings("rawtypes")
	private static Map<String, CacheDefinition> CACHE_ID_TO_CACHE_MAP = new ConcurrentHashMap<>();
	
	private static final String USER_CACHE_NAME = "user-cache";
	@NotNull
	private static final CacheDefinition<String, IUser> USER_CACHE = new CacheDefinition<>(USER_CACHE_NAME, String.class,
			IUser.class);
	
	static {
		CACHE_ID_TO_CACHE_MAP.put(USER_CACHE_NAME, USER_CACHE);
	}
	
	@NotNull
	public static CacheDefinition getCacheDefinitionForName(@NotNull String cacheName){
		return Objects.requireNonNull(CACHE_ID_TO_CACHE_MAP.get(cacheName),"Cache is not present for key: " + cacheName);	
	}
}
