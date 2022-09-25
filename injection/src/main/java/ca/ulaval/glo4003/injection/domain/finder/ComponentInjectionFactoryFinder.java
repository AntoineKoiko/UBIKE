package ca.ulaval.glo4003.injection.domain.finder;

import ca.ulaval.glo4003.injection.domain.annotation.InjectionFactory;
import ca.ulaval.glo4003.injection.domain.clazz.PackageClazzes;
import ca.ulaval.glo4003.injection.domain.clazz.component.Component;
import ca.ulaval.glo4003.injection.domain.clazz.component.MethodComponent;

import java.lang.reflect.Method;
import java.util.List;

public class ComponentInjectionFactoryFinder extends ComponentFinderTemplate {
	@Override
	public List<Component> findComponentsList(PackageClazzes packageClazzes) {
		return packageClazzes.findAnnotatedClazzes(
						InjectionFactory.class).stream().map(
						ca.ulaval.glo4003.injection.domain.clazz.InjectionFactory::new)
				.map(injectionFactory -> injectionFactory.methodGeneratingComponents().stream()
						.map(method -> toMethodComponent(method,
								injectionFactory)).toList())
				.flatMap(List::stream)
				.map(Component.class::cast)
				.toList();
	}

	private MethodComponent toMethodComponent(Method method,
	                                          ca.ulaval.glo4003.injection.domain.clazz.InjectionFactory injectionFactory) {
		return new MethodComponent(method.getReturnType(), injectionFactory,
				method.getAnnotation(ca.ulaval.glo4003.injection.domain.annotation.Component.class)
						.uniqueName(), method);
	}

}
