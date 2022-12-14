package ca.ulaval.glo4003.sulvlo.payment.api.assembler;

import ca.ulaval.glo4003.common.domain.util.FieldValidationUtil;
import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.sulvlo.payment.api.request.CreditInfoCreationRequest;
import ca.ulaval.glo4003.sulvlo.payment.api.response.NewPaymentResponse;
import ca.ulaval.glo4003.sulvlo.payment.api.response.PaymentInfoDetailsResponse;
import ca.ulaval.glo4003.sulvlo.payment.api.response.PaymentInfoResponse;
import ca.ulaval.glo4003.sulvlo.payment.domain.billing.PaymentInfo;
import ca.ulaval.glo4003.sulvlo.payment.service.PaymentInfoDetailsDto;
import ca.ulaval.glo4003.sulvlo.payment.service.dto.CreditCardDto;

import java.time.YearMonth;
import java.util.List;

@Component(uniqueName = "paymentAssembler")
public class PaymentAssembler {


    public NewPaymentResponse toResponse(PaymentInfo paymentInfo) {
        NewPaymentResponse paymentResponse = new NewPaymentResponse();
        paymentResponse.setPaymentNumber(paymentInfo.paymentInfoNumber());
        return paymentResponse;
    }

    public List<PaymentInfoResponse> payInfoToResponse(List<String> paymentInfoNumbers) {
        return paymentInfoNumbers.stream().map(paymentInfoNumber -> {
            PaymentInfoResponse paymentInfoResponse = new PaymentInfoResponse();
            paymentInfoResponse.setPaymentInfoNumber(paymentInfoNumber);
            return paymentInfoResponse;
        }).toList();
    }

    public CreditCardDto toDto(CreditInfoCreationRequest requestData) {

        String cardNumber =
                FieldValidationUtil.validateNotEmptyNotNullString(requestData.getCardNumber(), "cardNumber");

        String cardCvc = FieldValidationUtil.validateNotEmptyNotNullString(requestData.getCardCvc(), "cardCvc");

        YearMonth cardExpiration =
                FieldValidationUtil.validateYearMonth(requestData.getCardExpiration(), "cardExpiration");

        return new CreditCardDto(cardNumber, cardCvc, cardExpiration);
    }


    public PaymentInfoDetailsResponse payInfoToResponse(PaymentInfoDetailsDto paymentInfoDetailsDto) {
        PaymentInfoDetailsResponse paymentInfoDetailsResponse = new PaymentInfoDetailsResponse();
        paymentInfoDetailsResponse.setPaymentInfoNumber(paymentInfoDetailsDto.paymentInfoNumber());
        paymentInfoDetailsResponse.setLastCardNumber(paymentInfoDetailsDto.lastCardNumber());
        return paymentInfoDetailsResponse;
    }
}
