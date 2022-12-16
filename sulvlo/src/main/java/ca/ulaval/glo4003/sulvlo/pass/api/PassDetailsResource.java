package ca.ulaval.glo4003.sulvlo.pass.api;

import ca.ulaval.glo4003.jetty_resource_register.domain.Register;
import ca.ulaval.glo4003.locator.domain.annotation.Autowired;
import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.sulvlo.account.domain.AccountId;
import ca.ulaval.glo4003.sulvlo.auth.api.LoginRequired;
import ca.ulaval.glo4003.sulvlo.pass.service.PassService;
import ca.ulaval.glo4003.sulvlo.payment.domain.exception.InvalidCreditCardException;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.Context;
import jakarta.ws.rs.core.HttpHeaders;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import java.util.Map;

import static ca.ulaval.glo4003.sulvlo.auth.api.LoginRequired.ACCOUNT_ID_HEADER;

@Path("/api/passes")
@Register
@Component(uniqueName = "passDetailsResource")
public class PassDetailsResource {
	private final PassService passService;
	private final PassAssembler passAssembler;

	public PassDetailsResource(@Autowired(uniqueName = "passService") PassService passService,
	                           @Autowired(uniqueName = "passAssembler") PassAssembler passAssembler) {
		this.passService = passService;
		this.passAssembler = passAssembler;
	}

	@GET
	@Path("/")
	@Produces(MediaType.APPLICATION_JSON)
	@LoginRequired
	public Response fetchAllPasses(@Context HttpHeaders httpheaders) throws InvalidCreditCardException {
		String accountId = httpheaders.getHeaderString(ACCOUNT_ID_HEADER);
		Map<String, Boolean> passesStatusByPassNumber =
				passService.fetchAllPassesStatusByPassNumber(new AccountId(accountId));
		return Response.ok(passAssembler.toResponse(passesStatusByPassNumber)).build();
	}
}
