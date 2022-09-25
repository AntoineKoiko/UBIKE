package ca.ulaval.glo4003.exception.http;

import ca.ulaval.glo4003.exception.api.ErrorExceptionMapper;
import org.glassfish.jersey.server.ResourceConfig;

public class ExceptionResourceConfig extends ResourceConfig {
	private static final String SRC_PACKAGE = "ca.ulaval.glo4003.exception";

	public ExceptionResourceConfig(ResourceConfig original, ErrorExceptionMapper errorExceptionMapper) {
		super(original);
		this.packages(SRC_PACKAGE);
		register(errorExceptionMapper);
		this.getResources();
	}
}
