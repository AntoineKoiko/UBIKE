package ca.ulaval.glo4003.sulvlo.payment.infra.memory.factory;

import ca.ulaval.glo4003.locator.domain.annotation.Autowired;
import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.sulvlo.payment.domain.billing.Bank;
import ca.ulaval.glo4003.sulvlo.payment.domain.billing.CreditCard;
import ca.ulaval.glo4003.sulvlo.payment.domain.billing.PaymentInfo;
import ca.ulaval.glo4003.sulvlo.payment.infra.CreditCardDto;
import ca.ulaval.glo4003.sulvlo.payment.infra.PaymentInfoInfraDto;

@Component(uniqueName = "paymentInfoMemoryFactory")
public class PaymentInfoMemoryFactory {
    private final Bank bank;

    public PaymentInfoMemoryFactory(@Autowired(uniqueName = "instaCash") Bank bank) {
        this.bank = bank;
    }

    public PaymentInfo createPaymentInfo(PaymentInfoInfraDto paymentInfoInfraDto) {
        CreditCardDto creditCardDto = paymentInfoInfraDto.creditCardDto();
        return new PaymentInfo(new CreditCard(creditCardDto.cardNumber(), creditCardDto.cardCvc(), creditCardDto.cardExpiration()),
                paymentInfoInfraDto.paymentInfoNumber(), bank);
    }
}
