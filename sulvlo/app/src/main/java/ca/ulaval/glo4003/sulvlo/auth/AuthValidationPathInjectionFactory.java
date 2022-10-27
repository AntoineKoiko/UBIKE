package ca.ulaval.glo4003.sulvlo.auth;

import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.locator.domain.annotation.InjectionFactory;

import java.util.List;

@InjectionFactory
public class AuthValidationPathInjectionFactory {
	@Component(uniqueName = "whitelistRelativePaths")
	public List<String> createWhitelistRelativePaths() {
		return List.of("api/user/create", "api/user/login", "api/stations", "api/cipher/create/AES",
				"api/cipher/help/decipher/AES",
				"api/cipher/help/cipher/AES");
	}
}
