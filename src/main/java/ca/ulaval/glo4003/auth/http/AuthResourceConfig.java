package ca.ulaval.glo4003.auth.http;

import ca.ulaval.glo4003.auth.service.AuthService;
import ca.ulaval.glo4003.common.domain.AppContext;
import ca.ulaval.glo4003.exception.domain.AppContextErrorException;
import org.glassfish.hk2.utilities.binding.AbstractBinder;
import org.glassfish.jersey.server.ResourceConfig;

public class AuthResourceConfig extends ResourceConfig {
	private static final String SRC_PACKAGE = "ca.ulaval.glo4003.auth";

	public AuthResourceConfig(ResourceConfig original, AppContext appContext) throws AppContextErrorException {
		super(original);
		this.packages(SRC_PACKAGE);
		this.registerExceptionMappers(appContext);
		this.getResources();
	}

	private void registerExceptionMappers(AppContext appContext) throws AppContextErrorException {
		AuthService authService = appContext.fetchContextSingleton(AuthService.class);
		register(new AbstractBinder() {
			@Override
			protected void configure() {
				bind(authService).to(AuthService.class);
			}
		});
	}
}
