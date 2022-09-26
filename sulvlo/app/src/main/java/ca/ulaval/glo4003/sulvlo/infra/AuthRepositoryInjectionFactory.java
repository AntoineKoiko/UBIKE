package ca.ulaval.glo4003.sulvlo.infra;

import ca.ulaval.glo4003.auth.domain.Auth;
import ca.ulaval.glo4003.injection.domain.annotation.Component;
import ca.ulaval.glo4003.injection.domain.annotation.InjectionFactory;

import java.util.HashMap;
import java.util.Map;

@InjectionFactory
public class AuthRepositoryInjectionFactory {
	@Component(uniqueName = "auths")
	public Map<String, Auth> createAuthData() {
		return new HashMap<>();
	}
}
