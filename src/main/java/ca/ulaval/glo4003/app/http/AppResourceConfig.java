package ca.ulaval.glo4003.app.http;

import ca.ulaval.glo4003.common.domain.AppServiceLocator;
import ca.ulaval.glo4003.exception.api.ErrorExceptionAssembler;
import ca.ulaval.glo4003.exception.domain.AppContextErrorException;
import org.glassfish.hk2.utilities.binding.AbstractBinder;
import org.glassfish.jersey.server.ResourceConfig;
import org.glassfish.jersey.server.ServerProperties;

public class AppResourceConfig extends ResourceConfig {
	private static final String APP_NAME = "SULVLO";
	private static final String SRC_PACKAGE = "ca.ulaval.glo4003.app";

	public AppResourceConfig(ResourceConfig original, AppServiceLocator appServiceLocator)
			throws AppContextErrorException {
		super(original);
		this.property(ServerProperties.APPLICATION_NAME, APP_NAME);
		this.packages(SRC_PACKAGE);
		this.getResources();
	}
}
