package ca.ulaval.glo4003.sulvlo.payment.service;

import ca.ulaval.glo4003.sulvlo.account.domain.AccountId;
import ca.ulaval.glo4003.sulvlo.pass.domain.BasicPassOrderDto;
import ca.ulaval.glo4003.sulvlo.pass.domain.params.BillingType;
import ca.ulaval.glo4003.sulvlo.pass.domain.params.Frequency;
import ca.ulaval.glo4003.sulvlo.pass.domain.params.PassTimeDuration;
import ca.ulaval.glo4003.sulvlo.payment.domain.buyer.PassBuyer;
import ca.ulaval.glo4003.sulvlo.payment.domain.buyer.PassBuyerRepository;
import ca.ulaval.glo4003.sulvlo.payment.domain.exception.DuplicatePassOrderException;
import ca.ulaval.glo4003.sulvlo.payment.domain.exception.InvalidCreditCardException;
import ca.ulaval.glo4003.sulvlo.payment.domain.exception.NoPaymentInfoFound;
import ca.ulaval.glo4003.sulvlo.payment.domain.exception.OrderParamException;
import ca.ulaval.glo4003.sulvlo.payment.service.dto.PaymentDto;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.UUID;

import static ca.ulaval.glo4003.sulvlo.account.domain.AccountValidDataHelper.getAccountId;
import static ca.ulaval.glo4003.sulvlo.term.domain.TermValidDataHelper.getTerm;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class BuyerServiceTest {
	@Mock
	private PassBuyerRepository passBuyerRepository;
	@InjectMocks
	private BuyerService buyerService;
	@Mock
	private PassBuyer passBuyer;

	@Test
	void givenBasicPassOrderDto_whenAddToOrder_thenOrderIsAddedToPassBuyer()
			throws InvalidCreditCardException, OrderParamException, DuplicatePassOrderException {
		//given
		AccountId accountId = getAccountId();
		BasicPassOrderDto basicPassOrderDto =
				new BasicPassOrderDto(getTerm(), PassTimeDuration.OPTION_10_MINUTES, Frequency.UNLIMITED,
						BillingType.AFTER_EACH_USE);
		when(passBuyerRepository.findByAccountId(accountId)).thenReturn(passBuyer);
		//when
		buyerService.addToOrder(accountId, basicPassOrderDto);
		//then
		verify(passBuyer).addPassOrder(basicPassOrderDto);
	}


	@Test
	void givenBasicPassOrderDto_whenAddToOrder_thenPassBuyerIsUpdated()
			throws InvalidCreditCardException, OrderParamException, DuplicatePassOrderException {
		//given
		AccountId accountId = getAccountId();
		BasicPassOrderDto basicPassOrderDto =
				new BasicPassOrderDto(getTerm(), PassTimeDuration.OPTION_10_MINUTES, Frequency.UNLIMITED,
						BillingType.AFTER_EACH_USE);
		when(passBuyerRepository.findByAccountId(accountId)).thenReturn(passBuyer);
		//when
		buyerService.addToOrder(accountId, basicPassOrderDto);
		//then
		verify(passBuyerRepository).update(passBuyer);
	}

	@Test
	void givenPaymentDto_whenPayForOrder_thenBuyAllPasses() throws NoPaymentInfoFound, InvalidCreditCardException {
		//given
		AccountId accountId = getAccountId();
		PaymentDto paymentDto =
				new PaymentDto(UUID.randomUUID().toString());
		when(passBuyerRepository.findByIdulAndPaymentInfoNumber(accountId, paymentDto.paymentInfoNumber())).thenReturn(
				passBuyer);
		//when
		buyerService.payForOrder(accountId, paymentDto);
		//then
		verify(passBuyer).buyAllPasses();
	}


	@Test
	void givenPaymentDto_whenPayForOrder_thenBuyerIsUpdated() throws NoPaymentInfoFound, InvalidCreditCardException {
		//given
		AccountId accountId = getAccountId();
		PaymentDto paymentDto =
				new PaymentDto(UUID.randomUUID().toString());
		when(passBuyerRepository.findByIdulAndPaymentInfoNumber(accountId, paymentDto.paymentInfoNumber())).thenReturn(
				passBuyer);
		//when
		buyerService.payForOrder(accountId, paymentDto);
		//then
		verify(passBuyerRepository).update(passBuyer);
	}
}