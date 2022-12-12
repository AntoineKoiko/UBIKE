package ca.ulaval.glo4003.sulvlo.payment.external;

import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.sulvlo.payment.domain.billing.Bank;
import ca.ulaval.glo4003.sulvlo.payment.domain.billing.CreditCard;
import ca.ulaval.glo4003.sulvlo.payment.domain.billing.CreditCardValidator;
import ca.ulaval.glo4003.sulvlo.payment.domain.billing.Dollar;

@Component(uniqueName = "instaCash")
public class InstaCash implements Bank, CreditCardValidator {
    @Override
    public boolean chargeCreditCardFor(Dollar dollar, CreditCard creditCard) {
        return true;
    }

    @Override
    public boolean isValid(CreditCard creditCard) {
        return true;
    }
}
