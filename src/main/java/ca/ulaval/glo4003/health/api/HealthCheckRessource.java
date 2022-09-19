package ca.ulaval.glo4003.health.api;

import ca.ulaval.glo4003.health.api.response.HealthStatusDto;
import ca.ulaval.glo4003.health.applicative.HealthService;
import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

import java.util.List;

@Path("/api/health")
public class HealthCheckRessource {

	private HealthService healthService;
	private HealthStatusAssembler healthAssembler;

	@Inject
	public HealthCheckRessource(HealthService healthService, HealthStatusAssembler healthAssembler) {
		this.healthService = healthService;
		this.healthAssembler = healthAssembler;
	}

	@GET
	@Path("/persistence")
	@Produces(MediaType.APPLICATION_JSON)
	public List<HealthStatusDto> healthChecksPersistence() {
		return healthAssembler.toDto(healthService.checkPersistence());
	}
}
