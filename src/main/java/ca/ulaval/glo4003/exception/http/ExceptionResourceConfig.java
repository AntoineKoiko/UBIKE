package ca.ulaval.glo4003.exception.http;

import ca.ulaval.glo4003.common.domain.AppContext;
import ca.ulaval.glo4003.exception.api.ErrorExceptionAssembler;
import ca.ulaval.glo4003.exception.domain.AppContextErrorException;
import org.glassfish.hk2.utilities.binding.AbstractBinder;
import org.glassfish.jersey.server.ResourceConfig;

public class ExceptionResourceConfig extends ResourceConfig {
	private static final String SRC_PACKAGE = "ca.ulaval.glo4003.exception";

	public ExceptionResourceConfig(ResourceConfig original, AppContext appContext) throws AppContextErrorException {
		super(original);
		this.packages(SRC_PACKAGE);
		this.registerExceptionMappers(appContext);
		this.getResources();
	}

	private void registerExceptionMappers(AppContext appContext) throws AppContextErrorException {
		ErrorExceptionAssembler errorExceptionAssembler =
				appContext.fetchContextSingleton(ErrorExceptionAssembler.class);
		register(new AbstractBinder() {
			@Override
			protected void configure() {
				bind(errorExceptionAssembler).to(ErrorExceptionAssembler.class);
			}
		});
	}
}
