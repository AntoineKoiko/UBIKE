package ca.ulaval.glo4003.sulvlo.payment.api;

import ca.ulaval.glo4003.jetty_resource_register.domain.Register;
import ca.ulaval.glo4003.locator.domain.annotation.Autowired;
import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.sulvlo.account.domain.identification.Idul;
import ca.ulaval.glo4003.sulvlo.payment.api.assembler.OrderAssembler;
import ca.ulaval.glo4003.sulvlo.payment.api.assembler.PaymentAssembler;
import ca.ulaval.glo4003.sulvlo.payment.api.request.CreditInfoCreationRequest;
import ca.ulaval.glo4003.sulvlo.payment.api.request.OrderPaymentRequest;
import ca.ulaval.glo4003.sulvlo.payment.api.request.PassCreationRequest;
import ca.ulaval.glo4003.sulvlo.payment.domain.billing.PaymentInfo;
import ca.ulaval.glo4003.sulvlo.payment.service.BuyerService;
import ca.ulaval.glo4003.sulvlo.payment.service.PaymentInfoService;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.Context;
import jakarta.ws.rs.core.HttpHeaders;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@Path("/api/order")
@Component(uniqueName = "orderResource")
@Register
public class OrderResource {
    private static final String USER_ID_HEADER = "USER_ID";

    private final BuyerService buyerService;
    private final OrderAssembler orderAssembler;

    public OrderResource(
            @Autowired(uniqueName = "buyerService") BuyerService buyerService,
            @Autowired(uniqueName = "orderAssembler") OrderAssembler orderAssembler) {
        this.buyerService = buyerService;
        this.orderAssembler = orderAssembler;
    }

    @POST
    @Path("/add")
    @Produces(MediaType.APPLICATION_JSON)
    public Response createPaymentInfo(PassCreationRequest passCreationRequest,
                                      @Context HttpHeaders httpheaders) {
        String userID = httpheaders.getHeaderString(USER_ID_HEADER);
        buyerService.addToOrder(new Idul(userID), orderAssembler.toDto(passCreationRequest));
        return Response.ok().build();
    }

}
