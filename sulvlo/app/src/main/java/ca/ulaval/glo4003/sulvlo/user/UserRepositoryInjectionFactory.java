package ca.ulaval.glo4003.sulvlo.user;


import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.locator.domain.annotation.InjectionFactory;
import ca.ulaval.glo4003.user.domain.Idul;
import ca.ulaval.glo4003.user.domain.User;

import java.util.HashMap;
import java.util.Map;

@InjectionFactory
public class UserRepositoryInjectionFactory {
	@Component(uniqueName = "users")
	public Map<Idul, User> createUserData() {
		return new HashMap<>();
	}
}
