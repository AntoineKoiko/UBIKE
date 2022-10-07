package ca.ulaval.glo4003.memory_infra.domain.relation;

import ca.ulaval.glo4003.memory_infra.domain.entity.Entity;

import java.lang.reflect.Field;
import java.util.Collection;
import java.util.List;
import java.util.Optional;

public class OneToManyRelation extends EntityRelation {

	public OneToManyRelation(Field field, Object entityHolder, List<EntityRelation> childRelation) {
		super(field, entityHolder, childRelation);
	}

	@Override
	public void removeEntityFromField(Entity entity) {
		Optional.ofNullable(getValueForRelation())
				.filter(Collection.class::isInstance)
				.map(Collection.class::cast)
				.orElseThrow(() -> new RuntimeException(
						String.format("Invalid OneToMany relation; must be Collection & not null in %s",
								fieldEntityOwner.getClass())))
				.remove(entity);
	}
}
