package ca.ulaval.glo4003.sulvlo.payment.infra;

import ca.ulaval.glo4003.sulvlo.account.domain.AccountId;
import ca.ulaval.glo4003.sulvlo.payment.domain.billing.Bank;
import ca.ulaval.glo4003.sulvlo.payment.domain.billing.PaymentInfo;
import ca.ulaval.glo4003.sulvlo.payment.domain.billing.PaymentInfoRepository;
import ca.ulaval.glo4003.sulvlo.payment.domain.exception.InvalidCreditCardException;
import ca.ulaval.glo4003.sulvlo.payment.infra.memory.assembler.PaymentInfoMemoryAssembler;
import ca.ulaval.glo4003.sulvlo.payment.infra.memory.dao.PaymentInfoDtoDaoImpl;
import ca.ulaval.glo4003.sulvlo.payment.infra.memory.factory.PaymentInfoMemoryFactory;
import ca.ulaval.glo4003.sulvlo.payment.infra.memory.repository.PaymentInfoRepositoryImpl;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static ca.ulaval.glo4003.sulvlo.account.domain.AccountValidDataHelper.getAccountId;
import static ca.ulaval.glo4003.sulvlo.payment.domain.PaymentValidDataHelper.getPaymentInfo;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.lenient;

@ExtendWith(MockitoExtension.class)
class PaymentInfoRepositoryMemorySmokeTest {
	private PaymentInfoRepository paymentInfoRepository;
	@Mock
	private Bank bank;

	@BeforeEach
	void setUpInMemoryBillingAccountRepository() {
		lenient().when(bank.chargeCreditCardFor(any(), any())).thenReturn(true);
		PaymentInfoDtoDao paymentInfoDtoDao = new PaymentInfoDtoDaoImpl(new ArrayList<>());
		PaymentInfoMemoryAssembler paymentInfoMemoryAssembler = new PaymentInfoMemoryAssembler();
		PaymentInfoMemoryFactory paymentInfoMemoryFactory = new PaymentInfoMemoryFactory(bank);

		paymentInfoRepository =
				new PaymentInfoRepositoryImpl(paymentInfoDtoDao, paymentInfoMemoryAssembler, paymentInfoMemoryFactory);
	}

	@Test
	void givenSavedPaymentInfoForIdul_whenFindPaymentInfoByIdul_thenAllPaymentInfoForIdulIsFound()
			throws InvalidCreditCardException {
		//given
		AccountId accountId = getAccountId();
		paymentInfoRepository.save(getPaymentInfo(bank), accountId);
		//when
		List<PaymentInfo> paymentInfo = paymentInfoRepository.findPaymentInfo(accountId);
		//then
		Assertions.assertEquals(1, paymentInfo.size());
	}

	@Test
	void givenSavedPaymentInfoForIdulAndPaymentInfoNumber_whenFindPaymentInfoByIdul_thenPaymentInfoForIdulIsFound()
			throws InvalidCreditCardException {
		//given
		AccountId accountId = getAccountId();
		PaymentInfo paymentInfo = getPaymentInfo(bank);
		paymentInfoRepository.save(paymentInfo, accountId);
		//when
		Optional<PaymentInfo>
				savedPaymentInfo =
				paymentInfoRepository.findPaymentInfo(paymentInfo.paymentInfoNumber(), accountId);
		//then
		Assertions.assertTrue(savedPaymentInfo.isPresent());
	}
}