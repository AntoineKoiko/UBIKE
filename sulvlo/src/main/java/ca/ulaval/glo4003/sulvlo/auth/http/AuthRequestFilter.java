package ca.ulaval.glo4003.sulvlo.auth.http;

import ca.ulaval.glo4003.jetty_resource_register.domain.Register;
import ca.ulaval.glo4003.locator.domain.annotation.Autowired;
import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.sulvlo.auth.api.AuthUriValidationService;
import ca.ulaval.glo4003.sulvlo.auth.service.TokenValidationService;
import jakarta.ws.rs.container.ContainerRequestContext;
import jakarta.ws.rs.container.ContainerRequestFilter;
import jakarta.ws.rs.core.HttpHeaders;
import jakarta.ws.rs.core.Response;

import java.util.Optional;

@Register
@Component(uniqueName = "authRequestFilter")
public class AuthRequestFilter implements ContainerRequestFilter {
    private static final String USER_ID_HEADER = "USER_ID";
    private static final String BEARER_TOKEN_SCHEME = "Bearer";
    private final TokenValidationService authValidationService;
    private final AuthUriValidationService authUriValidationService;

    public AuthRequestFilter(
            @Autowired(uniqueName = "accountService") TokenValidationService authValidationService,
            @Autowired(uniqueName = "authUrlValidationService") AuthUriValidationService authUriValidationService
    ) {
        this.authValidationService = authValidationService;
        this.authUriValidationService = authUriValidationService;
    }


    @Override
    public void filter(ContainerRequestContext requestContext) {
        String token = findToken(requestContext);
        String userId = requestContext.getHeaderString(USER_ID_HEADER);
        if (authUriValidationService.validateUri(requestContext) &&
                !authValidationService.validateToken(token, userId)) {
            requestContext.abortWith(Response.status(Response.Status.UNAUTHORIZED)
                    .entity(String.format("Cannot access, check 'Authorization' and %s", USER_ID_HEADER))
                    .build());
        }
    }

    private String findToken(ContainerRequestContext requestContext) {
        return Optional.ofNullable(requestContext.getHeaderString(HttpHeaders.AUTHORIZATION))
                .map(value -> value.substring(BEARER_TOKEN_SCHEME.length()).trim())
                .orElse("");
    }
}
