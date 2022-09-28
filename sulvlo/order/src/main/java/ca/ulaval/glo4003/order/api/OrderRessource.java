package ca.ulaval.glo4003.order.api;

import ca.ulaval.glo4003.injection.domain.annotation.Autowired;
import ca.ulaval.glo4003.injection.domain.annotation.Component;
import ca.ulaval.glo4003.order.api.request.OrderCreationRequest;
import ca.ulaval.glo4003.order.service.OrderService;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.Context;
import jakarta.ws.rs.core.HttpHeaders;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@Path("/api/order")
@Component(uniqueName = "orderRessource")
public class OrderRessource {

    private final OrderService orderService;

    private final OrderAssembler orderAssembler;

    public OrderRessource(@Autowired(uniqueName = "orderService") OrderService orderService,
                          @Autowired(uniqueName = "orderAssembler") OrderAssembler orderAssembler) {
        this.orderService = orderService;
        this.orderAssembler = orderAssembler;
    }

    @POST
    @Path("/create")
    @Produces(MediaType.APPLICATION_JSON)
    public Response createOrder(OrderCreationRequest orderCreationRequest, @Context HttpHeaders httpheaders) {
        String userID = httpheaders.getHeaderString("USER_ID");
        
        orderService.createOrder(orderAssembler.toDto(userID, orderCreationRequest));
        return Response.ok(userID).build();
    }

}
