package ca.ulaval.glo4003.user.http;

import ca.ulaval.glo4003.injection.domain.AppServiceLocator;
import ca.ulaval.glo4003.exception.domain.AppContextErrorException;
import ca.ulaval.glo4003.user.api.UserAssembler;
import ca.ulaval.glo4003.user.service.UserService;
import org.glassfish.hk2.utilities.binding.AbstractBinder;
import org.glassfish.jersey.server.ResourceConfig;

public class UserResourceConfig extends ResourceConfig {
	private static final String SRC_PACKAGE = "ca.ulaval.glo4003.user";


	public UserResourceConfig(ResourceConfig original, AppServiceLocator appServiceLocator)
			throws AppContextErrorException {
		super(original);
		registerContext(appServiceLocator);
		registerContext(appServiceLocator);
	}

	public UserResourceConfig(AppServiceLocator appServiceLocator) throws AppContextErrorException {
		registerContext(appServiceLocator);
	}

	private void registerContext(AppServiceLocator appServiceLocator) throws AppContextErrorException {
		this.packages(SRC_PACKAGE);
		this.registerUser(appServiceLocator);
		this.getResources();
	}

	private void registerUser(AppServiceLocator appServiceLocator) throws AppContextErrorException {
		UserAssembler userAssembler = appServiceLocator.fetchContextSingleton(UserAssembler.class);
		UserService userService = appServiceLocator.fetchContextSingleton(UserService.class);
		register(new AbstractBinder() {
			@Override
			protected void configure() {
				bind(userService).to(UserService.class);
			}
		});
		register(new AbstractBinder() {
			@Override
			protected void configure() {
				bind(userAssembler).to(UserAssembler.class);
			}
		});
	}
}
