package ca.ulaval.glo4003.auth.http;

import ca.ulaval.glo4003.auth.service.AuthValidationService;
import ca.ulaval.glo4003.common.domain.AppContext;
import ca.ulaval.glo4003.exception.domain.AppContextErrorException;
import ca.ulaval.glo4003.user.service.AuthTokenService;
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
		AuthTokenService authTokenService = appContext.fetchContextSingleton(AuthTokenService.class);
		AuthValidationService authValidationService = appContext.fetchContextSingleton(AuthValidationService.class);
		register(new AbstractBinder() {
			@Override
			protected void configure() {
				bind(authTokenService).to(AuthTokenService.class);
			}
		});
		register(new AbstractBinder() {
			@Override
			protected void configure() {
				bind(authValidationService).to(AuthValidationService.class);
			}
		});
	}
}
