package ca.ulaval.glo4003.injection.domain.algo;

import ca.ulaval.glo4003.injection.domain.clazz.component.Component;

import java.util.List;

public interface DependencySorter {
	List<Component> sort(List<Component> components);

}
