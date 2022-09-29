package ca.ulaval.glo4003.jetty_resource_register.domain;

import ca.ulaval.glo4003.locator.domain.InjectionServiceLocator;
import ca.ulaval.glo4003.locator.domain.clazz.component.Component;

import java.util.List;

public class ResourceFinder {

	public List<Component> findResources(InjectionServiceLocator injectionServiceLocator) {
		return injectionServiceLocator.clazzToLoad().stream()
				.filter(component -> component.hasAnnotation(
						Register.class)).toList();
	}
}
