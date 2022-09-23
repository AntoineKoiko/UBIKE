package ca.ulaval.glo4003.auth.http;

import ca.ulaval.glo4003.auth.service.AuthValidationService;
import com.google.common.collect.Lists;
import jakarta.inject.Inject;
import jakarta.ws.rs.container.ContainerRequestContext;
import jakarta.ws.rs.container.ContainerRequestFilter;
import jakarta.ws.rs.core.HttpHeaders;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.Provider;

import java.util.List;
import java.util.Optional;

@Provider
public class AuthRequestFilter implements ContainerRequestFilter {
	private static final List<String> whitelistRelativePaths = Lists.newArrayList("api/user/create", "api/user/login");
	private static final String USER_ID_HEADER = "USER_ID";
	private static final String BEARER_TOKEN_SCHEME = "Bearer";
	private final AuthValidationService authValidationService;

	@Inject
	public AuthRequestFilter(AuthValidationService authValidationService) {
		this.authValidationService = authValidationService;
	}


	@Override
	public void filter(ContainerRequestContext requestContext) {
		String token =
				Optional.ofNullable(requestContext.getHeaderString(HttpHeaders.AUTHORIZATION))
						.map(value -> value.substring(BEARER_TOKEN_SCHEME.length()).trim())
						.orElse("");
		String userId =
				requestContext.getHeaderString(USER_ID_HEADER);
		if (!whitelistRelativePaths.contains(requestContext.getUriInfo().getPath()) &&
				!authValidationService.validateToken(token, userId)) {
			requestContext.abortWith(Response.status(Response.Status.UNAUTHORIZED)
					.entity(String.format("Cannot access, check 'Authorization' and %s", USER_ID_HEADER))
					.build());
		}
	}
}
