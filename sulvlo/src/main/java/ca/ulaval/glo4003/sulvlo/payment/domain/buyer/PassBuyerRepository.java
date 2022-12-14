package ca.ulaval.glo4003.sulvlo.payment.domain.buyer;

import ca.ulaval.glo4003.sulvlo.account.domain.identification.Idul;

public interface PassBuyerRepository {
    PassBuyer findByIdul(Idul idul);

    PassBuyer findByIdulAndPaymentInfoNumber(Idul idul, String paymentInfoNumber);

    void save(PassBuyer passBuyer);

    void update(PassBuyer passBuyer);
}
