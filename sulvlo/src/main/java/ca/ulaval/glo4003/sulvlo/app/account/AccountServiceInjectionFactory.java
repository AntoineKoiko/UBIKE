package ca.ulaval.glo4003.sulvlo.app.account;

import ca.ulaval.glo4003.locator.domain.annotation.Autowired;
import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.locator.domain.annotation.InjectionFactory;
import ca.ulaval.glo4003.sulvlo.account.domain.AccountFactory;
import ca.ulaval.glo4003.sulvlo.account.domain.AccountRepository;
import ca.ulaval.glo4003.sulvlo.account.domain.LoginTokenFactory;
import ca.ulaval.glo4003.sulvlo.account.service.AccountService;

@InjectionFactory
public class AccountServiceInjectionFactory {
    @Component(uniqueName = "accountService")
    public AccountService createAccountService(@Autowired(uniqueName = "accountRepository") AccountRepository accountRepository) {
        return new AccountService(accountRepository, new AccountFactory(new LoginTokenFactory()));
    }
}
