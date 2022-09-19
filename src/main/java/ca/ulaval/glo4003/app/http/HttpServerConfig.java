package ca.ulaval.glo4003.app.http;

import ca.ulaval.glo4003.health.api.HealthStatusAssembler;
import ca.ulaval.glo4003.health.applicative.HealthService;
import org.glassfish.hk2.utilities.binding.AbstractBinder;
import org.glassfish.jersey.server.ResourceConfig;
import org.glassfish.jersey.server.ServerProperties;

import java.util.ArrayList;

public class HttpServerConfig extends ResourceConfig {
	private static final String SRC_PACKAGE = "ca.ulaval.glo4003";
	private static final String APP_NAME = "SULVLO";

	public HttpServerConfig() {
		this.packages(SRC_PACKAGE);
		this.property(ServerProperties.APPLICATION_NAME, APP_NAME);
		this.registerFilters();
		this.registerHealth();
		this.getResources();
	}

	private void registerHealth() {
		HealthStatusAssembler healthStatusAssembler = new HealthStatusAssembler();
		HealthService healthService = new HealthService(new ArrayList<>());
		register(new AbstractBinder() {
			@Override
			protected void configure() {
				bind(healthStatusAssembler).to(HealthStatusAssembler.class);
			}
		});
		register(new AbstractBinder() {
			@Override
			protected void configure() {
				bind(healthService).to(HealthService.class);
			}
		});
	}

	private void registerFilters() {
		this.register(new CORSResponseFilter());
	}
}
