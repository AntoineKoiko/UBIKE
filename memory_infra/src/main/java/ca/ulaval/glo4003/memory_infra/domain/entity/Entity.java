package ca.ulaval.glo4003.memory_infra.domain.entity;

import ca.ulaval.glo4003.memory_infra.domain.relation.EntityRelationFactory;
import com.google.common.base.Objects;

public class Entity {
	private final Object instance;
	private final EntityRelationFactory entityRelationFactory;

	protected Entity(Object instance, EntityRelationFactory entityRelationFactory) {
		this.instance = instance;
		this.entityRelationFactory = entityRelationFactory;
	}

	public Entity(Entity entity) {
		instance = entity.getInstance();
		entityRelationFactory = entity.getEntityRelationFactory();
	}

	public Object getInstance() {
		return instance;
	}

	public EntityRelationFactory getEntityRelationFactory() {
		return entityRelationFactory;
	}

	public void deleteFor(Entity otherEntity) {
		entityRelationFactory.createEntityRelations(instance)
				.forEach(entityRelation -> entityRelation.removeEntityIfPresent(otherEntity));
	}

	@Override
	public int hashCode() {
		return Objects.hashCode(instance);
	}

	@Override
	public boolean equals(Object o) {
		if (this == o) {
			return true;
		}
		if (o == null || getClass() != o.getClass()) {
			return false;
		}
		final Entity entity = (Entity) o;
		return Objects.equal(instance, entity.instance);
	}

	public Class<?> getInstanceClass() {
		return instance.getClass();
	}
}
