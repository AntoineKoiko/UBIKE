package ca.ulaval.glo4003.sulvlo.account.service;


import ca.ulaval.glo4003.jetty_resource_register.domain.Register;
import ca.ulaval.glo4003.locator.domain.annotation.Autowired;
import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.sulvlo.account.domain.Account;
import ca.ulaval.glo4003.sulvlo.account.domain.AccountFactory;
import ca.ulaval.glo4003.sulvlo.account.domain.AccountLoginDto;
import ca.ulaval.glo4003.sulvlo.account.domain.AccountRepository;
import ca.ulaval.glo4003.sulvlo.account.domain.identification.Idul;
import ca.ulaval.glo4003.sulvlo.auth.domain.Token;
import ca.ulaval.glo4003.sulvlo.auth.service.TokenValidationService;
import jakarta.ws.rs.NotFoundException;

import java.security.InvalidParameterException;
import java.util.Optional;


@Component(uniqueName = "accountService")
@Register
public class AccountService implements TokenValidationService {

    private final AccountRepository accountRepository;
    private final AccountFactory accountFactory;

    public AccountService(@Autowired(uniqueName = "accountRepository") AccountRepository accountRepository,
                          @Autowired(uniqueName = "accountFactory") AccountFactory accountFactory) {
        this.accountRepository = accountRepository;
        this.accountFactory = accountFactory;
    }

    public void createAccount(AccountCreationDto accountCreationDto) {
        Account account = accountFactory.createAccount(accountCreationDto);
        accountRepository.save(account);
    }

    public String login(AccountLoginDto accountLoginDto, Idul idul) {
        return accountRepository.findByIdul(idul)
                .map(account -> {
                    Token token = account.generateToken(accountLoginDto);
                    accountRepository.update(account);
                    return token.tokenNumber();
                }).orElseThrow(() -> new InvalidParameterException("Could not find account using idul"));
    }

    @Override
    public boolean validateToken(String tokenNumber, String userId) {
        return Optional.ofNullable(userId)
                .map(id -> accountRepository.findByIdul(new Idul(userId))
                        .map(account -> account.validateToken(tokenNumber))
                        .orElse(false)
                ).orElse(false);
    }

    public AccountDetailsDto fetchDetails(Idul idul) {
        return accountRepository.findByIdul(idul)
                .map(Account::getIdentification)
                .map(identification -> new AccountDetailsDto(identification.getLastName(), identification.getFirstName(),
                        identification.getBirthDate(), identification.computeAge(), identification.getGender()))
                .orElseThrow(() -> new NotFoundException("Could not find user"));
    }
}
