package ca.ulaval.glo4003.injection.service;

import ca.ulaval.glo4003.exception.domain.AppContextErrorException;
import ca.ulaval.glo4003.injection.domain.InjectionServiceLocator;
import ca.ulaval.glo4003.injection.domain.clazz.Component;
import ca.ulaval.glo4003.injection.domain.instance.ComponentInstanceFactoryGenerator;

public class ComponentLoaderService {

	private final ComponentInstanceFactoryGenerator componentInstanceFactoryGenerator;

	public ComponentLoaderService(ComponentInstanceFactoryGenerator componentInstanceFactoryGenerator) {
		this.componentInstanceFactoryGenerator = componentInstanceFactoryGenerator;
	}

	public void loadInjectionContext(InjectionServiceLocator injectionServiceLocator) throws AppContextErrorException {
		for (Component component : injectionServiceLocator.clazzToLoad()) {
			injectionServiceLocator.addInstance(
					componentInstanceFactoryGenerator.createComponentInstanceFactory(component).instantiate(component,
							injectionServiceLocator), component);
		}
	}
}
