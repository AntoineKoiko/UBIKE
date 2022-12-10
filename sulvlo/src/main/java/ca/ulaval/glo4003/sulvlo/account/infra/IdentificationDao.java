package ca.ulaval.glo4003.sulvlo.account.infra;

import ca.ulaval.glo4003.sulvlo.account.domain.identification.Identification;
import ca.ulaval.glo4003.sulvlo.account.domain.identification.Idul;

import java.util.List;

public interface IdentificationDao {
    IdentificationDto findByIdul(Idul idul);
    void save(IdentificationDto identificationDto);

    List<IdentificationDto> findAll();
    void update(IdentificationDto identificationDto);
}
