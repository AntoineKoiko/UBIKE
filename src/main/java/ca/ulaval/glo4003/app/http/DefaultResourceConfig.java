package ca.ulaval.glo4003.app.http;

import org.glassfish.jersey.server.ResourceConfig;
import org.glassfish.jersey.server.ServerProperties;

public class DefaultResourceConfig extends ResourceConfig {
	private static final String APP_NAME = "SULVLO";

	public DefaultResourceConfig(ResourceConfig original) {
		super(original);
		this.property(ServerProperties.APPLICATION_NAME, APP_NAME);
		this.registerFilters();
		this.getResources();
	}

	private void registerFilters() {
		this.register(new CORSResponseFilter());
	}
}
