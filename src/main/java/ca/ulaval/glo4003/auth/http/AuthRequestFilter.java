package ca.ulaval.glo4003.auth.http;

import ca.ulaval.glo4003.auth.service.AuthService;
import jakarta.inject.Inject;
import jakarta.ws.rs.container.ContainerRequestContext;
import jakarta.ws.rs.container.ContainerRequestFilter;
import jakarta.ws.rs.container.ContainerResponseContext;
import jakarta.ws.rs.container.ContainerResponseFilter;
import jakarta.ws.rs.core.HttpHeaders;
import jakarta.ws.rs.ext.Provider;

import java.io.IOException;

@Provider
public class AuthRequestFilter implements ContainerRequestFilter {
	private final String USER_ID_HEADER = "USER_ID";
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
		//TODO: faire le filter
		//authService.validateToken(token, userId);
	}
}
