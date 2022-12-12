package ca.ulaval.glo4003.sulvlo.account.api;

import ca.ulaval.glo4003.jetty_resource_register.domain.Register;
import ca.ulaval.glo4003.locator.domain.annotation.Autowired;
import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.sulvlo.account.api.assembler.AccountAssembler;
import ca.ulaval.glo4003.sulvlo.account.api.request.AccountLoginRequest;
import ca.ulaval.glo4003.sulvlo.account.api.request.ClientAccountCreationRequest;
import ca.ulaval.glo4003.sulvlo.account.domain.identification.Idul;
import ca.ulaval.glo4003.sulvlo.account.service.AccountService;
import ca.ulaval.glo4003.sulvlo.auth.domain.Token;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.Context;
import jakarta.ws.rs.core.HttpHeaders;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@Path("/api/account")
@Register
@Component(uniqueName = "accountResource")
public class AccountResource {

    public static final String ACCOUNT_ID_HEADER = "USER_ID";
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
    public Response createAccount(ClientAccountCreationRequest clientAccountCreationRequest) {
        accountService.createAccount(accountAssembler.toDto(clientAccountCreationRequest));
        return Response.noContent().build();
    }

    @POST
    @Path("/login")
    @Produces(MediaType.APPLICATION_JSON)
    public Response loginAccount(@Context HttpHeaders httpheaders, AccountLoginRequest accountLoginRequest) {
        String idul = httpheaders.getHeaderString(ACCOUNT_ID_HEADER);
        Token token = accountService.login(accountAssembler.toDto(accountLoginRequest), new Idul(idul));
        return Response.ok(accountAssembler.toDto(token)).build();
    }
}
