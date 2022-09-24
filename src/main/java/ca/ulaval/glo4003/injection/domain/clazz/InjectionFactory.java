package ca.ulaval.glo4003.injection.domain.clazz;

import ca.ulaval.glo4003.common.domain.util.MethodUtil;

import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class InjectionFactory {
	private final Class<?> factoryClazz;

	public InjectionFactory(Class<?> factoryClazz) {
		this.factoryClazz = factoryClazz;
	}

	public List<Component> findGeneratedComponents() {
		return MethodUtil.findMethods(factoryClazz, ca.ulaval.glo4003.injection.domain.annotation.Component.class)
				.stream()
				.map(method -> new Component(method.getReturnType(),
						getAutowiredArgs(method), factoryClazz,
						method.getAnnotation(ca.ulaval.glo4003.injection.domain.annotation.Component.class)
								.uniqueName()))
				.toList();
	}

	private List<Autowired> getAutowiredArgs(Method method) {
		return Arrays.stream(method.getParameters()).map(parameter -> new Autowired(parameter.getType(),
						Optional.ofNullable(parameter.getAnnotation(
								ca.ulaval.glo4003.injection.domain.annotation.Autowired.class)).map(
								ca.ulaval.glo4003.injection.domain.annotation.Autowired::uniqueName).orElse(null)))
				.toList();
	}
}


