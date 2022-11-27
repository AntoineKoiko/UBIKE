package ca.ulaval.glo4003.bike.api;

import ca.ulaval.glo4003.bike.api.assembler.TripAssembler;
import ca.ulaval.glo4003.bike.api.response.TripSummaryResponse;
import ca.ulaval.glo4003.bike.domain.trip.Trip;
import ca.ulaval.glo4003.bike.service.TripService;
import ca.ulaval.glo4003.jetty_resource_register.domain.Register;
import ca.ulaval.glo4003.locator.domain.annotation.Autowired;
import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.user.domain.Idul;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.Context;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.core.SecurityContext;

import java.util.List;

@Path("/api/trip")
@Component(uniqueName = "tripRessource")
@Register
public class TripRessource {

	public final TripAssembler tripAssembler;
	private final TripService tripService;

	public TripRessource(@Autowired(uniqueName = "tripService") TripService tripService,
	                     @Autowired(uniqueName = "tripAssembler") TripAssembler tripAssembler) {
		this.tripService = tripService;
		this.tripAssembler = tripAssembler;
	}

	@GET
	@Path("/")
	@Produces(MediaType.APPLICATION_JSON)
	public Response getUserTrip(@Context SecurityContext securityContext) {
		String userID = securityContext.getUserPrincipal().getName();
		Idul userIDul = new Idul(userID);
		List<Trip> userTrips = tripService.getLastMonthTrips(userIDul);
		TripSummaryResponse historyResponse = new TripSummaryResponse();
		historyResponse.setHistory(tripAssembler.toResponse(userTrips));
		historyResponse.setTotalTravelTime(tripService.getTotalTripTime(userIDul));
		historyResponse.setAverageTravelTime(tripService.getAverageTripTime(userIDul));
		historyResponse.setTravelNumber(tripService.getUserNumberTrips(userIDul));
		historyResponse.setFavoriteStation(tripService.getUserFavoriteStation(userIDul));
		return Response.ok(historyResponse).build();
	}
}
