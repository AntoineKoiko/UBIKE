package ca.ulaval.glo4003.sulvlo.payment.service;

import ca.ulaval.glo4003.sulvlo.account.domain.AccountId;
import ca.ulaval.glo4003.sulvlo.pass.domain.BasicPassOrderDto;
import ca.ulaval.glo4003.sulvlo.pass.domain.params.BillingType;
import ca.ulaval.glo4003.sulvlo.pass.domain.params.Frequency;
import ca.ulaval.glo4003.sulvlo.pass.domain.params.PassTimeDuration;
import ca.ulaval.glo4003.sulvlo.payment.domain.buyer.PassBuyer;
import ca.ulaval.glo4003.sulvlo.payment.domain.buyer.PassBuyerRepository;
import ca.ulaval.glo4003.sulvlo.payment.service.dto.PaymentDto;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.UUID;

import static ca.ulaval.glo4003.sulvlo.account.domain.AccountValidDataHelper.ACCOUNT_ID;
import static ca.ulaval.glo4003.sulvlo.term.domain.TermValidDataHelper.TERM;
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
	void givenBasicPassOrderDto_whenAddToOrder_thenOrderIsAddedToPassBuyer() {
		//given
		AccountId accountId = ACCOUNT_ID;
		BasicPassOrderDto basicPassOrderDto =
				new BasicPassOrderDto(TERM, PassTimeDuration.OPTION_10_MINUTES, Frequency.UNLIMITED,
						BillingType.AFTER_EACH_USE);
		when(passBuyerRepository.findByAccountId(accountId)).thenReturn(passBuyer);
		//when
		buyerService.addToOrder(accountId, basicPassOrderDto);
		//then
		verify(passBuyer).addPassOrder(basicPassOrderDto);
	}


	@Test
	void givenBasicPassOrderDto_whenAddToOrder_thenPassBuyerIsUpdated() {
		//given
		AccountId accountId = ACCOUNT_ID;
		BasicPassOrderDto basicPassOrderDto =
				new BasicPassOrderDto(TERM, PassTimeDuration.OPTION_10_MINUTES, Frequency.UNLIMITED,
						BillingType.AFTER_EACH_USE);
		when(passBuyerRepository.findByAccountId(accountId)).thenReturn(passBuyer);
		//when
		buyerService.addToOrder(accountId, basicPassOrderDto);
		//then
		verify(passBuyerRepository).update(passBuyer);
	}

	@Test
	void givenPaymentDto_whenPayForOrder_thenBuyAllPasses() {
		//given
		AccountId accountId = ACCOUNT_ID;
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
	void givenPaymentDto_whenPayForOrder_thenBuyerIsUpdated() {
		//given
		AccountId accountId = ACCOUNT_ID;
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