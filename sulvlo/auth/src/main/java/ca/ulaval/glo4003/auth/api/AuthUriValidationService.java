package ca.ulaval.glo4003.auth.api;

import ca.ulaval.glo4003.locator.domain.annotation.Component;
import com.google.common.collect.Lists;
import jakarta.ws.rs.container.ContainerRequestContext;

import java.util.List;

@Component(uniqueName = "authUrlValidationService")
public class AuthUriValidationService {
	private static final List<String>
			whitelistRelativePaths = Lists.newArrayList("api/user/create", "api/user/login");

	public boolean validateUri(ContainerRequestContext requestContext) {
		return !whitelistRelativePaths.contains(requestContext.getUriInfo().getPath());
	}
}
