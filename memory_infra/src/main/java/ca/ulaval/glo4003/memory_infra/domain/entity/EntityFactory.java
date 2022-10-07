package ca.ulaval.glo4003.memory_infra.domain.entity;

import ca.ulaval.glo4003.memory_infra.domain.relation.EntityRelationFactory;

public class EntityFactory {
	private final EntityRelationFactory entityRelationFactory;

	public EntityFactory(EntityRelationFactory entityRelationFactory) {
		this.entityRelationFactory = entityRelationFactory;
	}

	public Entity createEntity(Object instance) {
		return new Entity(instance, entityRelationFactory);
	}
}
