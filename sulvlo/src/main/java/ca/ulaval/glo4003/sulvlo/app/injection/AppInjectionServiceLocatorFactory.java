package ca.ulaval.glo4003.sulvlo.app.injection;


import ca.ulaval.glo4003.locator.algo.CallBackChecker;
import ca.ulaval.glo4003.locator.algo.DependencySorterImpl;
import ca.ulaval.glo4003.locator.domain.InjectionServiceLocator;
import ca.ulaval.glo4003.locator.domain.finder.ComponentConstructorFinder;
import ca.ulaval.glo4003.locator.domain.finder.ComponentFinderTemplate;
import ca.ulaval.glo4003.locator.domain.finder.ComponentInjectionFactoryFinder;
import ca.ulaval.glo4003.locator.service.InjectionServiceLocatorFactory;

import java.util.Arrays;
import java.util.List;

public class AppInjectionServiceLocatorFactory {
	private static final String ROOT_PKG_NAME = "ca.ulaval.glo4003";

	public InjectionServiceLocator createServiceLocator() {
		CallBackChecker callBackChecker = new CallBackChecker();
		DependencySorterImpl dependencySorter = new DependencySorterImpl(callBackChecker);
		InjectionServiceLocatorFactory injectionServiceLocatorFactory = getInjectionServiceLocatorFactory();
		return injectionServiceLocatorFactory.extractInjectionContext(
				ROOT_PKG_NAME, dependencySorter);
	}

	private InjectionServiceLocatorFactory getInjectionServiceLocatorFactory() {
		List<ComponentFinderTemplate> componentFinderTemplates = Arrays.asList(new ComponentConstructorFinder(),
				new ComponentInjectionFactoryFinder());
		return new InjectionServiceLocatorFactory(componentFinderTemplates);
	}
}
