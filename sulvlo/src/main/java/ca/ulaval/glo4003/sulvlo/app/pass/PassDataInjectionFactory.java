package ca.ulaval.glo4003.sulvlo.app.pass;

import ca.ulaval.glo4003.locator.domain.annotation.Autowired;
import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.locator.domain.annotation.InjectionFactory;
import ca.ulaval.glo4003.sulvlo.account.domain.Account;
import ca.ulaval.glo4003.sulvlo.account.domain.identification.Role;
import ca.ulaval.glo4003.sulvlo.pass.infra.BasicPassInfraDto;
import ca.ulaval.glo4003.sulvlo.pass.infra.WhitePassInfraDto;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@InjectionFactory
public class PassDataInjectionFactory {
    @Component(uniqueName = "basicPassInfraDtos")
    public List<BasicPassInfraDto> createBasicPassInfraDto() {
        return new ArrayList<>();
    }

    @Component(uniqueName = "whitePassInfraDtos")
    public List<WhitePassInfraDto> createWhitePassInfraDto(@Autowired(uniqueName = "accounts") List<Account> accounts) {
        return accounts.stream()
                .map(Account::getIdentification)
                .filter(identification -> identification.getRole().equals(Role.TECH))
                .map(identification -> new WhitePassInfraDto(identification.getIdul(), UUID.randomUUID().toString()))
                .collect(Collectors.toList());
    }
}
