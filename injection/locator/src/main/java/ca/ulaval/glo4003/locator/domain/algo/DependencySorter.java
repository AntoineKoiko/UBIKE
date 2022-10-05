package ca.ulaval.glo4003.locator.domain.algo;

import ca.ulaval.glo4003.locator.domain.clazz.component.Component;

import java.util.List;

public interface DependencySorter {
	List<Component> sort(List<Component> components);

}
