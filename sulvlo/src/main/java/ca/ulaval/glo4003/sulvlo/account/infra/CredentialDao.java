package ca.ulaval.glo4003.sulvlo.account.infra;

import ca.ulaval.glo4003.sulvlo.account.domain.identification.Idul;

import java.util.List;

public interface CredentialDao {
    CredentialsInfraDto findByIdul(Idul idul);
    void save(CredentialsInfraDto credentialsInfraDto);

    void update(CredentialsInfraDto credentialsInfraDto);

    List<CredentialsInfraDto> findAll();
}
