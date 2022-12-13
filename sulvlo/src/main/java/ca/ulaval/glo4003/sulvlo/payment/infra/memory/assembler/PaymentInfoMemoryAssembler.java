package ca.ulaval.glo4003.sulvlo.payment.infra.memory.assembler;

import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.sulvlo.account.domain.identification.Idul;
import ca.ulaval.glo4003.sulvlo.payment.domain.billing.CreditCard;
import ca.ulaval.glo4003.sulvlo.payment.domain.billing.PaymentInfo;
import ca.ulaval.glo4003.sulvlo.payment.infra.CreditCardDto;
import ca.ulaval.glo4003.sulvlo.payment.infra.PaymentInfoInfraDto;

@Component(uniqueName = "paymentInfoMemoryAssembler")
public class PaymentInfoMemoryAssembler {
    public PaymentInfoInfraDto toDto(Idul idul, PaymentInfo paymentInfo) {
        CreditCard creditCard = paymentInfo.creditCard();

        return new PaymentInfoInfraDto(idul, new CreditCardDto(creditCard.getCardNumber(),
                creditCard.getCardCvc(), creditCard.getCardExpiration()), paymentInfo.paymentInfoNumber());
    }
}
