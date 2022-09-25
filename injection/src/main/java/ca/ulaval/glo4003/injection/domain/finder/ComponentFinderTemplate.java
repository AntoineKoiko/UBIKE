package ca.ulaval.glo4003.injection.domain.finder;

import ca.ulaval.glo4003.injection.domain.clazz.PackageClazzes;
import ca.ulaval.glo4003.injection.domain.clazz.component.Component;

import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public abstract class ComponentFinderTemplate {
	public final Set<Component> findComponents(PackageClazzes packageClazzes) {
		List<Component> components = findComponentsList(packageClazzes);
		validateDuplicate(components);
		return new HashSet<>(components);
	}

	protected abstract List<Component> findComponentsList(PackageClazzes packageClazzes);


	protected void validateDuplicate(List<Component> components) {
		List<String> duplicateComponentClazz = components.stream().distinct()
				.filter(i -> Collections.frequency(components, i) > 1)
				.collect(Collectors.toSet()).stream().map(Component::getName).toList();
		if (!duplicateComponentClazz.isEmpty()) {
			throw new RuntimeException(String.format("Duplicate components for %s", duplicateComponentClazz));
		}
	}
}
