package ca.ulaval.glo4003.payment.api;


import ca.ulaval.glo4003.jetty_resource_register.domain.Register;
import ca.ulaval.glo4003.locator.domain.annotation.Autowired;
import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.payment.api.request.CreditInfoCreationRequest;
import ca.ulaval.glo4003.payment.api.request.OrderPaymentRequest;
import ca.ulaval.glo4003.payment.domain.info.PaymentInfo;
import ca.ulaval.glo4003.payment.service.OrderPaymentService;
import ca.ulaval.glo4003.payment.service.PaymentInfoService;
import ca.ulaval.glo4003.user.domain.Idul;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.Context;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.core.SecurityContext;

import java.util.List;

@Path("/api/payment")
@Component(uniqueName = "paymentDataRessource")
@Register
public class PaymentRessource {
	private final PaymentAssembler paymentAssembler;
	private final PaymentInfoService paymentInfoService;
	private final OrderPaymentService orderPaymentService;

	public PaymentRessource(
			@Autowired(uniqueName = "paymentAssembler") PaymentAssembler paymentAssembler,
			@Autowired(uniqueName = "paymentInfoService") PaymentInfoService paymentInfoService,
			@Autowired(uniqueName = "orderPaymentService") OrderPaymentService orderPaymentService) {
		this.paymentAssembler = paymentAssembler;
		this.paymentInfoService = paymentInfoService;
		this.orderPaymentService = orderPaymentService;
	}

	@POST
	@Path("/create")
	@Produces(MediaType.APPLICATION_JSON)
	public Response createPaymentInfo(CreditInfoCreationRequest creditInfoCreationRequest,
	                                  @Context SecurityContext securityContext) {
		String userID = securityContext.getUserPrincipal().getName();
		PaymentInfo paymentInfo =
				paymentInfoService.addPaymentInfo(new Idul(userID), paymentAssembler.toDto(creditInfoCreationRequest));
		return Response.ok(paymentAssembler.toResponse(paymentInfo)).build();
	}

	@POST
	@Path("/pay")
	@Produces(MediaType.APPLICATION_JSON)
	public Response payOrder(OrderPaymentRequest orderPaymentRequest,
	                         @Context SecurityContext securityContext) {
		String userID = securityContext.getUserPrincipal().getName();
		orderPaymentService.payForOrder(new Idul(userID), paymentAssembler.toDto(orderPaymentRequest));
		return Response.status(Response.Status.NO_CONTENT).build();
	}

	@GET
	@Path("/all")
	@Produces(MediaType.APPLICATION_JSON)
	public Response getAllPaymentInfos(@Context SecurityContext securityContext) {
		String userID = securityContext.getUserPrincipal().getName();
		List<PaymentInfo> paymentInfos =
				paymentInfoService.fetchAllPaymentInfo(new Idul(userID));
		return Response.ok(paymentAssembler.payInfoToResponse(paymentInfos)).build();
	}
}
