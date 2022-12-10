package ca.ulaval.glo4003.sulvlo.payment.domain.buyer;

import ca.ulaval.glo4003.sulvlo.account.domain.identification.Idul;

import java.util.Optional;

public interface PassBuyerRepository {
    Optional<PassBuyer> findByIdul(Idul idul);
    void save(PassBuyer passBuyer);
    void update(PassBuyer passBuyer);
}
