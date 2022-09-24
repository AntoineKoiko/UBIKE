package ca.ulaval.glo4003.injection.algo;

import ca.ulaval.glo4003.exception.domain.AppContextErrorException;
import ca.ulaval.glo4003.injection.domain.algo.DependencySorter;
import ca.ulaval.glo4003.injection.domain.clazz.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

public class DependencySorterImpl implements DependencySorter {

	private final CallBackChecker callBackChecker;

	public DependencySorterImpl(CallBackChecker callBackChecker) {
		this.callBackChecker = callBackChecker;
	}

	@Override
	public List<Component> sort(List<Component> components) throws AppContextErrorException {
		callBackChecker.clearCallBacks();
		List<Component> orderedComponents = new ArrayList<>(components);
		sortByDependencies(orderedComponents, components.stream().collect(
				Collectors.toMap(aClazz -> aClazz, aClazz -> false)));
		return orderedComponents;
	}

	private void sortByDependencies(List<Component> orderedComponents,
	                                Map<Component, Boolean> componentLoadOrderStatus)
			throws AppContextErrorException {
		Component componentToOrder =
				computeNextComponentToOrder(orderedComponents, componentLoadOrderStatus);
		if (Objects.nonNull(componentToOrder)) {
			callBackChecker.addClazzCallBack(componentToOrder.getComponentClazz());
			moveBackDependencies(orderedComponents, componentLoadOrderStatus, componentToOrder);
			componentLoadOrderStatus.replace(componentToOrder, true);
			sortByDependencies(orderedComponents, componentLoadOrderStatus);
		}
	}

	private void moveBackDependencies(List<Component> orderedComponents,
	                                  Map<Component, Boolean> componentLoadOrderStatus,
	                                  Component componentToOrder) {
		List<Component> neededComponents =
				computeComponentNeededForComponent(orderedComponents, componentToOrder);
		int componentToOrderIndex = orderedComponents.indexOf(componentToOrder);
		List<Component> unorderedNeededComponents = orderedComponents.stream()
				.filter(neededComponents::contains)
				.filter(componentClazz -> orderedComponents.indexOf(componentClazz) > componentToOrderIndex)
				.toList();
		unorderedNeededComponents.forEach(unorderedNeededComponent -> {
			orderedComponents.remove(unorderedNeededComponent);
			orderedComponents.add(componentToOrderIndex, unorderedNeededComponent);
			componentLoadOrderStatus.replace(unorderedNeededComponent, false);
		});
	}

	private List<Component> computeComponentNeededForComponent(List<Component> orderedComponents,
	                                                           Component componentToOrder) {
		List<Component> componentWithoutSelf =
				new ArrayList<>(orderedComponents);
		componentWithoutSelf.remove(componentToOrder);
		return componentToOrder.getAutowires().stream()
				.map(autowiredClazz -> autowiredClazz.toComponent(componentWithoutSelf)).toList();
	}

	private Component computeNextComponentToOrder(List<Component> orderedComponents,
	                                              Map<Component, Boolean> componentLoadOrderStatus) {
		return orderedComponents.stream()
				.filter(clazz -> !componentLoadOrderStatus.get(clazz))
				.findFirst().orElse(null);
	}


}
