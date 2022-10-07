package ca.ulaval.glo4003.memory_infra.domain.relation;

import ca.ulaval.glo4003.memory_infra.domain.entity.Entity;

import java.lang.reflect.Field;
import java.util.List;

public abstract class EntityRelation {
	protected final Field field;
	protected final Object fieldEntityOwner;

	protected final List<EntityRelation> childRelation;

	protected EntityRelation(Field field, Object fieldEntityOwner, List<EntityRelation> childRelation) {
		this.field = field;
		this.fieldEntityOwner = fieldEntityOwner;
		this.childRelation = childRelation;
	}

	public boolean isFieldEntityType(Entity entity) {
		return field.getType().isInstance(entity.getInstance());
	}

	public Object getValueForRelation() {
		try {
			field.setAccessible(true);
			return field.get(fieldEntityOwner);
		} catch (IllegalAccessException e) {
			throw new RuntimeException(e);
		}
	}

	public void setValueForRelation(Object value) {
		try {
			field.setAccessible(true);
			field.set(fieldEntityOwner, value);
		} catch (IllegalAccessException e) {
			throw new RuntimeException(e);
		}
	}

	public void addChilds(List<EntityRelation> newChildRelation) {
		childRelation.addAll(newChildRelation);
	}

	public void removeEntityIfPresent(Entity entity) {
		if (this.isFieldEntityType(entity) || getValueForRelation().equals(entity)) {
			removeEntityFromField(entity);
		}
		childRelation.forEach(relation -> relation.removeEntityIfPresent(entity));
	}

	protected abstract void removeEntityFromField(Entity entity);
}
