package ca.ulaval.glo4003.sulvlo.payment.api;


import ca.ulaval.glo4003.jetty_resource_register.domain.Register;
import ca.ulaval.glo4003.locator.domain.annotation.Autowired;
import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.sulvlo.account.domain.identification.Idul;
import ca.ulaval.glo4003.sulvlo.auth.api.LoginRequired;
import ca.ulaval.glo4003.sulvlo.payment.api.assembler.PaymentAssembler;
import ca.ulaval.glo4003.sulvlo.payment.api.request.CreditInfoCreationRequest;
import ca.ulaval.glo4003.sulvlo.payment.domain.billing.PaymentInfo;
import ca.ulaval.glo4003.sulvlo.payment.service.BuyerService;
import ca.ulaval.glo4003.sulvlo.payment.service.PaymentInfoDetailsDto;
import ca.ulaval.glo4003.sulvlo.payment.service.PaymentInfoService;
import jakarta.validation.constraints.NotEmpty;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.Context;
import jakarta.ws.rs.core.HttpHeaders;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import java.util.List;

import static ca.ulaval.glo4003.sulvlo.auth.api.LoginRequired.ACCOUNT_ID_HEADER;

@Path("/api/payments")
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
    @LoginRequired
    public Response createPaymentInfo(CreditInfoCreationRequest creditInfoCreationRequest,
                                      @Context HttpHeaders httpheaders) {
        String accountId = httpheaders.getHeaderString(ACCOUNT_ID_HEADER);
        PaymentInfo paymentInfo =
                paymentInfoService.addPaymentInfo(new Idul(accountId), paymentAssembler.toDto(creditInfoCreationRequest));
        return Response.ok(paymentAssembler.toResponse(paymentInfo)).build();
    }

    @GET
    @Path("/")
    @Produces(MediaType.APPLICATION_JSON)
    @LoginRequired
    public Response getAllPaymentInfos(@Context HttpHeaders httpheaders) {
        String accountId = httpheaders.getHeaderString(ACCOUNT_ID_HEADER);
        List<String> paymentInfoNumbers = paymentInfoService.fetchAllPaymentInfoNumbers(new Idul(accountId));
        return Response.ok(paymentAssembler.payInfoToResponse(paymentInfoNumbers)).build();
    }

    @GET
    @Path("/{paymentInfoNumber}")
    @Produces(MediaType.APPLICATION_JSON)
    @LoginRequired
    public Response getAllPaymentInfos(@Context HttpHeaders httpheaders,
                                       @NotEmpty @PathParam("paymentInfoNumber") String paymentInfoNumber) {
        String accountId = httpheaders.getHeaderString(ACCOUNT_ID_HEADER);
        PaymentInfoDetailsDto paymentInfoDetailsDto = paymentInfoService.fetchPaymentInfoDetails(paymentInfoNumber, new Idul(accountId));
        return Response.ok(paymentAssembler.payInfoToResponse(paymentInfoDetailsDto)).build();
    }
}
