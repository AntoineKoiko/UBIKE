package ca.ulaval.glo4003.common.domain.util;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Parameter;
import java.util.Arrays;
import java.util.List;

public class ConstructorUtil {

	private ConstructorUtil() {
	}

	public static Object callConstructorFor(Class<?> clazz, List<Object> loadedInstances)
			throws NoSuchMethodException, InvocationTargetException, InstantiationException, IllegalAccessException {
		Constructor<?> constructors = findConstructorForLoadedObjects(clazz, loadedInstances);
		Object[] orderedArgs = Arrays.stream(constructors.getParameters())
				.map(parameter -> parameter.getType().cast(loadedInstances.stream()
						.filter(loadedObject -> parameter.getType().isInstance(loadedObject))
						.findFirst().orElseThrow(RuntimeException::new)))
				.toArray(Object[]::new);
		return constructors.newInstance(orderedArgs);
	}

	private static Constructor<?> findConstructorForLoadedObjects(Class<?> clazz, List<Object> loadedInstances)
			throws NoSuchMethodException {
		return Arrays.stream(clazz.getDeclaredConstructors())
				.filter(constructor -> hasConstructorAllDependenciesType(constructor, loadedInstances))
				.findFirst()
				.orElseThrow(NoSuchMethodException::new);
	}

	private static boolean hasConstructorAllDependenciesType(Constructor<?> constructor, List<Object> loadedInstances) {
		return Arrays.stream(constructor.getParameters()).map(Parameter::getType).allMatch(
				paramType -> loadedInstances.stream()
						.anyMatch(paramType::isInstance));
	}
}
