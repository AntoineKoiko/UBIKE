package ca.ulaval.glo4003.sulvlo.account.api;

import ca.ulaval.glo4003.jetty_resource_register.domain.Register;
import ca.ulaval.glo4003.locator.domain.annotation.Autowired;
import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.sulvlo.account.api.assembler.AccountAssembler;
import ca.ulaval.glo4003.sulvlo.account.api.request.AccountLoginRequest;
import ca.ulaval.glo4003.sulvlo.account.api.request.ClientAccountCreationRequest;
import ca.ulaval.glo4003.sulvlo.account.domain.AccountException;
import ca.ulaval.glo4003.sulvlo.account.domain.AccountId;
import ca.ulaval.glo4003.sulvlo.account.service.AccountDetailsDto;
import ca.ulaval.glo4003.sulvlo.account.service.AccountService;
import ca.ulaval.glo4003.sulvlo.auth.api.LoginRequired;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@Path("/api/accounts")
@Register
@Component(uniqueName = "accountResource")
public class AccountResource {
	private final AccountService accountService;
	private final AccountAssembler accountAssembler;

	public AccountResource(@Autowired(uniqueName = "accountService") AccountService accountService,
	                       @Autowired(uniqueName = "accountAssembler") AccountAssembler accountAssembler) {
		this.accountService = accountService;
		this.accountAssembler = accountAssembler;
	}

	@POST
	@Path("/create")
	@Produces(MediaType.APPLICATION_JSON)
	public Response createAccount(@Valid ClientAccountCreationRequest clientAccountCreationRequest)
			throws AccountException {
		String accountId = accountService.createAccount(accountAssembler.toDto(clientAccountCreationRequest));
		return Response.ok(accountAssembler.toAccountIdResponse(accountId)).build();
	}

	@POST
	@Path("/{accountId}/login")
	@Produces(MediaType.APPLICATION_JSON)
	public Response loginAccount(@Valid AccountLoginRequest accountLoginRequest,
	                             @NotBlank @PathParam("accountId") String accountId) throws AccountException {
		String tokenNumber =
				accountService.login(accountAssembler.toDto(accountLoginRequest), new AccountId(accountId));
		return Response.ok(accountAssembler.toResponse(tokenNumber)).build();
	}

	@GET
	@Path("/{accountId}")
	@Produces(MediaType.APPLICATION_JSON)
	@LoginRequired
	public Response accountDetails(@PathParam("accountId") String accountId) throws AccountException {
		AccountDetailsDto accountDetailsDto = accountService.fetchDetails(new AccountId(accountId));
		return Response.ok(accountAssembler.toResponse(accountDetailsDto)).build();
	}
}
