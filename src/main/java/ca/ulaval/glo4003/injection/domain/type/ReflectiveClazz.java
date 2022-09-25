package ca.ulaval.glo4003.injection.domain.type;

import ca.ulaval.glo4003.injection.domain.clazz.Component;

import java.lang.annotation.Annotation;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Parameter;
import java.util.*;

public class ReflectiveClazz {
	private final Class<?> clazz;

	public ReflectiveClazz(Class<?> clazz) {
		this.clazz = clazz;
	}

	public Constructor<?> findConstructorForLoadedObjects(List<Object> loadedInstances)
			throws NoSuchMethodException {
		return Arrays.stream(clazz.getDeclaredConstructors())
				.filter(constructor -> hasConstructorAllDependenciesType(constructor, loadedInstances))
				.findFirst()
				.orElseThrow(NoSuchMethodException::new);
	}

	private boolean hasConstructorAllDependenciesType(Constructor<?> constructor, List<Object> loadedInstances) {
		return Arrays.stream(constructor.getParameters()).map(Parameter::getType).allMatch(
				paramType -> loadedInstances.stream()
						.anyMatch(paramType::isInstance));
	}

	public Set<Field> getAnnotatedFields(Class<? extends Annotation> annotationClazz) {
		Set<Field> annotatedFields = new HashSet<>();
		Class<?> currClazz = clazz;
		while (currClazz != null) {
			annotatedFields.addAll(Arrays.stream(currClazz.getDeclaredFields())
					.filter(field -> field.isAnnotationPresent(annotationClazz))
					.toList());
			currClazz = currClazz.getSuperclass();
		}
		return annotatedFields;
	}

	public Object mapParameterToDependencies(Parameter parameter, Map<Component, Object> dependencies) {
		return dependencies.entrySet().stream()
				.filter(dependency -> parameter.getType().isInstance(dependency.getValue()) &&
						dependency.getKey().sameName(
								parameter.getAnnotation(ca.ulaval.glo4003.injection.domain.annotation.Autowired.class)
										.uniqueName()))
				.map(Map.Entry::getValue)
				.findFirst().orElseThrow();
	}

	public Class<?> getClazz() {
		return clazz;
	}

	public Constructor<?> getParamAnnotatedConstructor(Class<? extends Annotation> annotationClazz) {
		return Arrays.stream(clazz.getDeclaredConstructors())
				.filter(constructor ->
						Arrays.stream(constructor.getParameters())
								.allMatch(parameter -> parameter.isAnnotationPresent(annotationClazz)))
				.findFirst().orElse(null);
	}
}
