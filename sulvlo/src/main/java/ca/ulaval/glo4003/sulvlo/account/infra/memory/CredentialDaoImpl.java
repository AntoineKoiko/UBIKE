package ca.ulaval.glo4003.sulvlo.account.infra.memory;

import ca.ulaval.glo4003.locator.domain.annotation.Autowired;
import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.sulvlo.account.domain.identification.Idul;
import ca.ulaval.glo4003.sulvlo.account.infra.CredentialDao;
import ca.ulaval.glo4003.sulvlo.account.infra.CredentialsDto;

import java.util.List;
@Component(uniqueName = "credentialDao")
public class CredentialDaoImpl implements CredentialDao {
    private List<CredentialsDto> credentialsDtos;
    private AccountMemoryAssembler accountMemoryAssembler;

    public CredentialDaoImpl(@Autowired(uniqueName = "credentialsDtos") List<CredentialsDto> credentialsDtos,
                             @Autowired(uniqueName = "accountMemoryAssembler")AccountMemoryAssembler accountMemoryAssembler) {
        this.credentialsDtos = credentialsDtos;
        this.accountMemoryAssembler = accountMemoryAssembler;
    }

    @Override
    public CredentialsDto findByIdul(Idul idul) {
        return credentialsDtos.stream().filter(credentialsDto -> credentialsDto.idul().equals(idul)).findFirst().orElse(null);
    }

    @Override
    public void save(CredentialsDto credentialsDto) {
        credentialsDtos.add(credentialsDto);
    }


    @Override
    public void update(CredentialsDto oldCredentialsDto) {
        credentialsDtos.remove(findByIdul(oldCredentialsDto.idul()));
        save(oldCredentialsDto);
    }

    @Override
    public List<CredentialsDto> findAll() {
        return credentialsDtos;
    }
}
