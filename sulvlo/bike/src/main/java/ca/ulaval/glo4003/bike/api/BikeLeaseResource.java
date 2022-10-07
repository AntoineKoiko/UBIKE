package ca.ulaval.glo4003.bike.api;

import ca.ulaval.glo4003.bike.service.ActivationService;
import ca.ulaval.glo4003.jetty_resource_register.domain.Register;
import ca.ulaval.glo4003.locator.domain.annotation.Autowired;
import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.user.domain.Idul;
import jakarta.ws.rs.GET;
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

	public BikeLeaseResource(@Autowired(uniqueName = "activationService") ActivationService activationService) {
		this.activationService = activationService;
	}

	@GET
	@Path("/authorize")
	@Produces(MediaType.APPLICATION_JSON)
	public Response generateActivationCode(@Context HttpHeaders httpheaders) {
		String userID = httpheaders.getHeaderString(USER_ID_HEADER);
		activationService.authorizeTravels(new Idul(userID));
		return Response.status(Response.Status.NO_CONTENT).build();
	}
}
