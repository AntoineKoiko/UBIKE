package ca.ulaval.glo4003.injection.domain;

import ca.ulaval.glo4003.exception.domain.AppContextErrorException;

import java.util.List;

public class AppServiceLocator {
	private final List<Object> contextObjects;

	public AppServiceLocator(List<Object> contextObjects) {
		this.contextObjects = contextObjects;
	}

	public <E> E fetchContextSingleton(Class<E> target) throws AppContextErrorException {
		List<E> foundContextObjects = fetchContextList(target, true);
		if (foundContextObjects.size() > 1) {
			throw new AppContextErrorException(
					String.format("Multiple instances of %s in %s", target.getName(), this.getClass().getName()));
		} else {
			return foundContextObjects.get(0);
		}
	}

	public <E> List<E> fetchContextList(Class<E> target, boolean withItems) throws AppContextErrorException {
		List<E> foundContextObjects = contextObjects.stream().filter(target::isInstance).map(target::cast).toList();
		if (foundContextObjects.isEmpty() && withItems) {
			throw new AppContextErrorException(
					String.format("expected to found %s, got no instances in %s", target.getName(),
							this.getClass().getName()));
		}
		return foundContextObjects;
	}

	public void addToContext(List<Object> objects) {
		this.contextObjects.addAll(objects);
	}

	public List<Object> getContextObjects() {
		return contextObjects;
	}
}
