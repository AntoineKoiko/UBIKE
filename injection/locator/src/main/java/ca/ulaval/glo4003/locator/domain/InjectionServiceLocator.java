package ca.ulaval.glo4003.locator.domain;

import ca.ulaval.glo4003.locator.domain.algo.DependencySorter;
import ca.ulaval.glo4003.locator.domain.clazz.component.Component;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

public class InjectionServiceLocator {
	private static final Logger LOGGER = LoggerFactory.getLogger(InjectionServiceLocator.class);
	private final List<Component> components;
	private final Map<Component, Object> loadedInstances;

	public InjectionServiceLocator(DependencySorter dependencySorter, List<Component> components) {
		this.components = dependencySorter.sort(components);
		loadedInstances = new HashMap<>();
	}

	public Object dependencyFor(Component component) {
		return Optional.ofNullable(loadedInstances.get(component)).orElseThrow(() -> new RuntimeException(
				String.format("Could not find dependency for name %s", component.getName())));
	}

	public <E> E dependencyFor(Class<E> clazz) {
		return loadedInstances.entrySet().stream()
				.filter(entry -> clazz.isAssignableFrom(entry.getKey().getReflectiveClazz().getClazz()))
				.map(Map.Entry::getValue)
				.filter(clazz::isInstance)
				.map(clazz::cast)
				.findFirst().orElseThrow(
						() -> new RuntimeException(
								String.format("Could not find dependency for %s make sure it is a Component", clazz)));
	}

	public void loadDependencies() {
		for (Component component : this.clazzToLoad()) {
			this.addInstance(
					component.instantiate(this.loadDependenciesFor(component)), component);
		}
	}

	public List<Component> clazzToLoad() {
		return components;
	}

	public void addInstance(Object instance, Component component) {
		Optional.ofNullable(loadedInstances.put(component, instance)).ifPresent(val -> {
			throw new RuntimeException(String.format("2 components instance for %s", component.getName()));
		});
		LOGGER.info("Registered - {} with {}", component.getName(), instance);
	}

	private Map<Component, Object> loadDependenciesFor(Component component) {
		return loadedInstances.entrySet().stream().filter(entry -> component.canUse(entry.getKey()))
				.collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue));
	}

}
