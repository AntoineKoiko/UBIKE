package ca.ulaval.glo4003.user.http;

import ca.ulaval.glo4003.common.domain.AppContext;
import ca.ulaval.glo4003.common.domain.exception.AppContextErrorException;
import ca.ulaval.glo4003.user.api.UserAssembler;
import ca.ulaval.glo4003.user.service.UserService;
import org.glassfish.hk2.utilities.binding.AbstractBinder;
import org.glassfish.jersey.server.ResourceConfig;

public class UserResourceConfig extends ResourceConfig {
	private static final String SRC_PACKAGE = "ca.ulaval.glo4003.user";


	public UserResourceConfig(ResourceConfig original, AppContext appContext) throws AppContextErrorException {
		super(original);
		registerContext(appContext);
	}

	public UserResourceConfig(AppContext appContext) throws AppContextErrorException {
		registerContext(appContext);
	}

	private void registerContext(AppContext appContext) throws AppContextErrorException {
		this.packages(SRC_PACKAGE);
		this.registerUser(appContext);
		this.getResources();
	}

	private void registerUser(AppContext appContext) throws AppContextErrorException {
		UserAssembler userAssembler = appContext.fetchContextSingleton(UserAssembler.class);
		UserService userService = appContext.fetchContextSingleton(UserService.class);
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
