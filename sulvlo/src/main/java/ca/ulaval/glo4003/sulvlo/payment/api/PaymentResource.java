package ca.ulaval.glo4003.sulvlo.payment.api;


import ca.ulaval.glo4003.jetty_resource_register.domain.Register;
import ca.ulaval.glo4003.locator.domain.annotation.Autowired;
import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.sulvlo.account.domain.AccountId;
import ca.ulaval.glo4003.sulvlo.auth.api.LoginRequired;
import ca.ulaval.glo4003.sulvlo.payment.api.assembler.PaymentAssembler;
import ca.ulaval.glo4003.sulvlo.payment.api.request.CreditInfoCreationRequest;
import ca.ulaval.glo4003.sulvlo.payment.domain.billing.PaymentInfo;
import ca.ulaval.glo4003.sulvlo.payment.domain.exception.InvalidCreditCardException;
import ca.ulaval.glo4003.sulvlo.payment.service.PaymentInfoDetailsDto;
import ca.ulaval.glo4003.sulvlo.payment.service.PaymentInfoService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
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

	public PaymentResource(
			@Autowired(uniqueName = "paymentAssembler") PaymentAssembler paymentAssembler,
			@Autowired(uniqueName = "paymentInfoService") PaymentInfoService paymentInfoService) {
		this.paymentAssembler = paymentAssembler;
		this.paymentInfoService = paymentInfoService;
	}

	@POST
	@Path("/create")
	@Produces(MediaType.APPLICATION_JSON)
	@LoginRequired
	public Response createPaymentInfo(@Valid CreditInfoCreationRequest creditInfoCreationRequest,
	                                  @Context HttpHeaders httpheaders)
			throws InvalidCreditCardException {
		String accountId = httpheaders.getHeaderString(ACCOUNT_ID_HEADER);
		PaymentInfo paymentInfo =
				paymentInfoService.addPaymentInfo(new AccountId(accountId),
						paymentAssembler.toDto(creditInfoCreationRequest));
		return Response.ok(paymentAssembler.toResponse(paymentInfo)).build();
	}

	@GET
	@Path("/")
	@Produces(MediaType.APPLICATION_JSON)
	@LoginRequired
	public Response getAllPaymentInfos(@Context HttpHeaders httpheaders)
			throws InvalidCreditCardException {
		String accountId = httpheaders.getHeaderString(ACCOUNT_ID_HEADER);
		List<String> paymentInfoNumbers = paymentInfoService.fetchAllPaymentInfoNumbers(new AccountId(accountId));
		return Response.ok(paymentAssembler.payInfoToResponse(paymentInfoNumbers)).build();
	}

	@GET
	@Path("/{paymentInfoNumber}")
	@Produces(MediaType.APPLICATION_JSON)
	@LoginRequired
	public Response getAllPaymentInfos(@Context HttpHeaders httpheaders,
	                                   @Valid @NotBlank @PathParam("paymentInfoNumber") String paymentInfoNumber)
			throws InvalidCreditCardException {
		String accountId = httpheaders.getHeaderString(ACCOUNT_ID_HEADER);
		PaymentInfoDetailsDto paymentInfoDetailsDto =
				paymentInfoService.fetchPaymentInfoDetails(paymentInfoNumber, new AccountId(accountId));
		return Response.ok(paymentAssembler.payInfoToResponse(paymentInfoDetailsDto)).build();
	}
}
