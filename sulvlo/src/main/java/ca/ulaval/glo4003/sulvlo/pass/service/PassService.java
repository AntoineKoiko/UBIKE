package ca.ulaval.glo4003.sulvlo.pass.service;

import ca.ulaval.glo4003.locator.domain.annotation.Autowired;
import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.sulvlo.account.domain.identification.Idul;
import ca.ulaval.glo4003.sulvlo.pass.domain.Pass;
import ca.ulaval.glo4003.sulvlo.pass.domain.PassWalletRepository;

import java.util.Map;
import java.util.stream.Collectors;

@Component(uniqueName = "passService")
public class PassService {
    private final PassWalletRepository passWalletRepository;

    public PassService(@Autowired(uniqueName = "passWalletRepository") PassWalletRepository passWalletRepository) {
        this.passWalletRepository = passWalletRepository;
    }

    public Map<String, Boolean> fetchAllPassesStatusByPassNumber(Idul idul) {
        return passWalletRepository.findByIdul(idul).getPasses().stream()
                .collect(Collectors.toMap(Pass::passNumber, Pass::isValid));
    }
}
