package ca.ulaval.glo4003.bike.api;

import ca.ulaval.glo4003.bike.api.request.BikeLeaseRequest;
import ca.ulaval.glo4003.bike.service.ActivationService;
import ca.ulaval.glo4003.bike.service.dto.LeaseDto;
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

@Path("/api")
@Register
@Component(uniqueName = "bikeLeaseResource")
public class BikeResource {
	private static final String USER_ID_HEADER = "USER_ID";
	private final ActivationService activationService;

	private final BikeAssembler bikeAssembler;

	public BikeResource(@Autowired(uniqueName = "activationService") ActivationService activationService,

	                    @Autowired(uniqueName = "bikeAssembler") BikeAssembler bikeAssembler

	) {
		this.activationService = activationService;

		this.bikeAssembler = bikeAssembler;
	}

	@GET
	@Path("bikes:authorize")
	@Produces(MediaType.APPLICATION_JSON)
	public Response generateActivationCode(@Context HttpHeaders httpheaders) {
		String userID = httpheaders.getHeaderString(USER_ID_HEADER);
		activationService.authorizeTravels(new Idul(userID));
		return Response.status(Response.Status.NO_CONTENT).build();
	}

	@POST
	@Path("bikes:lease")
	@Produces(MediaType.APPLICATION_JSON)
	public Response createBooking(BikeLeaseRequest bikeLeaseRequest, @Context HttpHeaders httpheaders) {
		String userID = httpheaders.getHeaderString(USER_ID_HEADER);
		LeaseDto leaseDto = bikeAssembler.toDto(bikeLeaseRequest);
		//TODO

		return Response.ok().build();
	}

}
