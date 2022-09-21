package ca.ulaval.glo4003.health.api;

import ca.ulaval.glo4003.health.service.HealthService;
import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@Path("/api/health")
public class HealthRessource {

	private final HealthService healthService;
	private final HealthStatusAssembler healthAssembler;

	@Inject
	public HealthRessource(HealthService healthService, HealthStatusAssembler healthAssembler) {
		this.healthService = healthService;
		this.healthAssembler = healthAssembler;
	}

	@GET
	@Path("/persistence")
	@Produces(MediaType.APPLICATION_JSON)
	public Response healthChecksPersistence() {
		return Response.ok(healthAssembler.toResponse(healthService.checkPersistence())).build();
	}
}
