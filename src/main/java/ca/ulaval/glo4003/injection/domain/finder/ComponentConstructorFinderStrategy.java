package ca.ulaval.glo4003.injection.domain.finder;

import ca.ulaval.glo4003.injection.domain.clazz.Component;
import ca.ulaval.glo4003.injection.domain.clazz.PackageClazzes;
import ca.ulaval.glo4003.injection.domain.clazz.TypeComponent;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class ComponentConstructorFinderStrategy implements ComponentFinderStrategy {

	@Override
	public Set<Component> findComponents(PackageClazzes packageClazzes) {
		List<Component> components = packageClazzes.findAnnotatedClazzes(
						ca.ulaval.glo4003.injection.domain.annotation.Component.class).stream()
				.map(this::toComponent).toList();
		validateDuplicate(components);
		return new HashSet<>(components);
	}

	private Component toComponent(Class<?> clazz) {
		return new TypeComponent(clazz,
				clazz.getAnnotation(ca.ulaval.glo4003.injection.domain.annotation.Component.class).uniqueName());
	}
}
