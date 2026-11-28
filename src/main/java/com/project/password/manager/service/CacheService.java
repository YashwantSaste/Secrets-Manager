package com.project.password.manager.service;

import java.util.List;

import com.project.password.manager.cache.CacheDefinition;
import com.project.password.manager.cache.CacheDefintionStore;
import com.project.password.manager.cache.ICacheStore;

import jakarta.validation.constraints.NotNull;

public class CacheService {

	@NotNull
	private final ICacheStore cacheStore;
	
	public CacheService(@NotNull ICacheStore cacheStore) {
		this.cacheStore = cacheStore;
	}
	
	@NotNull
	public List<String> getAllCacheKeys(){
		return cacheStore.availableCaches();
	}
	
	public void clearCache(@NotNull String cacheKey) {
		CacheDefinition definition = CacheDefintionStore.getCacheDefinitionForName(cacheKey);
		cacheStore.invalidate(definition, definition.getKeyType());
	}
	
	public void clearAll() {
		cacheStore.clearAll();
	}
	
}
