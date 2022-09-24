package ca.ulaval.glo4003.injection.domain.finder;

import ca.ulaval.glo4003.injection.domain.clazz.Component;
import ca.ulaval.glo4003.injection.domain.clazz.PackageClazzes;

import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public interface ComponentFinderStrategy {
	Set<Component> findComponents(PackageClazzes packageClazzes);

	default void validateDuplicate(List<Component> components) {
		List<String> duplicateComponentClazz = components.stream().distinct()
				.filter(i -> Collections.frequency(components, i) > 1)
				.collect(Collectors.toSet()).stream().map(Component::getUniqueName).toList();
		if (duplicateComponentClazz.size() > 1) {
			throw new RuntimeException(String.format("Duplicate components for %s", duplicateComponentClazz));
		}
	}
}
