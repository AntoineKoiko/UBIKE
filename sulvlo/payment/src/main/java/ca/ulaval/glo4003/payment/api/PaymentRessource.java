package ca.ulaval.glo4003.payment.api;


import ca.ulaval.glo4003.jetty_resource_register.domain.Register;
import ca.ulaval.glo4003.locator.domain.annotation.Autowired;
import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.payment.api.request.CreditInfoCreationRequest;
import ca.ulaval.glo4003.payment.api.request.OrderPaymentRequest;
import ca.ulaval.glo4003.payment.domain.info.PaymentInfo;
import ca.ulaval.glo4003.payment.service.PaymentCreationService;
import ca.ulaval.glo4003.payment.service.PaymentInfoService;
import ca.ulaval.glo4003.user.domain.Idul;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.Context;
import jakarta.ws.rs.core.HttpHeaders;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import java.util.List;

@Path("/api/payment")
@Component(uniqueName = "paymentDataRessource")
@Register
public class PaymentRessource {
	private static final String USER_ID_HEADER = "USER_ID";

	private final PaymentAssembler paymentAssembler;
	private final PaymentInfoService paymentInfoService;
	private final PaymentCreationService paymentCreationService;

	public PaymentRessource(
			@Autowired(uniqueName = "paymentAssembler") PaymentAssembler paymentAssembler,
			@Autowired(uniqueName = "paymentInfoService") PaymentInfoService paymentInfoService,
			@Autowired(uniqueName = "paymentCreationService") PaymentCreationService paymentCreationService) {
		this.paymentAssembler = paymentAssembler;
		this.paymentInfoService = paymentInfoService;
		this.paymentCreationService = paymentCreationService;
	}

	@POST
	@Path("/create")
	@Produces(MediaType.APPLICATION_JSON)
	public Response createPaymentInfo(CreditInfoCreationRequest creditInfoCreationRequest,
	                                  @Context HttpHeaders httpheaders) {
		String userID = httpheaders.getHeaderString(USER_ID_HEADER);
		PaymentInfo paymentInfo =
				paymentInfoService.addPaymentInfo(new Idul(userID), paymentAssembler.toDto(creditInfoCreationRequest));
		return Response.ok(paymentAssembler.toResponse(paymentInfo)).build();
	}

	@POST
	@Path("/pay")
	@Produces(MediaType.APPLICATION_JSON)
	public Response payOrder(OrderPaymentRequest orderPaymentRequest,
	                         @Context HttpHeaders httpheaders) {
		String userID = httpheaders.getHeaderString(USER_ID_HEADER);
		paymentCreationService.payFor(new Idul(userID), paymentAssembler.toDto(orderPaymentRequest));
		return Response.status(Response.Status.NO_CONTENT).build();
	}

	@GET
	@Path("/all")
	@Produces(MediaType.APPLICATION_JSON)
	public Response getAllPaymentInfos(@Context HttpHeaders httpheaders) {
		String userID = httpheaders.getHeaderString(USER_ID_HEADER);
		List<PaymentInfo> paymentInfos =
				paymentInfoService.fetchAllPaymentInfo(new Idul(userID));
		return Response.ok(paymentAssembler.payInfoToResponse(paymentInfos)).build();
	}
}
