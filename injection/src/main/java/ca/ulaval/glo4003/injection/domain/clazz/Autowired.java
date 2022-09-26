package ca.ulaval.glo4003.injection.domain.clazz;

import ca.ulaval.glo4003.injection.domain.clazz.component.Component;

import java.util.List;

public class Autowired {
	private final Class<?> autowiredClazz;
	private final String name;

	public Autowired(Class<?> autowiredClazz,
	                 ca.ulaval.glo4003.injection.domain.annotation.Autowired autowiredAnnotation) {
		this.autowiredClazz = autowiredClazz;
		this.name = autowiredAnnotation.uniqueName();
	}

	public Component toComponent(List<Component> components) {
		return components.stream().filter(this::canBe).findFirst().orElseThrow(
				() -> new RuntimeException(String.format("Cannot find any component for autowired %s", name)));
	}

	public boolean canBe(Component component) {
		return component.sameName(name) && component.implement(autowiredClazz);
	}
}
