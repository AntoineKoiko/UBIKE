package ca.ulaval.glo4003.sulvlo.payment.api;

import ca.ulaval.glo4003.jetty_resource_register.domain.Register;
import ca.ulaval.glo4003.locator.domain.annotation.Autowired;
import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.sulvlo.account.domain.identification.Idul;
import ca.ulaval.glo4003.sulvlo.auth.api.LoginRequired;
import ca.ulaval.glo4003.sulvlo.payment.api.assembler.OrderAssembler;
import ca.ulaval.glo4003.sulvlo.payment.api.request.OrderPaymentRequest;
import ca.ulaval.glo4003.sulvlo.payment.api.request.PassCreationRequest;
import ca.ulaval.glo4003.sulvlo.payment.service.BuyerService;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.Context;
import jakarta.ws.rs.core.HttpHeaders;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import static ca.ulaval.glo4003.sulvlo.auth.api.LoginRequired.ACCOUNT_ID_HEADER;

@Path("/api")
@Component(uniqueName = "orderResource")
@Register
public class OrderResource {

    private final BuyerService buyerService;
    private final OrderAssembler orderAssembler;

    public OrderResource(
            @Autowired(uniqueName = "buyerService") BuyerService buyerService,
            @Autowired(uniqueName = "orderAssembler") OrderAssembler orderAssembler) {
        this.buyerService = buyerService;
        this.orderAssembler = orderAssembler;
    }

    @POST
    @Path("/order/pass:add")
    @Produces(MediaType.APPLICATION_JSON)
    @LoginRequired
    public Response createPaymentInfo(PassCreationRequest passCreationRequest,
                                      @Context HttpHeaders httpheaders) {
        String accountId = httpheaders.getHeaderString(ACCOUNT_ID_HEADER);
        buyerService.addToOrder(new Idul(accountId), orderAssembler.toDto(passCreationRequest));
        return Response.ok().build();
    }

    @POST
    @Path("/order:pay")
    @Produces(MediaType.APPLICATION_JSON)
    @LoginRequired
    public Response payOrder(OrderPaymentRequest orderPaymentRequest,
                             @Context HttpHeaders httpheaders) {
        String accountId = httpheaders.getHeaderString(ACCOUNT_ID_HEADER);
        buyerService.payForOrder(new Idul(accountId), orderAssembler.toDto(orderPaymentRequest));
        return Response.status(Response.Status.NO_CONTENT).build();
    }

}
