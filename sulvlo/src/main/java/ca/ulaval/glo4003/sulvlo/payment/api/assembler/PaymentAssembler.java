package ca.ulaval.glo4003.sulvlo.payment.api.assembler;

import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.sulvlo.payment.api.request.CreditInfoCreationRequest;
import ca.ulaval.glo4003.sulvlo.payment.api.response.NewPaymentResponse;
import ca.ulaval.glo4003.sulvlo.payment.api.response.PaymentInfoDetailsResponse;
import ca.ulaval.glo4003.sulvlo.payment.api.response.PaymentInfoResponse;
import ca.ulaval.glo4003.sulvlo.payment.domain.billing.PaymentInfo;
import ca.ulaval.glo4003.sulvlo.payment.service.PaymentInfoDetailsDto;
import ca.ulaval.glo4003.sulvlo.payment.service.dto.CreditCardDto;

import java.security.InvalidParameterException;
import java.time.YearMonth;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.List;

@Component(uniqueName = "paymentAssembler")
public class PaymentAssembler {
	private static final DateTimeFormatter DATE_TIME_FORMATTER = DateTimeFormatter.ofPattern("MM/yy");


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
		String cardNumber = requestData.getCardNumber();
		String cardCvc = requestData.getCardCvc();
		try {
			YearMonth cardExpiration = YearMonth.parse(requestData.getCardExpiration(), DATE_TIME_FORMATTER);
			return new CreditCardDto(cardNumber, cardCvc, cardExpiration);
		} catch (DateTimeParseException e) {
			throw new InvalidParameterException(
					"CardExpiration is not a valid year month. Update your request to MM/yy format.");
		}
	}


	public PaymentInfoDetailsResponse payInfoToResponse(PaymentInfoDetailsDto paymentInfoDetailsDto) {
		PaymentInfoDetailsResponse paymentInfoDetailsResponse = new PaymentInfoDetailsResponse();
		paymentInfoDetailsResponse.setPaymentInfoNumber(paymentInfoDetailsDto.paymentInfoNumber());
		paymentInfoDetailsResponse.setLastCardNumber(paymentInfoDetailsDto.lastCardNumber());
		return paymentInfoDetailsResponse;
	}
}
