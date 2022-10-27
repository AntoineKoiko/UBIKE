package ca.ulaval.glo4003.order.api;

import ca.ulaval.glo4003.jetty_resource_register.domain.Register;
import ca.ulaval.glo4003.locator.domain.annotation.Autowired;
import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.order.api.request.OrderCreationRequest;
import ca.ulaval.glo4003.order.domain.Order;
import ca.ulaval.glo4003.order.service.OrderCreationService;
import ca.ulaval.glo4003.user.domain.Idul;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.Context;
import jakarta.ws.rs.core.HttpHeaders;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@Path("/api/order")
@Component(uniqueName = "orderRessource")
@Register
public class OrderRessource {

	private static final String USER_ID_HEADER = "USER_ID";

	private final OrderCreationService orderCreationService;

	private final OrderAssembler orderAssembler;

	public OrderRessource(@Autowired(uniqueName = "orderCreationService") OrderCreationService orderCreationService,
	                      @Autowired(uniqueName = "orderAssembler") OrderAssembler orderAssembler) {
		this.orderCreationService = orderCreationService;
		this.orderAssembler = orderAssembler;
	}

	@POST
	@Path("/create")
	@Produces(MediaType.APPLICATION_JSON)
	public Response createOrder(OrderCreationRequest orderCreationRequest, @Context HttpHeaders httpheaders) {
		String userID = httpheaders.getHeaderString(USER_ID_HEADER);
		Order newOrder =
				orderCreationService.createNewOrder(new Idul(userID), orderAssembler.toDto(orderCreationRequest));
		return Response.ok(orderAssembler.toResponse(newOrder)).build();
	}

}
