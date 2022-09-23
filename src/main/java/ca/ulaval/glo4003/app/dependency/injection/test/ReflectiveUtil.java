package ca.ulaval.glo4003.app.dependency.injection.test;

import java.lang.annotation.Annotation;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class ReflectiveUtil {
	public static Set<Field> findAnnotatedFields(Class<?> clazz, Class<? extends Annotation> annotation) {
		Set<Field> annotatedFields = new HashSet<>();
		Class<?> currClazz = clazz;
		while (currClazz != null) {
			annotatedFields.addAll(Arrays.stream(currClazz.getDeclaredFields())
					.filter(field -> field.isAnnotationPresent(annotation))
					.toList());
			currClazz = currClazz.getSuperclass();
		}
		return annotatedFields;
	}
}
