 package ca.ulaval.glo4003.sulvlo.auth.api;

import ca.ulaval.glo4003.locator.domain.annotation.Autowired;
import ca.ulaval.glo4003.locator.domain.annotation.Component;
import jakarta.ws.rs.container.ContainerRequestContext;

import java.util.List;

@Component(uniqueName = "authUrlValidationService")
public class AuthUriValidationService {
	private final List<String> whitelistRelativePaths;

	public AuthUriValidationService(
			@Autowired(uniqueName = "whitelistRelativePaths") List<String> whitelistRelativePaths) {
		this.whitelistRelativePaths = whitelistRelativePaths;
	}

	public boolean validateUri(ContainerRequestContext requestContext) {
		return !whitelistRelativePaths.contains(requestContext.getUriInfo().getPath());
	}
}
