package ca.ulaval.glo4003.health.http;

import ca.ulaval.glo4003.common.domain.AppContext;
import ca.ulaval.glo4003.common.domain.exception.AppContextErrorException;
import ca.ulaval.glo4003.health.api.HealthStatusAssembler;
import ca.ulaval.glo4003.health.service.HealthService;
import org.glassfish.hk2.utilities.binding.AbstractBinder;
import org.glassfish.jersey.server.ResourceConfig;

public class HealthResourceConfig extends ResourceConfig {
	private static final String SRC_PACKAGE = "ca.ulaval.glo4003.health";

	public HealthResourceConfig(ResourceConfig original, AppContext appContext) throws AppContextErrorException {
		super(original);
		registerAppContext(appContext);
	}

	public HealthResourceConfig(AppContext appContext) throws AppContextErrorException {
		registerAppContext(appContext);
	}

	private void registerAppContext(AppContext appContext) throws AppContextErrorException {
		this.packages(SRC_PACKAGE);
		this.registerHealth(appContext);
		this.getResources();
	}

	private void registerHealth(AppContext appContext) throws AppContextErrorException {
		HealthStatusAssembler healthStatusAssembler = appContext.fetchContextSingleton(HealthStatusAssembler.class);
		HealthService healthService = appContext.fetchContextSingleton(HealthService.class);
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
}
