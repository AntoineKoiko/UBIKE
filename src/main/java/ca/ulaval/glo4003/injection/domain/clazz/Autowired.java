package ca.ulaval.glo4003.injection.domain.clazz;

import java.lang.reflect.Parameter;
import java.util.List;
import java.util.Optional;

public class Autowired {
	private final Class<?> autowiredClazz;
	private final String name;

	public Autowired(Class<?> autowiredClazz, String name) {
		this.autowiredClazz = autowiredClazz;
		this.name = name;
	}

	public Component toComponent(List<Component> components) {
		return components.stream().filter(this::canBe).findFirst().orElseThrow(
				() -> new RuntimeException(String.format("Cannot find any component for autowired %s", name)));
	}

	public boolean canBe(Component component) {
		return component.sameName(name) && component.implement(autowiredClazz);
	}

	public Class<?> getAutowiredClazz() {
		return autowiredClazz;
	}

	public boolean canBe(Parameter parameter) {
		return parameter.getType().isInstance(this.autowiredClazz) &&
				sameName(parameter.getAnnotation(ca.ulaval.glo4003.injection.domain.annotation.Autowired.class)
						.uniqueName());
	}

	public boolean sameName(String otherName) {
		return Optional.ofNullable(name).filter(val -> !otherName.isBlank()).filter(val -> val.equals(otherName))
				.isPresent();
	}
}
