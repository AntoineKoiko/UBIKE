package ca.ulaval.glo4003.sulvlo.payment.service;

import ca.ulaval.glo4003.sulvlo.account.domain.AccountId;
import ca.ulaval.glo4003.sulvlo.payment.domain.billing.PaymentInfo;
import ca.ulaval.glo4003.sulvlo.payment.domain.billing.PaymentInfoFactory;
import ca.ulaval.glo4003.sulvlo.payment.domain.billing.PaymentInfoRepository;
import ca.ulaval.glo4003.sulvlo.payment.domain.exception.InvalidCreditCardException;
import ca.ulaval.glo4003.sulvlo.payment.service.dto.CreditCardDto;
import jakarta.ws.rs.NotFoundException;

import java.util.List;


public class PaymentInfoService {
	private final PaymentInfoRepository paymentInfoRepository;
	private final PaymentInfoFactory paymentInfoFactory;

	public PaymentInfoService(PaymentInfoRepository paymentInfoRepository,
	                          PaymentInfoFactory paymentInfoFactory) {
		this.paymentInfoRepository = paymentInfoRepository;
		this.paymentInfoFactory = paymentInfoFactory;
	}

	public PaymentInfo addPaymentInfo(AccountId accountId, CreditCardDto creditCardDto)
			throws InvalidCreditCardException {
		PaymentInfo paymentInfo = paymentInfoFactory.createCreditCardPaymentInfo(creditCardDto);
		paymentInfoRepository.save(paymentInfo, accountId);
		return paymentInfo;
	}

	public List<String> fetchAllPaymentInfoNumbers(AccountId accountId) throws InvalidCreditCardException {
		return paymentInfoRepository.findPaymentInfo(accountId).stream().map(PaymentInfo::paymentInfoNumber).toList();
	}

	public PaymentInfoDetailsDto fetchPaymentInfoDetails(String paymentInfoNumber, AccountId accountId)
			throws InvalidCreditCardException {
		return paymentInfoRepository.findPaymentInfo(paymentInfoNumber, accountId)
				.map(paymentInfo -> new PaymentInfoDetailsDto(paymentInfo.paymentInfoNumber(),
						paymentInfo.creditCard().getLastCardNumber()))
				.orElseThrow(() -> new NotFoundException("did not find paymentInfoNumber"));
	}
}
