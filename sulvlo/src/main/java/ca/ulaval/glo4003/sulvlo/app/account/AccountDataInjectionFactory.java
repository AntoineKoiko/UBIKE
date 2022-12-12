package ca.ulaval.glo4003.sulvlo.app.account;

import ca.ulaval.glo4003.locator.domain.annotation.Autowired;
import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.locator.domain.annotation.InjectionFactory;
import ca.ulaval.glo4003.sulvlo.account.domain.Account;
import ca.ulaval.glo4003.sulvlo.account.domain.AccountFactory;
import ca.ulaval.glo4003.sulvlo.account.infra.CredentialsInfraDto;
import ca.ulaval.glo4003.sulvlo.account.infra.IdentificationInfraDto;
import ca.ulaval.glo4003.sulvlo.account.infra.memory.AccountMemoryAssembler;
import ca.ulaval.glo4003.sulvlo.account.service.AccountCreationDto;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.InputStream;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

@InjectionFactory
public class AccountDataInjectionFactory {
    @Component(uniqueName = "accounts")
    public List<Account> createAccountData(@Autowired(uniqueName = "accountFactory") AccountFactory accountFactory,
                                           @Autowired(uniqueName = "customJacksonObjectMapper") ObjectMapper mapper) {
        try (InputStream in = Thread.currentThread().getContextClassLoader().getResourceAsStream("accounts.json")) {
            AccountCreationDto[] accountCreationDtos = mapper.readValue(in, AccountCreationDto[].class);
            return Arrays.stream(accountCreationDtos).map(accountFactory::createAccount).collect(Collectors.toList());
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Component(uniqueName = "credentialsInfraDtos")
    public List<CredentialsInfraDto> createCredentialsDto(@Autowired(uniqueName = "accounts") List<Account> accounts,
                                                          @Autowired(uniqueName = "accountMemoryAssembler") AccountMemoryAssembler accountMemoryAssembler) {
        return accounts.stream().map(accountMemoryAssembler::toCredentialDto).collect(Collectors.toList());
    }

    @Component(uniqueName = "identificationInfraDtos")
    public List<IdentificationInfraDto> createIdentificationDto(@Autowired(uniqueName = "accounts") List<Account> accounts,
                                                                @Autowired(uniqueName = "accountMemoryAssembler") AccountMemoryAssembler accountMemoryAssembler) {
        return accounts.stream().map(accountMemoryAssembler::toIdentificationDto).collect(Collectors.toList());
    }
}
