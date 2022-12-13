package ca.ulaval.glo4003.sulvlo.payment.api;


import ca.ulaval.glo4003.jetty_resource_register.domain.Register;
import ca.ulaval.glo4003.locator.domain.annotation.Autowired;
import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.sulvlo.account.domain.identification.Idul;
import ca.ulaval.glo4003.sulvlo.payment.api.assembler.PaymentAssembler;
import ca.ulaval.glo4003.sulvlo.payment.api.request.CreditInfoCreationRequest;
import ca.ulaval.glo4003.sulvlo.payment.api.request.OrderPaymentRequest;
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

import java.util.List;

import static ca.ulaval.glo4003.sulvlo.account.api.AccountResource.ACCOUNT_ID_HEADER;

@Path("/api/payment")
@Component(uniqueName = "paymentResource")
@Register
public class PaymentResource {

    private final PaymentAssembler paymentAssembler;
    private final PaymentInfoService paymentInfoService;
    private final BuyerService buyerService;

    public PaymentResource(
            @Autowired(uniqueName = "paymentAssembler") PaymentAssembler paymentAssembler,
            @Autowired(uniqueName = "paymentInfoService") PaymentInfoService paymentInfoService,
            @Autowired(uniqueName = "buyerService") BuyerService buyerService) {
        this.paymentAssembler = paymentAssembler;
        this.paymentInfoService = paymentInfoService;
        this.buyerService = buyerService;
    }

    @POST
    @Path("/create")
    @Produces(MediaType.APPLICATION_JSON)
    public Response createPaymentInfo(CreditInfoCreationRequest creditInfoCreationRequest,
                                      @Context HttpHeaders httpheaders) {
        String accountId = httpheaders.getHeaderString(ACCOUNT_ID_HEADER);
        PaymentInfo paymentInfo =
                paymentInfoService.addPaymentInfo(new Idul(accountId), paymentAssembler.toDto(creditInfoCreationRequest));
        return Response.ok(paymentAssembler.toResponse(paymentInfo)).build();
    }

    @POST
    @Path("/pay")
    @Produces(MediaType.APPLICATION_JSON)
    public Response payOrder(OrderPaymentRequest orderPaymentRequest,
                             @Context HttpHeaders httpheaders) {
        String accountId = httpheaders.getHeaderString(ACCOUNT_ID_HEADER);
        buyerService.payForOrder(new Idul(accountId), paymentAssembler.toDto(orderPaymentRequest));
        return Response.status(Response.Status.NO_CONTENT).build();
    }

    @GET
    @Path("/all")
    @Produces(MediaType.APPLICATION_JSON)
    public Response getAllPaymentInfos(@Context HttpHeaders httpheaders) {
        //todo des /all devrait pas exister, faire un drill down comme avec tripResource
        String accountId = httpheaders.getHeaderString(ACCOUNT_ID_HEADER);
        List<PaymentInfo> paymentInfos = paymentInfoService.fetchAllPaymentInfo(new Idul(accountId));
        return Response.ok(paymentAssembler.payInfoToResponse(paymentInfos)).build();
    }
}
