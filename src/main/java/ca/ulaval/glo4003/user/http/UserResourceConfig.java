package ca.ulaval.glo4003.user.http;

import ca.ulaval.glo4003.exception.domain.AppContextErrorException;
import ca.ulaval.glo4003.injection.domain.InjectionServiceLocator;
import ca.ulaval.glo4003.user.api.UserAssembler;
import ca.ulaval.glo4003.user.service.UserService;
import org.glassfish.hk2.utilities.binding.AbstractBinder;
import org.glassfish.jersey.server.ResourceConfig;

public class UserResourceConfig extends ResourceConfig {
	private static final String SRC_PACKAGE = "ca.ulaval.glo4003.user";


	public UserResourceConfig(ResourceConfig original, InjectionServiceLocator serviceLocator)
			throws AppContextErrorException {
		super(original);
		registerContext(serviceLocator);
		registerContext(serviceLocator);
	}

	private void registerContext(InjectionServiceLocator serviceLocator) throws AppContextErrorException {
		this.packages(SRC_PACKAGE);
		this.registerUser(serviceLocator);
		this.getResources();
	}

	private void registerUser(InjectionServiceLocator serviceLocator) throws AppContextErrorException {
		UserAssembler userAssembler = serviceLocator.dependenciesFor(UserAssembler.class);
		UserService userService = serviceLocator.dependenciesFor(UserService.class);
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

	public UserResourceConfig(InjectionServiceLocator serviceLocator) throws AppContextErrorException {
		registerContext(serviceLocator);
	}
}
