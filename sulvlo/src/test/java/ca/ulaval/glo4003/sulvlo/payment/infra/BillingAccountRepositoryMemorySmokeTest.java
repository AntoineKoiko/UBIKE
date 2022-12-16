package ca.ulaval.glo4003.sulvlo.payment.infra;

import ca.ulaval.glo4003.sulvlo.account.domain.AccountException;
import ca.ulaval.glo4003.sulvlo.account.domain.AccountId;
import ca.ulaval.glo4003.sulvlo.account.domain.identification.Idul;
import ca.ulaval.glo4003.sulvlo.docgen.domain.generator.ReceiptGenerator;
import ca.ulaval.glo4003.sulvlo.payment.domain.billing.*;
import ca.ulaval.glo4003.sulvlo.payment.domain.exception.InvalidCreditCardException;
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
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.ArrayList;

import static ca.ulaval.glo4003.sulvlo.account.domain.AccountValidDataHelper.getIDUL;
import static ca.ulaval.glo4003.sulvlo.payment.domain.PaymentValidDataHelper.INVOICE;
import static ca.ulaval.glo4003.sulvlo.payment.domain.PaymentValidDataHelper.getPaymentInfo;

@ExtendWith(MockitoExtension.class)
class BillingAccountRepositoryMemorySmokeTest {
	private BillingAccountRepository billingAccountRepository;
	private PaymentInfoRepository paymentInfoRepository;
	@Mock
	private Bank bank;
	@Mock
	private ReceiptGenerator receiptGenerator;

	@BeforeEach
	void setUpInMemoryBillingAccountRepository() {
		paymentInfoRepository =
				new PaymentInfoRepositoryImpl(new PaymentInfoDtoDaoImpl(new ArrayList<>()),
						new PaymentInfoMemoryAssembler(), new PaymentInfoMemoryFactory(bank));
		billingAccountRepository = getBillingAccountRepository(bank, paymentInfoRepository, receiptGenerator);
	}

	public static BillingAccountRepositoryImpl getBillingAccountRepository(Bank bank,
	                                                                       PaymentInfoRepository paymentInfoRepository,
	                                                                       ReceiptGenerator receiptGenerator) {
		BillingAccountMemoryFactory billingAccountMemoryFactory =
				new BillingAccountMemoryFactory(new PaymentInfoMemoryFactory(bank), receiptGenerator);
		InvoiceDtoDao invoiceDtoDao = new InvoiceDtoDaoImpl(new ArrayList<>());
		return new BillingAccountRepositoryImpl(billingAccountMemoryFactory, invoiceDtoDao,
				paymentInfoRepository, new InvoiceMemoryAssembler(new PaymentInfoMemoryAssembler()));
	}

	@Test
	void givenAnyIdul_whenFindByIdul_thenBillingAccountForIdulIsRetrieved()
			throws InvalidCreditCardException, AccountException {
		//given
		Idul idul = getIDUL();
		//when
		BillingAccount billingAccount = billingAccountRepository.findAnyByAccountId(new AccountId(idul));
		//then
		Assertions.assertEquals(idul, billingAccount.getAccountId().getIdul().get());
	}

	@Test
	void givenBillingAccountWithUpdatedInvoices_whenUpdate_thenBillingAccountIsUpdated()
			throws InvalidCreditCardException, AccountException {
		//given
		Idul idul = getIDUL();
		BillingAccount billingAccount = billingAccountRepository.findAnyByAccountId(new AccountId(idul));
		int size = billingAccount.getInvoices().size();
		billingAccount.getInvoices().add(INVOICE);
		//when
		billingAccountRepository.update(billingAccount);
		//then
		Assertions.assertEquals(size + 1,
				billingAccountRepository.findAnyByAccountId(new AccountId(idul)).getInvoices().size());
	}

	@Test
	void givenPaymentInfoForIdul_whenFindByIdulWithPaymentInfoNumber_thenBillingAccountIsFound()
			throws AccountException, InvalidCreditCardException {
		//given
		Idul idul = getIDUL();
		PaymentInfo paymentInfo = getPaymentInfo(bank);
		paymentInfoRepository.save(paymentInfo, new AccountId(idul));
		//when
		BillingAccount billingAccount =
				billingAccountRepository.findByAccountIdWithPaymentInfoNumber(new AccountId(idul),
						paymentInfo.paymentInfoNumber());
		//then
		Assertions.assertNotNull(billingAccount);
	}
}