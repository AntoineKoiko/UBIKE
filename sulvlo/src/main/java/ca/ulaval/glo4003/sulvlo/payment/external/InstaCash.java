package ca.ulaval.glo4003.sulvlo.payment.external;

import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.sulvlo.payment.domain.billing.Dollar;
import ca.ulaval.glo4003.sulvlo.payment.domain.billing.Bank;
import ca.ulaval.glo4003.sulvlo.payment.domain.billing.CreditCard;
@Component(uniqueName = "bank")
public class InstaCash implements Bank {
    @Override
    public boolean chargeCreditCardFor(Dollar dollar, CreditCard creditCard) {
        return true;
    }
}
