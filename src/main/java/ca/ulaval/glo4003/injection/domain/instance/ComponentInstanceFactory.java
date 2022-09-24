package ca.ulaval.glo4003.injection.domain.instance;

import ca.ulaval.glo4003.exception.domain.AppContextErrorException;
import ca.ulaval.glo4003.injection.domain.InjectionServiceLocator;
import ca.ulaval.glo4003.injection.domain.clazz.Component;


public interface ComponentInstanceFactory {
	Object instantiate(Component component, InjectionServiceLocator injectionServiceLocator)
			throws AppContextErrorException;
}
