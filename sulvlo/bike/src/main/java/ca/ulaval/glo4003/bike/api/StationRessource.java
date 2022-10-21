package ca.ulaval.glo4003.bike.api;

import ca.ulaval.glo4003.bike.api.assembler.StationAssembler;
import ca.ulaval.glo4003.bike.domain.station.Station;
import ca.ulaval.glo4003.bike.service.StationService;
import ca.ulaval.glo4003.jetty_resource_register.domain.Register;
import ca.ulaval.glo4003.locator.domain.annotation.Autowired;
import ca.ulaval.glo4003.locator.domain.annotation.Component;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import java.util.List;

@Path("/api/stations")
@Register
@Component(uniqueName = "stationRessource")
public class StationRessource {

	private final StationService stationService;

	private final StationAssembler stationAssembler;

	public StationRessource(@Autowired(uniqueName = "stationService") StationService stationService,
	                        @Autowired(uniqueName = "stationAssembler") StationAssembler stationAssembler) {
		this.stationService = stationService;
		this.stationAssembler = stationAssembler;
	}

	@GET
	@Path("/")
	@Produces(MediaType.APPLICATION_JSON)
	public Response getStations() {
		List<Station> stations = stationService.getAllStations();

		return Response.ok(stationAssembler.toResponse(stations)).build();
	}
}
