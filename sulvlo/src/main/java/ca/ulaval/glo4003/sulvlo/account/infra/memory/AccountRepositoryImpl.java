package ca.ulaval.glo4003.sulvlo.account.infra.memory;

import ca.ulaval.glo4003.sulvlo.account.domain.Account;
import ca.ulaval.glo4003.sulvlo.account.domain.AccountId;
import ca.ulaval.glo4003.sulvlo.account.domain.AccountRepository;
import ca.ulaval.glo4003.sulvlo.account.infra.*;

import java.util.List;
import java.util.Objects;
import java.util.Optional;

public class AccountRepositoryImpl implements AccountRepository {
	private final CredentialDtoDao credentialDtoDao;
	private final IdentificationDtoDao identificationDtoDao;
	private final AccountIdDtoDao accountIdDtoDao;
	private final AccountMemoryAssembler accountMemoryAssembler;

	public AccountRepositoryImpl(CredentialDtoDao credentialDtoDao,
	                             IdentificationDtoDao identificationDtoDao,
	                             AccountMemoryAssembler accountMemoryAssembler,
	                             AccountIdDtoDao accountIdDtoDao) {
		this.credentialDtoDao = credentialDtoDao;
		this.identificationDtoDao = identificationDtoDao;
		this.accountMemoryAssembler = accountMemoryAssembler;
		this.accountIdDtoDao = accountIdDtoDao;
	}

	@Override
	public Optional<Account> findByAccountId(AccountId accountId) {
		Optional<AccountIdInfraDto> accountIdInfraDto = accountIdDtoDao.findByUniqueAccountId(accountId.getUniqueId());
		if (accountIdInfraDto.isPresent()) {
			CredentialsInfraDto credentialsInfraDto = credentialDtoDao.findByAccountId(accountId);
			IdentificationInfraDto identificationInfraDto =
					identificationDtoDao.findByAccountId(accountId);
			return createAccount(credentialsInfraDto, identificationInfraDto, accountIdInfraDto);
		} else {
			return Optional.empty();
		}
	}

	@Override
	public void save(Account newAccount) {
		findAll().forEach(account -> account.validateDuplicate(newAccount));
		accountIdDtoDao.save(accountMemoryAssembler.toAccountIdDto(newAccount.getAccountId()));
		credentialDtoDao.save(accountMemoryAssembler.toCredentialDto(newAccount));
		identificationDtoDao.save(accountMemoryAssembler.toIdentificationDto(newAccount));
	}

	@Override
	public void update(Account account) {
		accountIdDtoDao.update(accountMemoryAssembler.toAccountIdDto(account.getAccountId()));
		credentialDtoDao.update(accountMemoryAssembler.toCredentialDto(account));
		identificationDtoDao.update(accountMemoryAssembler.toIdentificationDto(account));
	}

	private List<Account> findAll() {
		return credentialDtoDao.findAll().stream()
				.map(credentialsDto -> {
					IdentificationInfraDto identificationInfraDto =
							identificationDtoDao.findByAccountId(credentialsDto.accountId());
					Optional<AccountIdInfraDto> accountIdInfraDto =
							accountIdDtoDao.findByUniqueAccountId(credentialsDto.accountId().getUniqueId());
					return createAccount(credentialsDto, identificationInfraDto, accountIdInfraDto).orElse(null);
				})
				.filter(Objects::nonNull).toList();
	}

	private Optional<Account> createAccount(CredentialsInfraDto credentialsInfraDto,
	                                        IdentificationInfraDto identificationInfraDto,
	                                        Optional<AccountIdInfraDto> accountIdInfraDto) {
		if (Objects.isNull(credentialsInfraDto) || Objects.isNull(identificationInfraDto) ||
				accountIdInfraDto.isEmpty()) {
			return Optional.empty();
		} else {
			return Optional.of(accountMemoryAssembler.toAccount(identificationInfraDto, credentialsInfraDto,
					accountIdInfraDto.get()));
		}
	}
}
