package ca.ulaval.glo4003.sulvlo.app.auth;

import ca.ulaval.glo4003.locator.domain.annotation.Autowired;
import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.locator.domain.annotation.InjectionFactory;
import ca.ulaval.glo4003.sulvlo.account.domain.AccountRepository;
import ca.ulaval.glo4003.sulvlo.auth.service.TokenValidationService;

@InjectionFactory
public class AuthInjectionFactory {
    @Component(uniqueName = "tokenValidationService")
    public TokenValidationService createTokenValidationService(
            @Autowired(uniqueName = "accountRepository") AccountRepository accountRepository) {
        TokenValidationService.createInstance(accountRepository);
        return TokenValidationService.getInstance();
    }
}
