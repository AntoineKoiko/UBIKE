package ca.ulaval.glo4003.sulvlo.account.infra.memory;

import ca.ulaval.glo4003.sulvlo.account.domain.AccountId;
import ca.ulaval.glo4003.sulvlo.account.infra.CredentialDtoDao;
import ca.ulaval.glo4003.sulvlo.account.infra.CredentialsInfraDto;

import java.util.List;

public class CredentialDaoImpl implements CredentialDtoDao {
	private final List<CredentialsInfraDto> credentialsInfraDtos;

	public CredentialDaoImpl(List<CredentialsInfraDto> credentialsInfraDtos) {
		this.credentialsInfraDtos = credentialsInfraDtos;
	}

	@Override
	public CredentialsInfraDto findByAccountId(AccountId accountId) {
		return credentialsInfraDtos.stream()
				.filter(credentialsDto -> credentialsDto.accountId().equals(accountId))
				.findFirst().orElse(null);
	}

	@Override
	public void save(CredentialsInfraDto credentialsInfraDto) {
		credentialsInfraDtos.add(credentialsInfraDto);
	}


	@Override
	public void update(CredentialsInfraDto oldCredentialsInfraDto) {
		credentialsInfraDtos.remove(findByAccountId(oldCredentialsInfraDto.accountId()));
		save(oldCredentialsInfraDto);
	}

	@Override
	public List<CredentialsInfraDto> findAll() {
		return credentialsInfraDtos;
	}
}
