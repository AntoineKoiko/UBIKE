package ca.ulaval.glo4003.sulvlo.account.infra;

import ca.ulaval.glo4003.sulvlo.account.domain.Credentials;
import ca.ulaval.glo4003.sulvlo.account.domain.identification.Idul;

import java.util.List;

public interface CredentialDao {
    CredentialsDto findByIdul(Idul idul);
    void save(CredentialsDto credentialsDto);

    void update(CredentialsDto credentialsDto);

    List<CredentialsDto> findAll();
}
