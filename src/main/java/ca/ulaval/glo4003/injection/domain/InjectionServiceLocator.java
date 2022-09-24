package ca.ulaval.glo4003.injection.domain;

import ca.ulaval.glo4003.exception.domain.AppContextErrorException;
import ca.ulaval.glo4003.injection.domain.algo.DependencySorter;
import ca.ulaval.glo4003.injection.domain.clazz.Autowired;
import ca.ulaval.glo4003.injection.domain.clazz.Component;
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

	public InjectionServiceLocator(DependencySorter dependencySorter, List<Component> components)
			throws AppContextErrorException {
		this.components = dependencySorter.sort(components);
		loadedInstances = new HashMap<>();
	}


	public List<Class<?>> dependenciesFor(Component component) {
		return component.getAutowires().stream().map(Autowired::getAutowiredClazz).collect(
				Collectors.toList());
	}


	public <E> E dependenciesFor(Class<E> clazz) throws AppContextErrorException {
		return loadedInstances.entrySet().stream()
				.filter(entry -> clazz.isAssignableFrom(entry.getKey().getComponentClazz()))
				.map(Map.Entry::getValue)
				.filter(clazz::isInstance)
				.map(clazz::cast)
				.findFirst().orElseThrow(
						() -> new AppContextErrorException(String.format("Could not find dependency for %s", clazz)));
	}

	public List<Object> loadedDependenciesFor(Component component) {
		return loadedInstances.entrySet().stream().filter(entry -> component.canUse(entry.getKey()))
				.map(Map.Entry::getValue).toList();
	}

	public List<Component> clazzToLoad() {
		return components;
	}

	public List<Object> getLoadedInstances() {
		return loadedInstances.values().stream().toList();
	}

	public void addInstance(Object instance, Component component) {
		Optional.ofNullable(loadedInstances.put(component, instance)).ifPresent(val -> {
			throw new RuntimeException(String.format("2 components instance for %s", component.getUniqueName()));
		});
		LOGGER.info("Registered - {} with {}", component.getUniqueName(), instance);
	}

}
