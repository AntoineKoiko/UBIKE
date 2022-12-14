package ca.ulaval.glo4003.sulvlo.payment.domain.buyer;

import ca.ulaval.glo4003.sulvlo.payment.domain.billing.Dollar;

public interface BuyablePass {

    void charge(Dollar price);
}
