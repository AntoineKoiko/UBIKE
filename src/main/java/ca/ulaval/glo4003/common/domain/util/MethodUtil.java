package ca.ulaval.glo4003.common.domain.util;

import java.lang.annotation.Annotation;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.List;
import java.util.function.Predicate;

public class MethodUtil {

	private MethodUtil() {
	}

	public static Object callMethodFor(Object invokerInstance, Class<? extends Annotation> annotation,
	                                   Predicate<Annotation> annotationPredicate, Class<?> resultClazz,
	                                   List<Object> loadedInstances)
			throws NoSuchMethodException, InvocationTargetException, IllegalAccessException {
		Method method =
				findMethod(invokerInstance.getClass(), annotationPredicate, annotation, resultClazz, loadedInstances);
		Object[] orderedArgs = Arrays.stream(method.getParameters())
				.map(parameter -> parameter.getType().cast(loadedInstances.stream()
						.filter(loadedObject -> parameter.getType().isInstance(loadedObject))
						.findFirst().orElseThrow(RuntimeException::new)))
				.toArray();
		return method.invoke(invokerInstance, orderedArgs);
	}

	private static Method findMethod(Class<?> clazz, Predicate<Annotation> annotationPredicate,
	                                 Class<? extends Annotation> annotation, Class<?> resultClazz,
	                                 List<Object> loadedInstances) throws NoSuchMethodException {
		return findMethods(clazz, annotationPredicate, annotation).stream()
				.filter(method -> method.getReturnType().isAssignableFrom(resultClazz))
				.filter(method -> Arrays.stream(method.getParameterTypes())
						.allMatch(paramType -> loadedInstances.stream().anyMatch(
								paramType::isInstance)))
				.findFirst().orElseThrow(NoSuchMethodException::new);
	}

	public static List<Method> findMethods(Class<?> clazz, Predicate<Annotation> annotationPredicate,
	                                       Class<? extends Annotation> annotation) {
		return findMethods(clazz, annotation).stream()
				.filter(method -> annotationPredicate.test(method.getAnnotation(annotation))).toList();
	}

	public static List<Method> findMethods(Class<?> clazz, Class<? extends Annotation> annotation) {
		return Arrays.stream(clazz.getDeclaredMethods())
				.filter(method -> method.isAnnotationPresent(annotation))
				.toList();
	}
}
