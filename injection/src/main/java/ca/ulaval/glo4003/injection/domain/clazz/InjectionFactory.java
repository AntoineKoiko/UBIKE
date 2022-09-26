package ca.ulaval.glo4003.injection.domain.clazz;

import ca.ulaval.glo4003.injection.domain.annotation.Component;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Parameter;
import java.util.Arrays;
import java.util.List;

public class InjectionFactory {
	private final Class<?> factoryClazz;

	public InjectionFactory(Class<?> factoryClazz) {
		this.factoryClazz = factoryClazz;
	}

	public List<Method> methodGeneratingComponents() {
		return Arrays.stream(factoryClazz.getDeclaredMethods())
				.filter(method -> method.isAnnotationPresent(
						Component.class))
				.toList();
	}

	public List<Autowired> autowiredArgsForMethod(Method method) {
		return Arrays.stream(method.getParameters()).map(this::toAutowired)
				.toList();
	}

	private Autowired toAutowired(Parameter parameter) {
		return new Autowired(parameter.getType(), parameter.getAnnotation(
				ca.ulaval.glo4003.injection.domain.annotation.Autowired.class));
	}

	public Object getFactoryInstance()
			throws NoSuchMethodException, InvocationTargetException, InstantiationException, IllegalAccessException {
		return factoryClazz.getDeclaredConstructor().newInstance();
	}
}


