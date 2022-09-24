package ca.ulaval.glo4003.exception.http;

import ca.ulaval.glo4003.injection.domain.AppServiceLocator;
import ca.ulaval.glo4003.exception.api.ErrorExceptionAssembler;
import ca.ulaval.glo4003.exception.domain.AppContextErrorException;
import org.glassfish.hk2.utilities.binding.AbstractBinder;
import org.glassfish.jersey.server.ResourceConfig;

public class ExceptionResourceConfig extends ResourceConfig {
	private static final String SRC_PACKAGE = "ca.ulaval.glo4003.exception";

	public ExceptionResourceConfig(ResourceConfig original, AppServiceLocator appServiceLocator)
			throws AppContextErrorException {
		super(original);
		this.packages(SRC_PACKAGE);
		this.registerExceptionMappers(appServiceLocator);
		this.getResources();
	}

	private void registerExceptionMappers(AppServiceLocator appServiceLocator) throws AppContextErrorException {
		ErrorExceptionAssembler errorExceptionAssembler =
				appServiceLocator.fetchContextSingleton(ErrorExceptionAssembler.class);
		register(new AbstractBinder() {
			@Override
			protected void configure() {
				bind(errorExceptionAssembler).to(ErrorExceptionAssembler.class);
			}
		});
	}
}
