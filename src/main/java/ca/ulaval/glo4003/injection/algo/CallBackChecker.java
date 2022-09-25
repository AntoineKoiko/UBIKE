package ca.ulaval.glo4003.injection.algo;

import ca.ulaval.glo4003.exception.domain.AppContextErrorException;

import java.util.ArrayList;
import java.util.List;

public class CallBackChecker {

	private final List<Class<?>> callback = new ArrayList<>();

	public void addClazzCallBack(Class<?> clazz) throws AppContextErrorException {
		callback.add(clazz);
		checkCallBacksLoop();
	}

	private void checkCallBacksLoop() throws AppContextErrorException {
		if (callback.size() > 4) {
			Class<?> newItem = callback.get(callback.size() - 1);
			Class<?> lastItem = callback.get(callback.size() - 2);
			Class<?> oldNewItem = callback.get(callback.size() - 3);
			Class<?> oldLastItem = callback.get(callback.size() - 4);
			if (newItem.equals(oldNewItem) && lastItem.equals(oldLastItem)) {
				throw new AppContextErrorException(String.format("circular dep with %s and %s", newItem, lastItem));
			}
		}
	}

	public void clearCallBacks() {
		callback.clear();
	}
}
