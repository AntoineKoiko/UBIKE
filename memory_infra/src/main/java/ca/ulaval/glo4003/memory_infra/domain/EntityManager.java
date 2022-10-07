package ca.ulaval.glo4003.memory_infra.domain;

import ca.ulaval.glo4003.memory_infra.domain.entity.Entity;

import java.util.Collection;
import java.util.Map;
import java.util.Optional;

public class EntityManager {
	private final Map<Class<?>, Collection<Entity>> entitiesByClazz;

	public EntityManager(Map<Class<?>, Collection<Entity>> entitiesByClazz) {
		this.entitiesByClazz = entitiesByClazz;
	}

	public void registerEntity(Class<?> clazz, Collection<Entity> entities) {
		entitiesByClazz.put(clazz, entities);
	}

	public void delete(Entity entity) {
		entitiesByClazz.get(findKeyFor(entity.getInstanceClass())).remove(entity);
		entitiesByClazz.values().forEach(entities ->
				entities.forEach(otherEntity -> otherEntity.deleteFor(entity)));
	}

	private Class<?> findKeyFor(Class<?> entityClazz) {
		return entitiesByClazz.keySet().stream().filter(clazz -> clazz.isAssignableFrom(entityClazz)).findAny()
				.orElseThrow(() -> new RuntimeException(String.format("entity %s not registered", entityClazz)));
	}

	public Collection<Entity> findAll(Class<?> entityClazz) {
		return entitiesByClazz.get(findKeyFor(entityClazz));
	}

	public void save(Entity entity) {
		Optional.ofNullable(entitiesByClazz.get(findKeyFor(entity.getInstanceClass())))
				.ifPresentOrElse(entities -> entities.add(entity),
						() -> {
							throw new RuntimeException(
									String.format("entity %s not registered", entity.getInstanceClass()));
						});
	}
}
