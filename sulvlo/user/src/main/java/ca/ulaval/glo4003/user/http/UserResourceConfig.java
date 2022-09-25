package ca.ulaval.glo4003.user.http;

import ca.ulaval.glo4003.injection.domain.InjectionServiceLocator;
import ca.ulaval.glo4003.user.api.UserRessource;
import org.glassfish.jersey.server.ResourceConfig;

public class UserResourceConfig extends ResourceConfig {


	public UserResourceConfig(ResourceConfig original, InjectionServiceLocator serviceLocator) {
		super(original);
		registerContext(serviceLocator);
		registerContext(serviceLocator);
	}

	private void registerContext(InjectionServiceLocator serviceLocator) {
		register(serviceLocator.dependencyFor(UserRessource.class));
		this.getResources();
	}

	public UserResourceConfig(InjectionServiceLocator serviceLocator) {
		registerContext(serviceLocator);
	}

}
