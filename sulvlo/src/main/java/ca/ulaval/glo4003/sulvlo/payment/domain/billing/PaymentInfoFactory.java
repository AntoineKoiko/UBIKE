package ca.ulaval.glo4003.sulvlo.payment.domain.billing;

import ca.ulaval.glo4003.locator.domain.annotation.Autowired;
import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.sulvlo.account.domain.identification.Idul;
import ca.ulaval.glo4003.sulvlo.payment.domain.exception.InvalidCreditCardException;
import ca.ulaval.glo4003.sulvlo.payment.service.dto.CreditCardDto;

import java.util.UUID;

@Component(uniqueName = "paymentInfoFactory")
public class PaymentInfoFactory {
    private final CreditCardValidator creditCardValidator;
    private final Bank bank;

    public PaymentInfoFactory(@Autowired(uniqueName = "instaCash") CreditCardValidator creditCardValidator,
                              @Autowired(uniqueName = "instaCash") Bank bank) {
        this.creditCardValidator = creditCardValidator;
        this.bank = bank;
    }

    public PaymentInfo createCreditCardPaymentInfo(Idul idul, CreditCardDto creditCardDto) {
        CreditCard creditCard =
                new CreditCard(creditCardDto.cardNumber(), creditCardDto.cardCvc(), creditCardDto.cardExpiration());

        if (!creditCardValidator.isValid(creditCard)) {
            throw new InvalidCreditCardException(creditCard);
        }

        return new PaymentInfo(creditCard, UUID.randomUUID().toString(), bank);
    }
}
