package ca.ulaval.glo4003.injection.domain.finder;

import ca.ulaval.glo4003.injection.domain.annotation.InjectionFactory;
import ca.ulaval.glo4003.injection.domain.clazz.Component;
import ca.ulaval.glo4003.injection.domain.clazz.MethodComponent;
import ca.ulaval.glo4003.injection.domain.clazz.PackageClazzes;

import java.lang.reflect.Method;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class ComponentInjectionFactoryFinderStrategy implements ComponentFinderStrategy {
	@Override
	public Set<Component> findComponents(PackageClazzes packageClazzes) {
		List<Component> components =
				packageClazzes.findAnnotatedClazzes(
								InjectionFactory.class).stream().map(
								ca.ulaval.glo4003.injection.domain.clazz.InjectionFactory::new)
						.map(injectionFactory -> injectionFactory.methodGeneratingComponents().stream()
								.map(method -> toMethodComponent(method,
										injectionFactory)).toList())
						.flatMap(List::stream)
						.map(Component.class::cast)
						.toList();
		validateDuplicate(components);
		return new HashSet<>(components);
	}

	private MethodComponent toMethodComponent(Method method,
	                                          ca.ulaval.glo4003.injection.domain.clazz.InjectionFactory injectionFactory) {
		return new MethodComponent(method.getReturnType(), injectionFactory,
				method.getAnnotation(ca.ulaval.glo4003.injection.domain.annotation.Component.class)
						.uniqueName(), method);
	}

}
