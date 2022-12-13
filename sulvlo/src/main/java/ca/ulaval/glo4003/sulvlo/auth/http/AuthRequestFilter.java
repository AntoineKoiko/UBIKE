package ca.ulaval.glo4003.sulvlo.auth.http;

import ca.ulaval.glo4003.sulvlo.auth.api.LoginRequired;
import ca.ulaval.glo4003.sulvlo.auth.service.TokenValidationService;
import jakarta.ws.rs.container.ContainerRequestContext;
import jakarta.ws.rs.container.ContainerRequestFilter;
import jakarta.ws.rs.container.ResourceInfo;
import jakarta.ws.rs.core.Context;
import jakarta.ws.rs.core.HttpHeaders;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.Provider;

import java.util.Optional;

@Provider
public class AuthRequestFilter implements ContainerRequestFilter {
    private static final String USER_ID_HEADER = "USER_ID";
    private static final String BEARER_TOKEN_SCHEME = "Bearer";
    @Context
    private TokenValidationService authValidationService;
    @Context
    private ResourceInfo resourceInfo;

    @Override
    public void filter(ContainerRequestContext requestContext) {
        String token = findToken(requestContext);
        String userId = requestContext.getHeaderString(USER_ID_HEADER);
        if (resourceInfo.getResourceMethod().isAnnotationPresent(LoginRequired.class) &&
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
