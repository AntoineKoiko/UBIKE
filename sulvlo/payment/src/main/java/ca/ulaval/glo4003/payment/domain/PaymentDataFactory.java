package ca.ulaval.glo4003.payment.domain;

import ca.ulaval.glo4003.injection.domain.annotation.Component;
import ca.ulaval.glo4003.payment.service.PaymentDataDto;

import java.util.UUID;

@Component(uniqueName = "paymentDataFactory")
public class PaymentDataFactory {
    public PaymentData create(PaymentDataDto paymentDataDto) {
        return new PaymentData(
                UUID.randomUUID(),
                paymentDataDto.userID(),
                paymentDataDto.cardNumber(),
                paymentDataDto.cardCvc(),
                paymentDataDto.cardExpiration(),
                false
        );
    }

}
