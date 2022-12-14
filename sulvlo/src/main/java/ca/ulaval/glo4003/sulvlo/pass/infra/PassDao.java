package ca.ulaval.glo4003.sulvlo.pass.infra;

import ca.ulaval.glo4003.sulvlo.account.domain.identification.Idul;

import java.util.List;

public interface PassDao {
    List<BasicPassInfraDto> findBasicPassByIdul(Idul idul);

    List<WhitePassInfraDto> findWhitePassByIdul(Idul idul);

    void update(BasicPassInfraDto basicPassInfraDto);

    void update(WhitePassInfraDto whitePassInfraDto);
}
