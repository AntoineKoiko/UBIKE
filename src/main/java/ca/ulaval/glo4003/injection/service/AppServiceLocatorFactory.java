package ca.ulaval.glo4003.injection.service;

import ca.ulaval.glo4003.injection.domain.AppServiceLocator;
import ca.ulaval.glo4003.exception.domain.AppContextErrorException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.ArrayList;

public class AppServiceLocatorFactory {
	private static final Logger LOGGER = LoggerFactory.getLogger(AppServiceLocatorFactory.class);

	private final ComponentFactory componentFactory;

	public AppServiceLocatorFactory(ComponentFactory componentFactory) {
		this.componentFactory = componentFactory;
	}

	public AppServiceLocator createAppContext(String rootPkgName) throws AppContextErrorException {
		AppServiceLocator appServiceLocator = new AppServiceLocator(new ArrayList<>());
		appServiceLocator.addToContext(componentFactory.createComponents(rootPkgName));
		LOGGER.info("registered following Components {}", appServiceLocator.getContextObjects().toString());
		return appServiceLocator;
	}
}
