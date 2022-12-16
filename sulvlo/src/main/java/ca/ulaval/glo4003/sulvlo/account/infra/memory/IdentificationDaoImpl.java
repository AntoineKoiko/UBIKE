package ca.ulaval.glo4003.sulvlo.account.infra.memory;

import ca.ulaval.glo4003.locator.domain.annotation.Autowired;
import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.sulvlo.account.domain.AccountId;
import ca.ulaval.glo4003.sulvlo.account.infra.IdentificationDtoDao;
import ca.ulaval.glo4003.sulvlo.account.infra.IdentificationInfraDto;

import java.util.List;

@Component(uniqueName = "identificationDtoDao")
public class IdentificationDaoImpl implements IdentificationDtoDao {
	private final List<IdentificationInfraDto> identificationInfraDtos;

	public IdentificationDaoImpl(
			@Autowired(uniqueName = "identificationInfraDtos") List<IdentificationInfraDto> identificationInfraDtos) {
		this.identificationInfraDtos = identificationInfraDtos;
	}

	@Override
	public IdentificationInfraDto findByAccountId(AccountId accountId) {
		return identificationInfraDtos.stream()
				.filter(identificationDto -> identificationDto.accountId().equals(accountId))
				.findFirst().orElse(null);
	}

	@Override
	public void save(IdentificationInfraDto identificationInfraDto) {
		identificationInfraDtos.add(identificationInfraDto);
	}

	@Override
	public List<IdentificationInfraDto> findAll() {
		return identificationInfraDtos;
	}

	@Override
	public void update(IdentificationInfraDto identificationInfraDto) {
		identificationInfraDtos.remove(findByAccountId(identificationInfraDto.accountId()));
		identificationInfraDtos.add(identificationInfraDto);
	}
}
