package ca.ulaval.glo4003.injection.domain.finder;

import ca.ulaval.glo4003.injection.domain.clazz.Component;
import ca.ulaval.glo4003.injection.domain.clazz.PackageClazzes;

import java.lang.annotation.ElementType;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class ComponentConstructorFinderStrategy implements ComponentFinderStrategy {

	@Override
	public Set<Component> findComponents(PackageClazzes packageClazzes) {
		List<Component> components = packageClazzes.findAnnotatedClazzes(
						ca.ulaval.glo4003.injection.domain.annotation.Component.class).stream()
				.map(clazz -> new Component(clazz, ElementType.TYPE,
						clazz.getAnnotation(ca.ulaval.glo4003.injection.domain.annotation.Component.class)
								.uniqueName())).toList();
		validateDuplicate(components);
		return new HashSet<>(components);
	}
}
