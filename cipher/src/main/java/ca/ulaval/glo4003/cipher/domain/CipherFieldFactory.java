package ca.ulaval.glo4003.cipher.domain;

import ca.ulaval.glo4003.cipher.domain.annotation.CipherString;
import org.apache.commons.lang.ClassUtils;

import java.lang.annotation.Annotation;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class CipherFieldFactory {
	public List<CipherStringField> createCipherField(Object entity) {
		if (entity.getClass().isPrimitive() || ClassUtils.wrapperToPrimitive(entity.getClass()) != null) {
			return new ArrayList<>();
		}
		return getCipherStringFields(entity, CipherString.class);
	}

	private List<CipherStringField> getCipherStringFields(Object entity, Class<? extends Annotation> annotationClazz) {
		Class<?> aClass = entity.getClass();
		Map<String, Field> fieldNames = new HashMap<>();
		while (aClass != null) {
			for (Field field : aClass.getDeclaredFields()) {
				if (!fieldNames.containsKey(field.getName()) && field.isAnnotationPresent(annotationClazz)) {
					fieldNames.put(field.getName(), field);
				}
			}
			aClass = aClass.getSuperclass();
		}
		return fieldNames.values().stream().map(field -> new CipherStringField(entity, field)).toList();
	}
}
