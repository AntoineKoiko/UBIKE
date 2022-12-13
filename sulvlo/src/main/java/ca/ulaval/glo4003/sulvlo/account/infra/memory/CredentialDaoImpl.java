package ca.ulaval.glo4003.sulvlo.account.infra.memory;

import ca.ulaval.glo4003.locator.domain.annotation.Autowired;
import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.sulvlo.account.domain.identification.Idul;
import ca.ulaval.glo4003.sulvlo.account.infra.CredentialDao;
import ca.ulaval.glo4003.sulvlo.account.infra.CredentialsInfraDto;

import java.util.List;

@Component(uniqueName = "credentialDao")
public class CredentialDaoImpl implements CredentialDao {
    private final List<CredentialsInfraDto> credentialsInfraDtos;
    private final AccountMemoryAssembler accountMemoryAssembler;

    public CredentialDaoImpl(@Autowired(uniqueName = "credentialsInfraDtos") List<CredentialsInfraDto> credentialsInfraDtos,
                             @Autowired(uniqueName = "accountMemoryAssembler") AccountMemoryAssembler accountMemoryAssembler) {
        this.credentialsInfraDtos = credentialsInfraDtos;
        this.accountMemoryAssembler = accountMemoryAssembler;
    }

    @Override
    public CredentialsInfraDto findByIdul(Idul idul) {
        return credentialsInfraDtos.stream()
                .filter(credentialsDto -> credentialsDto.idul().equals(idul))
                .findFirst().orElse(null);
    }

    @Override
    public void save(CredentialsInfraDto credentialsInfraDto) {
        credentialsInfraDtos.add(credentialsInfraDto);
    }


    @Override
    public void update(CredentialsInfraDto oldCredentialsInfraDto) {
        credentialsInfraDtos.remove(findByIdul(oldCredentialsInfraDto.idul()));
        save(oldCredentialsInfraDto);
    }

    @Override
    public List<CredentialsInfraDto> findAll() {
        return credentialsInfraDtos;
    }
}
