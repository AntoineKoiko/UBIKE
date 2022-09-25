package ca.ulaval.glo4003.injection.service;

import ca.ulaval.glo4003.injection.domain.InjectionServiceLocator;
import ca.ulaval.glo4003.injection.domain.algo.DependencySorter;
import ca.ulaval.glo4003.injection.domain.clazz.PackageClazzes;
import ca.ulaval.glo4003.injection.domain.clazz.component.Component;
import ca.ulaval.glo4003.injection.domain.finder.ComponentFinderTemplate;

import java.io.IOException;
import java.util.List;
import java.util.Set;

public class InjectionServiceLocatorFactory {

	private final List<ComponentFinderTemplate> generatedComponentStrategies;

	public InjectionServiceLocatorFactory(List<ComponentFinderTemplate> generatedComponentStrategies) {
		this.generatedComponentStrategies = generatedComponentStrategies;
	}

	public InjectionServiceLocator extractInjectionContext(String rootPkgName, DependencySorter dependencySorter) {
		try {
			PackageClazzes packageClazzes = new PackageClazzes(rootPkgName);
			List<Component> components =
					generatedComponentStrategies.stream().map(strategy -> strategy.findComponents(packageClazzes))
							.flatMap(Set::stream).toList();
			return new InjectionServiceLocator(dependencySorter, components);
		} catch (IOException e) {
			throw new RuntimeException(String.format("Could not find classes in package %s", rootPkgName));
		}
	}
}
