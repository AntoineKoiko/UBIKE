package ca.ulaval.glo4003.auth.domain;

import com.sun.security.auth.UserPrincipal;
import jakarta.ws.rs.core.SecurityContext;

import java.security.Principal;

public class AuthSecurityContext implements SecurityContext {

	private final SecurityContext originalContext;

	private final String userId;

	public AuthSecurityContext(SecurityContext originalContext, String userId) {
		this.originalContext = originalContext;
		this.userId = userId;
	}

	@Override
	public Principal getUserPrincipal() {
		return new UserPrincipal(userId);
	}

	@Override
	public boolean isUserInRole(String s) {
		return false;
	}

	@Override
	public boolean isSecure() {
		return originalContext.isSecure();
	}

	@Override
	public String getAuthenticationScheme() {
		return originalContext.getAuthenticationScheme();
	}
}
