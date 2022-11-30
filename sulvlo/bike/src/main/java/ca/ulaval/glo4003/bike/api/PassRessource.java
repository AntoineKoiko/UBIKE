package ca.ulaval.glo4003.bike.api;

import ca.ulaval.glo4003.bike.api.assembler.PassAssembler;
import ca.ulaval.glo4003.bike.domain.pass.Pass;
import ca.ulaval.glo4003.jetty_resource_register.domain.Register;
import ca.ulaval.glo4003.locator.domain.annotation.Autowired;
import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.order.service.BuyableItemService;
import ca.ulaval.glo4003.user.domain.Idul;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.Context;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.core.SecurityContext;

import java.util.List;

@Path("/api/pass")
@Component(uniqueName = "passeRessource")
@Register
public class PassRessource {
	private final BuyableItemService buyableItemService;
	private final PassAssembler passAssembler;

	public PassRessource(@Autowired(uniqueName = "buyableItemService") BuyableItemService buyableItemService,
	                     @Autowired(uniqueName = "passAssembler") PassAssembler passAssembler) {
		this.buyableItemService = buyableItemService;
		this.passAssembler = passAssembler;
	}

	@GET
	@Path("/all")
	@Produces(MediaType.APPLICATION_JSON)
	public Response getUserPasses(@Context SecurityContext securityContext) {
		String userID = securityContext.getUserPrincipal().getName();
		List<Pass> clientPasses = buyableItemService.fetchBuyableItemsForUser(new Idul(userID), Pass.class);

		return Response.ok(passAssembler.toResponse(clientPasses)).build();
	}
}
