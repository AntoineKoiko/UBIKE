package ca.ulaval.glo4003.locator.domain.clazz;

import ca.ulaval.glo4003.locator.domain.annotation.Autowired;
import ca.ulaval.glo4003.locator.domain.clazz.component.Component;

import java.lang.annotation.Annotation;
import java.lang.reflect.Constructor;
import java.lang.reflect.Parameter;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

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

	public Object mapParameterToDependencies(Parameter parameter, Map<Component, Object> dependencies) {
		return dependencies.entrySet().stream()
				.filter(dependency -> parameter.getType().isInstance(dependency.getValue()) &&
						dependency.getKey().sameName(
								parameter.getAnnotation(Autowired.class)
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

	public boolean hasAnnotation(Class<? extends Annotation> annotationClazz) {
		return this.clazz.isAnnotationPresent(annotationClazz);
	}
}
