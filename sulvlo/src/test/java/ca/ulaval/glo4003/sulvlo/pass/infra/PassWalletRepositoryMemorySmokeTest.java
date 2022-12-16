package ca.ulaval.glo4003.sulvlo.pass.infra;

import ca.ulaval.glo4003.sulvlo.account.domain.AccountId;
import ca.ulaval.glo4003.sulvlo.docgen.domain.generator.ReceiptGenerator;
import ca.ulaval.glo4003.sulvlo.pass.domain.Pass;
import ca.ulaval.glo4003.sulvlo.pass.domain.PassWallet;
import ca.ulaval.glo4003.sulvlo.pass.domain.PassWalletRepository;
import ca.ulaval.glo4003.sulvlo.pass.domain.WhitePass;
import ca.ulaval.glo4003.sulvlo.pass.infra.memory.PassDaoImpl;
import ca.ulaval.glo4003.sulvlo.pass.infra.memory.PassDtoMemoryAssembler;
import ca.ulaval.glo4003.sulvlo.pass.infra.memory.PassMemoryFactory;
import ca.ulaval.glo4003.sulvlo.pass.infra.memory.PassWalletRepositoryImpl;
import ca.ulaval.glo4003.sulvlo.payment.domain.billing.Bank;
import ca.ulaval.glo4003.sulvlo.payment.domain.billing.BillingAccountRepository;
import ca.ulaval.glo4003.sulvlo.payment.domain.billing.PaymentInfoRepository;
import ca.ulaval.glo4003.sulvlo.payment.domain.exception.InvalidCreditCardException;
import ca.ulaval.glo4003.sulvlo.payment.infra.InvoiceDtoDao;
import ca.ulaval.glo4003.sulvlo.payment.infra.PaymentInfoDtoDao;
import ca.ulaval.glo4003.sulvlo.payment.infra.memory.assembler.InvoiceMemoryAssembler;
import ca.ulaval.glo4003.sulvlo.payment.infra.memory.assembler.PaymentInfoMemoryAssembler;
import ca.ulaval.glo4003.sulvlo.payment.infra.memory.dao.InvoiceDtoDaoImpl;
import ca.ulaval.glo4003.sulvlo.payment.infra.memory.dao.PaymentInfoDtoDaoImpl;
import ca.ulaval.glo4003.sulvlo.payment.infra.memory.factory.BillingAccountMemoryFactory;
import ca.ulaval.glo4003.sulvlo.payment.infra.memory.factory.PaymentInfoMemoryFactory;
import ca.ulaval.glo4003.sulvlo.payment.infra.memory.repository.BillingAccountRepositoryImpl;
import ca.ulaval.glo4003.sulvlo.payment.infra.memory.repository.PaymentInfoRepositoryImpl;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import static ca.ulaval.glo4003.sulvlo.account.domain.AccountValidDataHelper.getAccountId;
import static org.mockito.Mockito.mock;

@ExtendWith(MockitoExtension.class)
class PassWalletRepositoryMemorySmokeTest {
	private PassWalletRepository passWalletRepository;


	@BeforeEach
	void setUpInMemoryPassWalletRepository() {
		PassDao passDao = new PassDaoImpl(new ArrayList<>(), new ArrayList<>());
		BillingAccountRepository billingAccountRepository =
				createBillingAccountRepositoryInMemory(mock(Bank.class), mock(ReceiptGenerator.class));
		passWalletRepository =
				new PassWalletRepositoryImpl(passDao, new PassDtoMemoryAssembler(), new PassMemoryFactory(),
						billingAccountRepository);
	}

	private BillingAccountRepository createBillingAccountRepositoryInMemory(Bank bank,
	                                                                        ReceiptGenerator receiptGenerator) {
		PaymentInfoMemoryFactory paymentInfoMemoryFactory = new PaymentInfoMemoryFactory(bank);
		BillingAccountMemoryFactory billingAccountMemoryFactory =
				new BillingAccountMemoryFactory(paymentInfoMemoryFactory, receiptGenerator);
		InvoiceDtoDao invoiceDtoDao = new InvoiceDtoDaoImpl(new ArrayList<>());
		PaymentInfoDtoDao paymentInfoDtoDao = new PaymentInfoDtoDaoImpl(new ArrayList<>());
		PaymentInfoMemoryAssembler paymentInfoMemoryAssembler = new PaymentInfoMemoryAssembler();
		PaymentInfoRepository paymentInfoRepository =
				new PaymentInfoRepositoryImpl(paymentInfoDtoDao, paymentInfoMemoryAssembler, paymentInfoMemoryFactory);
		return new BillingAccountRepositoryImpl(billingAccountMemoryFactory, invoiceDtoDao, paymentInfoRepository,
				new InvoiceMemoryAssembler(paymentInfoMemoryAssembler));
	}


	@Test
	void givenIdulWithNoPassWallet_whenFindByIdul_thenAValidPassWalletIsFoundWithNoValidPasses()
			throws InvalidCreditCardException {
		//given
		AccountId accountId = getAccountId();
		//when
		PassWallet passWallet = passWalletRepository.findByAccountId(accountId);
		//then
		Assertions.assertFalse(passWallet.hasValidPass());
	}

	@Test
	void givenPassWalletWithAddedPass_whenUpdate_thenPassWalletHasAddedPass() throws InvalidCreditCardException {
		//given
		AccountId accountId = getAccountId();
		PassWallet passWallet = passWalletRepository.findByAccountId(accountId);
		int oldPassWalletSize = passWallet.getPasses().size();
		List<Pass> addedPasses = List.of(new WhitePass(UUID.randomUUID().toString()));
		passWallet.addPass(addedPasses);
		//when
		passWalletRepository.update(passWallet);
		//then
		Assertions.assertEquals(oldPassWalletSize + addedPasses.size(),
				passWalletRepository.findByAccountId(accountId).getPasses().size());
	}
}