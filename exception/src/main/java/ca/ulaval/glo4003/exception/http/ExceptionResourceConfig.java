package ca.ulaval.glo4003.exception.http;

import ca.ulaval.glo4003.exception.api.ErrorExceptionMapper;
import org.glassfish.jersey.server.ResourceConfig;

public class ExceptionResourceConfig extends ResourceConfig {

	public ExceptionResourceConfig(ResourceConfig original, ErrorExceptionMapper errorExceptionMapper) {
		super(original);
		register(errorExceptionMapper);
		this.getResources();
	}
}
