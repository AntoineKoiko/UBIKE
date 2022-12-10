package ca.ulaval.glo4003.sulvlo.account.infra.memory;

import ca.ulaval.glo4003.locator.domain.annotation.Autowired;
import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.sulvlo.account.domain.Account;
import ca.ulaval.glo4003.sulvlo.account.domain.AccountRepository;
import ca.ulaval.glo4003.sulvlo.account.domain.identification.Idul;
import ca.ulaval.glo4003.sulvlo.account.infra.CredentialDao;
import ca.ulaval.glo4003.sulvlo.account.infra.CredentialsDto;
import ca.ulaval.glo4003.sulvlo.account.infra.IdentificationDao;
import ca.ulaval.glo4003.sulvlo.account.infra.IdentificationDto;

import java.util.List;
import java.util.Objects;
import java.util.Optional;
@Component(uniqueName = "accountRepository")
public class AccountRepositoryImpl implements AccountRepository {
    private final CredentialDao credentialDao;
    private final IdentificationDao identificationDao;
    private final AccountMemoryAssembler accountMemoryAssembler;

    public AccountRepositoryImpl(@Autowired(uniqueName = "credentialDao") CredentialDao credentialDao,
                                 @Autowired(uniqueName = "identificationDao")IdentificationDao identificationDao,
                                 @Autowired(uniqueName = "accountMemoryAssembler")AccountMemoryAssembler accountMemoryAssembler) {
        this.credentialDao = credentialDao;
        this.identificationDao = identificationDao;
        this.accountMemoryAssembler = accountMemoryAssembler;
    }

    @Override
    public Optional<Account> findByIdul(Idul idul) {
        CredentialsDto credentialsDto = credentialDao.findByIdul(idul);
        IdentificationDto identificationDto = identificationDao.findByIdul(idul);
        return createAccount(credentialsDto, identificationDto);
    }

    @Override
    public void save(Account newAccount) {
        findAll().forEach(account -> account.validateDuplicate(newAccount));
        credentialDao.save(accountMemoryAssembler.toCredentialDto(newAccount));
        identificationDao.save(accountMemoryAssembler.toIdentificationDto(newAccount));
    }

    @Override
    public void update(Account account) {
        credentialDao.update(accountMemoryAssembler.toCredentialDto(account));
        identificationDao.update(accountMemoryAssembler.toIdentificationDto(account));
    }

    private List<Account> findAll(){
        return credentialDao.findAll().stream().map(credentialsDto -> {
            IdentificationDto identificationDto = identificationDao.findByIdul(credentialsDto.idul());
            return createAccount(credentialsDto, identificationDto).orElse(null);
        }).filter(Objects::nonNull).toList();
    }

    private Optional<Account> createAccount(CredentialsDto credentialsDto, IdentificationDto identificationDto) {
        if (Objects.isNull(credentialsDto) || Objects.isNull(identificationDto)) {
            return Optional.empty();
        } else {
            return Optional.of(accountMemoryAssembler.toAccount(identificationDto, credentialsDto));
        }
    }
}
