package ca.ulaval.glo4003.app.http;

import ca.ulaval.glo4003.app.api.ErrorExceptionAssembler;
import ca.ulaval.glo4003.common.domain.AppContext;
import ca.ulaval.glo4003.common.domain.exception.AppContextErrorException;
import org.glassfish.hk2.utilities.binding.AbstractBinder;
import org.glassfish.jersey.server.ResourceConfig;
import org.glassfish.jersey.server.ServerProperties;

public class AppResourceConfig extends ResourceConfig {
	private static final String APP_NAME = "SULVLO";
	private static final String SRC_PACKAGE = "ca.ulaval.glo4003.app";

	public AppResourceConfig(ResourceConfig original, AppContext appContext) throws AppContextErrorException {
		super(original);
		this.property(ServerProperties.APPLICATION_NAME, APP_NAME);
		this.packages(SRC_PACKAGE);
		this.registerFilters();
		this.registerExceptionMappers(appContext);
		this.getResources();
	}

	private void registerExceptionMappers(AppContext appContext) throws AppContextErrorException {
		ErrorExceptionAssembler errorExceptionAssembler = appContext.fetchContextSingleton(ErrorExceptionAssembler.class);
		register(new AbstractBinder() {
			@Override
			protected void configure() {
				bind(errorExceptionAssembler).to(ErrorExceptionAssembler.class);
			}
		});
	}

	private void registerFilters() {
		this.register(new CORSResponseFilter());
	}
}
