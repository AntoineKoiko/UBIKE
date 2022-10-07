package ca.ulaval.glo4003.memory_infra.domain.relation;

import javax.persistence.*;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class EntityRelationFactory {

	public List<EntityRelation> createEntityRelations(Object entityHolder) {
		List<EntityRelation> entityRelations = getEntityFields(entityHolder).stream()
				.map(field -> createEntityRelation(field, entityHolder))
				.collect(Collectors.toList());
		entityRelations.stream()
				.peek(entityRelation -> entityRelation.addChilds(
						createEntityRelations(entityRelation.getValueForRelation())))
				.collect(Collectors.toList());
		return entityRelations;

	}


	private EntityRelation createEntityRelation(Field field, Object entityHolder) {
		if (field.isAnnotationPresent(OneToMany.class) || field.isAnnotationPresent(ManyToMany.class)) {
			return new OneToManyRelation(field, entityHolder, new ArrayList<>());
		} else if (field.isAnnotationPresent(OneToOne.class) || field.isAnnotationPresent(ManyToOne.class)) {
			return new OneToOneRelation(field, entityHolder, new ArrayList<>());
		} else {
			throw new RuntimeException(
					String.format("Entity %s, must define persistence association for %s", entityHolder.getClass(),
							field.getName()));
		}
	}

	private List<Field> getEntityFields(Object entity) {
		Class<?> aClass = entity.getClass();
		Map<String, Field> fieldNames = new HashMap<>();
		while (aClass != null) {
			for (Field field : aClass.getDeclaredFields()) {
				if (!fieldNames.containsKey(field.getName()) && field.isAnnotationPresent(Entity.class)) {
					fieldNames.put(field.getName(), field);
				}
			}
			aClass = aClass.getSuperclass();
		}
		return fieldNames.values().stream().toList();
	}

}
