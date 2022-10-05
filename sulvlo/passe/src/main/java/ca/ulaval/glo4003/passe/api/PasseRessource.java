package ca.ulaval.glo4003.passe.api;

import ca.ulaval.glo4003.jetty_resource_register.domain.Register;
import ca.ulaval.glo4003.locator.domain.annotation.Autowired;
import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.order.service.BuyableItemService;
import ca.ulaval.glo4003.passe.domain.Passe;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.Context;
import jakarta.ws.rs.core.HttpHeaders;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import java.util.List;

@Path("/api/passe")
@Component(uniqueName = "passeRessource")
@Register
public class PasseRessource {
	private final BuyableItemService buyableItemService;

	public PasseRessource(@Autowired(uniqueName = "buyableItemService") BuyableItemService buyableItemService) {
		this.buyableItemService = buyableItemService;
	}

	@GET
	@Path("/all")
	@Produces(MediaType.APPLICATION_JSON)
	public Response getUserPasses(@Context HttpHeaders httpheaders) {
		String userID = httpheaders.getHeaderString("USER_ID");
		List<Passe> passes = buyableItemService.fetchCreatedOrders(userID, Passe.class);
		//TODO: faire assembleur pour passer les passes
		return Response.ok().build();
	}
}
