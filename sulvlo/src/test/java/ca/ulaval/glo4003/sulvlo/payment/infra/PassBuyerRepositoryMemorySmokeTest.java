package ca.ulaval.glo4003.sulvlo.payment.infra;

import ca.ulaval.glo4003.sulvlo.account.domain.AccountId;
import ca.ulaval.glo4003.sulvlo.docgen.domain.generator.AccActivationGenerator;
import ca.ulaval.glo4003.sulvlo.docgen.domain.generator.ReceiptGenerator;
import ca.ulaval.glo4003.sulvlo.pass.domain.PassFactory;
import ca.ulaval.glo4003.sulvlo.pass.domain.PassWallet;
import ca.ulaval.glo4003.sulvlo.pass.infra.memory.PassDaoImpl;
import ca.ulaval.glo4003.sulvlo.pass.infra.memory.PassDtoMemoryAssembler;
import ca.ulaval.glo4003.sulvlo.pass.infra.memory.PassMemoryFactory;
import ca.ulaval.glo4003.sulvlo.pass.infra.memory.PassWalletRepositoryImpl;
import ca.ulaval.glo4003.sulvlo.payment.domain.billing.*;
import ca.ulaval.glo4003.sulvlo.payment.domain.buyer.PassBuyer;
import ca.ulaval.glo4003.sulvlo.payment.domain.buyer.PassBuyerRepository;
import ca.ulaval.glo4003.sulvlo.payment.domain.exception.InvalidCreditCardException;
import ca.ulaval.glo4003.sulvlo.payment.infra.memory.assembler.PaymentInfoMemoryAssembler;
import ca.ulaval.glo4003.sulvlo.payment.infra.memory.dao.BasicPassOrderDtoDaoImpl;
import ca.ulaval.glo4003.sulvlo.payment.infra.memory.dao.PaymentInfoDtoDaoImpl;
import ca.ulaval.glo4003.sulvlo.payment.infra.memory.factory.PassBuyerMemoryFactory;
import ca.ulaval.glo4003.sulvlo.payment.infra.memory.factory.PaymentInfoMemoryFactory;
import ca.ulaval.glo4003.sulvlo.payment.infra.memory.repository.BillingAccountRepositoryImpl;
import ca.ulaval.glo4003.sulvlo.payment.infra.memory.repository.PassBuyerRepositoryImpl;
import ca.ulaval.glo4003.sulvlo.payment.infra.memory.repository.PaymentInfoRepositoryImpl;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.ArrayList;
import java.util.Optional;

import static ca.ulaval.glo4003.sulvlo.account.domain.AccountValidDataHelper.getAccountId;
import static ca.ulaval.glo4003.sulvlo.payment.domain.PaymentValidDataHelper.getPaymentInfo;
import static ca.ulaval.glo4003.sulvlo.payment.infra.BillingAccountRepositoryMemorySmokeTest.getBillingAccountRepository;

@ExtendWith(MockitoExtension.class)
class PassBuyerRepositoryMemorySmokeTest {
	private PassBuyerRepository passBuyerRepository;
	private PaymentInfoRepository paymentInfoRepository;
	@Mock
	private Bank bank;
	@Mock
	private AccActivationGenerator accActivationGenerator;
	@Mock
	private ReceiptGenerator receiptGenerator;

	@BeforeEach
	void setUp() {
		paymentInfoRepository =
				new PaymentInfoRepositoryImpl(new PaymentInfoDtoDaoImpl(new ArrayList<>()),
						new PaymentInfoMemoryAssembler(), new PaymentInfoMemoryFactory(bank));
		BillingAccountRepositoryImpl billingAccountRepository =
				getBillingAccountRepository(bank, paymentInfoRepository, receiptGenerator);
		PassWalletRepositoryImpl passWalletRepository =
				new PassWalletRepositoryImpl(new PassDaoImpl(new ArrayList<>(), new ArrayList<>()),
						new PassDtoMemoryAssembler(),
						new PassMemoryFactory(),
						billingAccountRepository);
		passBuyerRepository =
				new PassBuyerRepositoryImpl(new PassBuyerMemoryFactory(accActivationGenerator, new PassFactory()),
						passWalletRepository, new BasicPassOrderDtoDaoImpl(new ArrayList<>()),
						billingAccountRepository);
	}

	@Test
	void givenUnSavedPassBuyer_whenSave_thenPassBuyerCanBeRetrieved() throws InvalidCreditCardException {
		//given
		AccountId accountId = getAccountId();
		PassBuyer passBuyer = getPassBuyer(accountId);
		//when
		passBuyerRepository.save(passBuyer);
		//then
		Assertions.assertEquals(passBuyer.getAccountId(),
				passBuyerRepository.findByAccountId(accountId).getAccountId());
	}

	private PassBuyer getPassBuyer(AccountId accountId) {
		return new PassBuyer(accountId, new ArrayList<>(), new PassWallet(new ArrayList<>(), accountId),
				new PassFactory(), accActivationGenerator,
				new BillingAccount(new ArrayList<>(), accountId, new InvoiceFactory(Optional.empty()),
						receiptGenerator));
	}

	@Test
	void givenPassBuyerWithPaymentInfo_whenFind_thenPassBuyerCanBeRetrieved() throws InvalidCreditCardException {
		//given
		AccountId accountId = getAccountId();
		PassBuyer passBuyer = getPassBuyer(accountId);
		PaymentInfo paymentInfo = getPaymentInfo(bank);
		passBuyerRepository.save(passBuyer);
		paymentInfoRepository.save(paymentInfo, accountId);
		//when
		PassBuyer foundPassBuyer =
				passBuyerRepository.findByIdulAndPaymentInfoNumber(accountId, paymentInfo.paymentInfoNumber());
		//then
		Assertions.assertNotNull(foundPassBuyer);
	}
}