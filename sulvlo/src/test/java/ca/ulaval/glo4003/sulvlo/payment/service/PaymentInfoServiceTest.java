package ca.ulaval.glo4003.sulvlo.payment.service;

import ca.ulaval.glo4003.sulvlo.account.domain.AccountId;
import ca.ulaval.glo4003.sulvlo.payment.domain.billing.PaymentInfo;
import ca.ulaval.glo4003.sulvlo.payment.domain.billing.PaymentInfoFactory;
import ca.ulaval.glo4003.sulvlo.payment.domain.billing.PaymentInfoRepository;
import ca.ulaval.glo4003.sulvlo.payment.domain.exception.InvalidCreditCardException;
import ca.ulaval.glo4003.sulvlo.payment.service.dto.CreditCardDto;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static ca.ulaval.glo4003.sulvlo.account.domain.AccountValidDataHelper.getAccountId;
import static ca.ulaval.glo4003.sulvlo.payment.domain.PaymentValidDataHelper.getCreditCard;
import static ca.ulaval.glo4003.sulvlo.payment.domain.PaymentValidDataHelper.getPaymentInfo;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class PaymentInfoServiceTest {
	@Mock
	private PaymentInfoRepository paymentInfoRepository;
	@Mock
	private PaymentInfoFactory paymentInfoFactory;
	@InjectMocks
	private PaymentInfoService paymentInfoService;

	@Test
	void givenPaymentInfos_whenFetchAllPaymentInfoNumbers_thenPaymentInfoNumberAreRetrieved()
			throws InvalidCreditCardException {
		//given
		AccountId accountId = getAccountId();
		List<PaymentInfo> paymentInfos = List.of(getPaymentInfo(null));
		when(paymentInfoRepository.findPaymentInfo(accountId)).thenReturn(paymentInfos);
		//when
		List<String> paymentInfoNumbers = paymentInfoService.fetchAllPaymentInfoNumbers(accountId);
		//then
		Assertions.assertEquals(paymentInfos.size(), paymentInfoNumbers.size());
	}


	@Test
	void givenPaymentInfos_whenFetchAllPaymentInfoNumbers_thenPaymentInfoDetailsDtoIsRetrieved()
			throws InvalidCreditCardException {
		//given
		AccountId accountId = getAccountId();
		PaymentInfo paymentInfo = getPaymentInfo(null);
		when(paymentInfoRepository.findPaymentInfo(paymentInfo.paymentInfoNumber(), accountId)).thenReturn(
				Optional.of(paymentInfo));
		//when
		PaymentInfoDetailsDto paymentInfoNumbers =
				paymentInfoService.fetchPaymentInfoDetails(paymentInfo.paymentInfoNumber(), accountId);
		//then
		Assertions.assertNotNull(paymentInfoNumbers);
	}

	@Test
	void givenCreditCardDto_whenAddPaymentInfo_thenNewPaymentInfoIsSaved() throws InvalidCreditCardException {
		//given
		AccountId accountId = getAccountId();
		CreditCardDto creditCardDto = new CreditCardDto(getCreditCard().getCardNumber(), getCreditCard().getCardCvc(),
				getCreditCard().getCardExpiration());
		PaymentInfo paymentInfo = mockPaymentFactory(creditCardDto);
		//when
		paymentInfoService.addPaymentInfo(accountId, creditCardDto);
		//then
		verify(paymentInfoRepository).save(paymentInfo, accountId);
	}

	private PaymentInfo mockPaymentFactory(CreditCardDto creditCardDto) throws InvalidCreditCardException {
		PaymentInfo paymentInfo = getPaymentInfo(null);
		when(paymentInfoFactory.createCreditCardPaymentInfo(creditCardDto)).thenReturn(paymentInfo);
		return paymentInfo;
	}

}