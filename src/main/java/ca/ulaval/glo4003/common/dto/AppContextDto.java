package ca.ulaval.glo4003.common.dto;

import java.util.List;

public class AppContextDto {
	private final List<Object> contextObjects;

	public AppContextDto(List<Object> contextObjects) {
		this.contextObjects = contextObjects;
	}

	public <E> List<E> fetchContextList(Class<E> target) {
		return contextObjects.stream().filter(target::isInstance).map(target::cast).toList();
	}

	public <E> E fetchContextSingleton(Class<E> target) {
		return contextObjects.stream().filter(target::isInstance).map(target::cast).findFirst().orElseThrow();
	}

	public void addToContext(List<Object> objects) {
		this.contextObjects.addAll(objects);
	}
}
