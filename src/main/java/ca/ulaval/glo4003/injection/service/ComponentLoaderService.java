package ca.ulaval.glo4003.injection.service;

import ca.ulaval.glo4003.exception.domain.AppContextErrorException;
import ca.ulaval.glo4003.injection.domain.InjectionServiceLocator;
import ca.ulaval.glo4003.injection.domain.clazz.Component;

public class ComponentLoaderService {

	public void loadInjectionContext(InjectionServiceLocator injectionServiceLocator) throws AppContextErrorException {
		for (Component component : injectionServiceLocator.clazzToLoad()) {
			injectionServiceLocator.addInstance(
					component.instantiate(injectionServiceLocator.loadedDependenciesFor(component)), component);
		}
	}
}
