package ca.ulaval.glo4003.injection.service;

import ca.ulaval.glo4003.exception.domain.AppContextErrorException;
import ca.ulaval.glo4003.injection.domain.AutowiredClazz;
import ca.ulaval.glo4003.injection.domain.CallBackChecker;
import ca.ulaval.glo4003.injection.domain.ComponentClazz;
import ca.ulaval.glo4003.injection.domain.SingletonInjectionContext;

import java.util.List;
import java.util.Map;

public class ComponentFactory {
	private final ComponentFinderService componentFinderService;
	private final ComponentLoaderService componentLoaderService;

	public ComponentFactory(ComponentFinderService componentFinderService,
	                        ComponentLoaderService componentLoaderService) {
		this.componentFinderService = componentFinderService;
		this.componentLoaderService = componentLoaderService;
	}

	public List<Object> createComponents(String rootPkgName) throws AppContextErrorException {
		SingletonInjectionContext singletonInjectionContext =
				componentFinderService.findComponentInstances(rootPkgName);
		Map<ComponentClazz, List<AutowiredClazz>> componentClazzOrderedWithDependencies =
				singletonInjectionContext.getComponentLoadOrderWithDependencies(new CallBackChecker());
		return componentLoaderService.loadComponents(componentClazzOrderedWithDependencies);
	}
}
