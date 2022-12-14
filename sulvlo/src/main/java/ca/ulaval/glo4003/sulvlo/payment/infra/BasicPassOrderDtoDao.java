package ca.ulaval.glo4003.sulvlo.payment.infra;

import ca.ulaval.glo4003.sulvlo.account.domain.identification.Idul;

import java.util.List;

public interface BasicPassOrderDtoDao {
    List<BasicPassOrderInfraDto> findByIdul(Idul idul);

    void save(List<BasicPassOrderInfraDto> basicPassOrderInfraDtos);

    void update(List<BasicPassOrderInfraDto> basicPassOrderInfraDtos);
}
