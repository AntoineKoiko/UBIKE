package ca.ulaval.glo4003.config.http;

import org.glassfish.jersey.server.ResourceConfig;
import org.glassfish.jersey.server.ServerProperties;

public class AppResourceConfig extends ResourceConfig {
	private static final String APP_NAME = "SULVLO";

	public AppResourceConfig(ResourceConfig original) {
		super(original);
		this.property(ServerProperties.APPLICATION_NAME, APP_NAME);
	}
}
