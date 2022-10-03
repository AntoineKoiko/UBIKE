package ca.ulaval.glo4003.payment.api;

import ca.ulaval.glo4003.common.domain.util.FieldValidationUtil;
import ca.ulaval.glo4003.injection.domain.annotation.Component;
import ca.ulaval.glo4003.payment.api.request.PaymentDataCreationRequest;
import ca.ulaval.glo4003.payment.service.PaymentDataDto;

import java.time.LocalDate;

@Component(uniqueName = "paymentDataAssembler")
public class PaymentDataAssembler {

    public PaymentDataDto toDto(String userId, PaymentDataCreationRequest requestData) {
        String cardNumber = FieldValidationUtil.validateNotEmptyNotNullString(requestData.cardNumber(), "cardNumber");
        String cardCvc = FieldValidationUtil.validateNotEmptyNotNullString(requestData.cardCvc(), "cardCvc");
        LocalDate cardExpiration = FieldValidationUtil.validateDate(requestData.cardExpiration(), "cardExpiration");
        return new PaymentDataDto(userId, cardNumber, cardCvc, cardExpiration);
    }
}
