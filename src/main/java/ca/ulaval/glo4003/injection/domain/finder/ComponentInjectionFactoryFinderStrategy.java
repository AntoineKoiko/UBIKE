package ca.ulaval.glo4003.injection.domain.finder;

import ca.ulaval.glo4003.injection.domain.clazz.Component;
import ca.ulaval.glo4003.injection.domain.clazz.InjectionFactory;
import ca.ulaval.glo4003.injection.domain.clazz.PackageClazzes;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class ComponentInjectionFactoryFinderStrategy implements ComponentFinderStrategy {
	@Override
	public Set<Component> findComponents(PackageClazzes packageClazzes) {
		List<Component> components =
				packageClazzes.findAnnotatedClazzes(
								ca.ulaval.glo4003.injection.domain.annotation.InjectionFactory.class).stream().map(
								InjectionFactory::new)
						.map(InjectionFactory::findGeneratedComponents).flatMap(List::stream).toList();
		validateDuplicate(components);
		return new HashSet<>(components);
	}


}
