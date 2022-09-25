package ca.ulaval.glo4003.sulvlo.infra;

import ca.ulaval.glo4003.injection.domain.annotation.Component;
import ca.ulaval.glo4003.injection.domain.annotation.InjectionFactory;
import ca.ulaval.glo4003.user.domain.User;

import java.util.HashMap;
import java.util.Map;

@InjectionFactory
public class UserRepositoryInjectionFactory {
	@Component(uniqueName = "users")
	public Map<String, User> createUserData() {
		return new HashMap<>();
	}
}
