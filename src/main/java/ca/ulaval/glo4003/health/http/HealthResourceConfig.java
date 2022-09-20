package ca.ulaval.glo4003.health.http;

import ca.ulaval.glo4003.common.dto.AppContextDto;
import ca.ulaval.glo4003.health.api.HealthStatusAssembler;
import ca.ulaval.glo4003.health.service.HealthService;
import org.glassfish.hk2.utilities.binding.AbstractBinder;
import org.glassfish.jersey.server.ResourceConfig;

public class HealthResourceConfig extends ResourceConfig {
	private static final String SRC_PACKAGE = "ca.ulaval.glo4003.health";

	public HealthResourceConfig(ResourceConfig original, AppContextDto appContextDto) {
		super(original);
		this.packages(SRC_PACKAGE);
		this.registerHealth(appContextDto);
		this.getResources();
	}

	public HealthResourceConfig(AppContextDto appContextDto) {
		this.packages(SRC_PACKAGE);
		this.registerHealth(appContextDto);
		this.getResources();
	}

	private void registerHealth(AppContextDto appContextDto) {
		HealthStatusAssembler healthStatusAssembler = appContextDto.fetchContextSingleton(HealthStatusAssembler.class);
		HealthService healthService = appContextDto.fetchContextSingleton(HealthService.class);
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
