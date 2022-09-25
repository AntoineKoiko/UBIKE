package ca.ulaval.glo4003.auth.http;

import ca.ulaval.glo4003.injection.domain.InjectionServiceLocator;
import org.glassfish.jersey.server.ResourceConfig;

public class AuthResourceConfig extends ResourceConfig {

	public AuthResourceConfig(ResourceConfig original, InjectionServiceLocator serviceLocator) {
		super(original);
		register(serviceLocator.dependencyFor(CORSResponseFilter.class));
		register(serviceLocator.dependencyFor(AuthRequestFilter.class));
		this.getResources();
	}
}
