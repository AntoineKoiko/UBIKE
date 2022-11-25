package ca.ulaval.glo4003.bike.api;

import ca.ulaval.glo4003.bike.api.assembler.StationAssembler;
import ca.ulaval.glo4003.bike.domain.station.Station;
import ca.ulaval.glo4003.bike.service.StationService;
import ca.ulaval.glo4003.jetty_resource_register.domain.Register;
import ca.ulaval.glo4003.locator.domain.annotation.Autowired;
import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.user.domain.Idul;
import ca.ulaval.glo4003.user.service.UserService;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.Context;
import jakarta.ws.rs.core.HttpHeaders;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import java.util.List;

@Path("/api/stations")
@Register
@Component(uniqueName = "stationRessource")
public class StationRessource {

	private static final String USER_ID_HEADER = "USER_ID";
	private final StationService stationService;
	private final StationAssembler stationAssembler;

	private final UserService userService;

	public StationRessource(@Autowired(uniqueName = "stationService") StationService stationService,
	                        @Autowired(uniqueName = "stationAssembler") StationAssembler stationAssembler,
	                        @Autowired(uniqueName = "userService") UserService userService) {
		this.stationService = stationService;
		this.stationAssembler = stationAssembler;
		this.userService = userService;
	}

	@GET
	@Path("/")
	@Produces(MediaType.APPLICATION_JSON)
	public Response getStations() {
		List<Station> stations = stationService.getAllStations();

		return Response.ok(stationAssembler.toResponse(stations)).build();
	}

	@POST
	@Path("/onService")
	@Produces(MediaType.APPLICATION_JSON)
	public Response reactivation(@Context HttpHeaders httpheaders,
	                             @QueryParam("stationName") String stationName) {
		String userID = httpheaders.getHeaderString(USER_ID_HEADER);
		Idul technicianIDul = new Idul(userID);

		if (!userService.isTechnician(technicianIDul)) {
			return Response.status(Response.Status.FORBIDDEN).build();
		}
		stationService.setStationInService(stationName, technicianIDul);
		return Response.status(Response.Status.NO_CONTENT).build();
	}

	@POST
	@Path("/outOfService")
	@Produces(MediaType.APPLICATION_JSON)
	public Response maintenance(@Context HttpHeaders httpheaders,
	                            @QueryParam("stationName") String stationName) {
		String userID = httpheaders.getHeaderString(USER_ID_HEADER);
		Idul technicianIDul = new Idul(userID);

		if (!userService.isTechnician(technicianIDul)) {
			return Response.status(Response.Status.FORBIDDEN).build();
		}
		stationService.setStationRepairMode(stationName, technicianIDul);
		return Response.status(Response.Status.NO_CONTENT).build();
	}
}
