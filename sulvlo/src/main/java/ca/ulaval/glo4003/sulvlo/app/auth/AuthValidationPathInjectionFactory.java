package ca.ulaval.glo4003.sulvlo.app.auth;

import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.locator.domain.annotation.InjectionFactory;

import java.util.List;

@InjectionFactory
public class AuthValidationPathInjectionFactory {
    @Component(uniqueName = "whitelistRelativePaths")
    public List<String> createWhitelistRelativePaths() {
        return List.of("api/account/create", "api/account/login", "api/bikes/return");
    }
}
