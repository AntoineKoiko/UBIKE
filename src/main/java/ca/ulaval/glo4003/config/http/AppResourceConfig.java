package ca.ulaval.glo4003.config.http;

import org.glassfish.jersey.server.ResourceConfig;
import org.glassfish.jersey.server.ServerProperties;

public class AppResourceConfig extends ResourceConfig {
	private static final String APP_NAME = "SULVLO";
	private static final String SRC_PACKAGE = "ca.ulaval.glo4003.app";

	public AppResourceConfig(ResourceConfig original) {
		super(original);
		this.property(ServerProperties.APPLICATION_NAME, APP_NAME);
		this.packages(SRC_PACKAGE);
		this.getResources();
	}
}
