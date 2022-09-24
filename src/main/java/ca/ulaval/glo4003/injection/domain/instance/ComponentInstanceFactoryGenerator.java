package ca.ulaval.glo4003.injection.domain.instance;

import ca.ulaval.glo4003.injection.domain.clazz.Component;

public class ComponentInstanceFactoryGenerator {
	public ComponentInstanceFactory createComponentInstanceFactory(Component component) {
		if (component.usingFactory()) {
			return new ComponentInstanceMethodFactory();
		} else if (component.usingConstructor()) {
			return new ComponentInstanceConstructorFactory();
		} else {
			throw new RuntimeException("no ComponentInstanceFactory defined for component");
		}
	}
}
