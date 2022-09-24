package ca.ulaval.glo4003.injection.domain;

import ca.ulaval.glo4003.exception.domain.AppContextErrorException;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

public class SingletonInjectionContext {
	private final Map<ComponentClazz, List<AutowiredClazz>> dependencies;
	private final Map<AutowiredClazz, ComponentClazz> singletonAssignation;

	public SingletonInjectionContext(Map<ComponentClazz, List<AutowiredClazz>> dependencies) {
		this.dependencies = dependencies;
		this.singletonAssignation =
				assignAutowiredClazzToComponentClazz(dependencies);
	}

	private Map<AutowiredClazz, ComponentClazz> assignAutowiredClazzToComponentClazz(
			Map<ComponentClazz, List<AutowiredClazz>> dependencies) {
		return dependencies.values().stream().flatMap(List::stream).distinct()
				.collect(Collectors.toMap(Function.identity(),
						autowiredClazz -> Optional.ofNullable(autowiredClazz.toComponents(dependencies.keySet()))
								.orElseThrow(RuntimeException::new)));
	}

	public Map<ComponentClazz, List<AutowiredClazz>> getComponentLoadOrderWithDependencies(
			CallBackChecker callBackChecker)
			throws AppContextErrorException {
		List<ComponentClazz> componentLoadOrder = new ArrayList<>(dependencies.keySet());
		Map<ComponentClazz, Boolean> componentLoadOrderStatus = componentLoadOrder.stream().collect(
				Collectors.toMap(aClazz -> aClazz, aClazz -> false));
		sortByDependencies(componentLoadOrder, componentLoadOrderStatus, callBackChecker);
		return componentLoadOrder.stream()
				.collect(Collectors.toMap(Function.identity(), dependencies::get,
						(u, v) -> u, LinkedHashMap::new));
	}

	private void sortByDependencies(List<ComponentClazz> componentLoadOrder,
	                                Map<ComponentClazz, Boolean> componentLoadOrderStatus,
	                                CallBackChecker callBackChecker)
			throws AppContextErrorException {
		ComponentClazz componentToOrder = computeNextComponentToOrder(componentLoadOrderStatus);
		if (Objects.nonNull(componentToOrder)) {
			callBackChecker.addClazzCallBack(componentToOrder.getComponentClazz());
			moveBackDependencies(componentLoadOrder, componentLoadOrderStatus, componentToOrder);
			componentLoadOrderStatus.replace(componentToOrder, true);
			sortByDependencies(componentLoadOrder, componentLoadOrderStatus, callBackChecker);
		}
	}

	private void moveBackDependencies(List<ComponentClazz> componentLoadOrder,
	                                  Map<ComponentClazz, Boolean> componentLoadOrderStatus,
	                                  ComponentClazz componentToOrder) {
		List<ComponentClazz> neededComponents = computeComponentNeededForComponent(componentToOrder);
		int componentToOrderIndex = componentLoadOrder.indexOf(componentToOrder);
		List<ComponentClazz> unorderedNeededComponents = componentLoadOrder.stream()
				.filter(neededComponents::contains)
				.filter(componentClazz -> componentLoadOrder.indexOf(componentClazz) > componentToOrderIndex).toList();
		unorderedNeededComponents.forEach(unorderedNeededComponent -> {
			componentLoadOrder.remove(unorderedNeededComponent);
			componentLoadOrder.add(componentToOrderIndex, unorderedNeededComponent);
			componentLoadOrderStatus.replace(unorderedNeededComponent, false);
		});
	}

	private List<ComponentClazz> computeComponentNeededForComponent(ComponentClazz componentToOrder) {
		return dependencies.get(componentToOrder).stream().map(singletonAssignation::get).toList();
	}

	private ComponentClazz computeNextComponentToOrder(Map<ComponentClazz, Boolean> componentLoadOrderStatus) {
		return dependencies.keySet().stream()
				.filter(clazz -> !componentLoadOrderStatus.get(clazz))
				.findFirst().orElse(null);
	}
}
