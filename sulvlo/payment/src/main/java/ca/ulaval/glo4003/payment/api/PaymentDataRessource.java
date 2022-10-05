package ca.ulaval.glo4003.payment.api;


import ca.ulaval.glo4003.jetty_resource_register.domain.Register;
import ca.ulaval.glo4003.locator.domain.annotation.Autowired;
import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.payment.api.request.PaymentDataCreationRequest;
import ca.ulaval.glo4003.payment.service.PaymentDataService;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.Context;
import jakarta.ws.rs.core.HttpHeaders;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@Path("/api/payment")
@Component(uniqueName = "paymentDataRessource")
@Register
public class PaymentDataRessource {

	private final PaymentDataAssembler paymentDataAssembler;
	private final PaymentDataService paymentDataService;

	public PaymentDataRessource(
			@Autowired(uniqueName = "paymentDataAssembler") PaymentDataAssembler paymentDataAssembler,
			@Autowired(uniqueName = "paymentDataService") PaymentDataService paymentDataService
	) {
		this.paymentDataAssembler = paymentDataAssembler;
		this.paymentDataService = paymentDataService;
	}

	@POST
	@Path("/create")
	@Produces(MediaType.APPLICATION_JSON)
	public Response createOrder(PaymentDataCreationRequest paymentDataCreationRequest,
	                            @Context HttpHeaders httpheaders) {
		String userID = httpheaders.getHeaderString("USER_ID");

		paymentDataService.createPaymentData(paymentDataAssembler.toDto(userID, paymentDataCreationRequest));
		return Response.ok(userID).build();
	}
}
