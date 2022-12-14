package ca.ulaval.glo4003.sulvlo.account.infra;

import ca.ulaval.glo4003.sulvlo.account.domain.identification.Idul;

import java.util.List;

public interface IdentificationDao {
    IdentificationInfraDto findByIdul(Idul idul);
    void save(IdentificationInfraDto identificationInfraDto);

    List<IdentificationInfraDto> findAll();
    void update(IdentificationInfraDto identificationInfraDto);
}
