package ca.ulaval.glo4003.sulvlo.payment.domain.buyer;

import ca.ulaval.glo4003.sulvlo.payment.domain.billing.Dollar;
import ca.ulaval.glo4003.sulvlo.payment.domain.exception.NoPaymentInfoFound;

public interface BuyablePass {

	void charge(Dollar price) throws NoPaymentInfoFound;
}
