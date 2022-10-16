package ca.ulaval.glo4003.bike.api;

import ca.ulaval.glo4003.bike.api.request.BookingCreationRequest;
import ca.ulaval.glo4003.bike.domain.Booking;
import ca.ulaval.glo4003.bike.service.ActivationService;
import ca.ulaval.glo4003.bike.service.BooKingCreationService;
import ca.ulaval.glo4003.jetty_resource_register.domain.Register;
import ca.ulaval.glo4003.locator.domain.annotation.Autowired;
import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.user.domain.Idul;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.Context;
import jakarta.ws.rs.core.HttpHeaders;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@Path("/api/bike/lease")
@Register
@Component(uniqueName = "bikeLeaseResource")
public class BikeLeaseResource {
	private static final String USER_ID_HEADER = "USER_ID";
	private final ActivationService activationService;
	private final BooKingCreationService booKingCreationService;
	private final BikeAssembler bikeAssembler;

	public BikeLeaseResource(@Autowired(uniqueName = "activationService") ActivationService activationService,
			@Autowired(uniqueName = "booKingCreationService") BooKingCreationService booKingCreationService,
			@Autowired(uniqueName = "bikeAssembler") BikeAssembler bikeAssembler

	) {
		this.activationService = activationService;
		this.booKingCreationService = booKingCreationService;
		this.bikeAssembler = bikeAssembler;
	}

	@GET
	@Path("/authorize")
	@Produces(MediaType.APPLICATION_JSON)
	public Response generateActivationCode(@Context HttpHeaders httpheaders) {
		String userID = httpheaders.getHeaderString(USER_ID_HEADER);
		activationService.authorizeTravels(new Idul(userID));
		return Response.status(Response.Status.NO_CONTENT).build();
	}

	@POST
	@Path("/book")
	@Produces(MediaType.APPLICATION_JSON)
	public Response createBooking(BookingCreationRequest bookingCreationRequest, @Context HttpHeaders httpheaders) {
		String userID = httpheaders.getHeaderString(USER_ID_HEADER);
		Booking booking = booKingCreationService.createNewBooking(bikeAssembler.toDto(bookingCreationRequest));
		System.out.println("Booking request>>>>>"+bookingCreationRequest);
		return Response.ok(bikeAssembler.toResponse(booking)).build();
	}

}
