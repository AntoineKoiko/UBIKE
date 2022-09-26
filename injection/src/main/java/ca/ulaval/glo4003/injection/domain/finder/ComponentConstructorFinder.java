package ca.ulaval.glo4003.injection.domain.finder;

import ca.ulaval.glo4003.injection.domain.clazz.PackageClazzes;
import ca.ulaval.glo4003.injection.domain.clazz.component.Component;
import ca.ulaval.glo4003.injection.domain.clazz.component.TypeComponent;

import java.util.List;

public class ComponentConstructorFinder extends ComponentFinderTemplate {

	@Override
	public List<Component> findComponentsList(PackageClazzes packageClazzes) {
		return packageClazzes.findAnnotatedClazzes(
						ca.ulaval.glo4003.injection.domain.annotation.Component.class).stream()
				.map(this::toComponent).toList();
	}

	private Component toComponent(Class<?> clazz) {
		return new TypeComponent(clazz,
				clazz.getAnnotation(ca.ulaval.glo4003.injection.domain.annotation.Component.class).uniqueName());
	}
}
