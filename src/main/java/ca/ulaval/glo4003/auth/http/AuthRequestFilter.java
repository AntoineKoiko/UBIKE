package ca.ulaval.glo4003.auth.http;

import ca.ulaval.glo4003.auth.service.AuthService;
import jakarta.inject.Inject;
import jakarta.ws.rs.container.ContainerRequestContext;
import jakarta.ws.rs.container.ContainerRequestFilter;
import jakarta.ws.rs.core.HttpHeaders;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.Provider;

import java.io.IOException;

@Provider
public class AuthRequestFilter implements ContainerRequestFilter {
	private static final String USER_ID_HEADER = "USER_ID";
	private AuthService authService;

	@Inject
	public AuthRequestFilter(AuthService authService) {
		this.authService = authService;
	}


	@Override
	public void filter(ContainerRequestContext requestContext) throws IOException {
		String token =
				requestContext.getHeaderString(HttpHeaders.AUTHORIZATION);
		String userId =
				requestContext.getHeaderString(USER_ID_HEADER);
		if (!authService.validateToken(token, userId)) {
			requestContext.abortWith(Response.status(Response.Status.UNAUTHORIZED)
					.entity(String.format("Cannot access, check 'Authorization' and %s", USER_ID_HEADER))
					.build());
		}
	}
}
