package ca.ulaval.glo4003.injection.service;

import ca.ulaval.glo4003.exception.domain.AppContextErrorException;
import ca.ulaval.glo4003.injection.algo.CallBackChecker;
import ca.ulaval.glo4003.injection.algo.DependencySorterImpl;
import ca.ulaval.glo4003.injection.domain.InjectionServiceLocator;
import ca.ulaval.glo4003.injection.domain.clazz.Component;
import ca.ulaval.glo4003.injection.domain.clazz.PackageClazzes;
import ca.ulaval.glo4003.injection.domain.finder.ComponentFinderStrategy;

import java.io.IOException;
import java.util.List;
import java.util.Set;

public class InjectionServiceLocatorFactory {

	private final List<ComponentFinderStrategy> generatedComponentStrategies;

	public InjectionServiceLocatorFactory(List<ComponentFinderStrategy> generatedComponentStrategies) {
		this.generatedComponentStrategies = generatedComponentStrategies;
	}

	public InjectionServiceLocator extractInjectionContext(String rootPkgName) throws AppContextErrorException {
		try {
			PackageClazzes packageClazzes = new PackageClazzes(rootPkgName);
			List<Component> components =
					generatedComponentStrategies.stream().map(strategy -> strategy.findComponents(packageClazzes))
							.flatMap(Set::stream).toList();
			return new InjectionServiceLocator(new DependencySorterImpl(new CallBackChecker()), components);
		} catch (IOException e) {
			throw new AppContextErrorException(String.format("Could not find classes in package %s", rootPkgName));
		}
	}
}
