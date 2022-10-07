package ca.ulaval.glo4003.memory_infra.domain.relation;

import ca.ulaval.glo4003.memory_infra.domain.entity.Entity;

import java.lang.reflect.Field;
import java.util.List;

public class OneToOneRelation extends EntityRelation {
	public OneToOneRelation(Field field, Object entityHolder, List<EntityRelation> childRelation) {
		super(field, entityHolder, childRelation);
	}

	@Override
	public void removeEntityFromField(Entity entity) {
		setValueForRelation(null);
	}
}
