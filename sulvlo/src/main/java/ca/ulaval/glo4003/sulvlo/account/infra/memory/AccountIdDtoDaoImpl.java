package ca.ulaval.glo4003.sulvlo.account.infra.memory;

import ca.ulaval.glo4003.locator.domain.annotation.Autowired;
import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.sulvlo.account.infra.AccountIdDtoDao;
import ca.ulaval.glo4003.sulvlo.account.infra.AccountIdInfraDto;

import java.util.List;
import java.util.Optional;

@Component(uniqueName = "accountIdDtoDao")
public class AccountIdDtoDaoImpl implements AccountIdDtoDao {
	private final List<AccountIdInfraDto> accountIdInfraDtos;

	public AccountIdDtoDaoImpl(
			@Autowired(uniqueName = "accountIdInfraDtos") List<AccountIdInfraDto> accountIdInfraDtos) {
		this.accountIdInfraDtos = accountIdInfraDtos;
	}

	@Override
	public void save(AccountIdInfraDto accountIdInfraDto) {
		accountIdInfraDtos.add(accountIdInfraDto);
	}

	@Override
	public Optional<AccountIdInfraDto> findByUniqueAccountId(String uniqueAccountId) {
		return accountIdInfraDtos.stream()
				.filter(accountIdInfraDto -> accountIdInfraDto.uniqueAccountId().equals(uniqueAccountId))
				.findFirst();
	}

	@Override
	public void update(AccountIdInfraDto accountIdInfraDto) {
		this.findByUniqueAccountId(accountIdInfraDto.uniqueAccountId()).ifPresent(accountIdInfraDtos::remove);
		accountIdInfraDtos.add(accountIdInfraDto);
	}
}
