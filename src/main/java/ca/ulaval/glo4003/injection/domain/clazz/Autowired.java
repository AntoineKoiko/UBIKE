package ca.ulaval.glo4003.injection.domain.clazz;

import java.util.List;
import java.util.Objects;
import java.util.Optional;

public class Autowired {
	private final Class<?> autowiredClazz;
	private final String uniqueName;

	public Autowired(Class<?> autowiredClazz, String uniqueName) {
		this.autowiredClazz = autowiredClazz;
		this.uniqueName = Optional.ofNullable(uniqueName).filter(val -> !val.isBlank()).orElse(null);
	}

	public Component toComponent(List<Component> components) {
		List<Component> componentCandidates = components.stream()
				.filter(componentClazz -> componentClazz.implement(autowiredClazz))
				.toList();
		return componentCandidates.stream().filter(component -> component.getUniqueName().equals(uniqueName))
				.findFirst().orElseGet(() -> componentCandidates.stream().findAny().orElseThrow());
	}

	public Class<?> getAutowiredClazz() {
		return autowiredClazz;
	}

	public boolean canBe(Component component) {
		if (Objects.isNull(uniqueName)) {
			return component.implement(autowiredClazz);
		} else {
			return component.getUniqueName().equals(uniqueName);
		}
	}
}
