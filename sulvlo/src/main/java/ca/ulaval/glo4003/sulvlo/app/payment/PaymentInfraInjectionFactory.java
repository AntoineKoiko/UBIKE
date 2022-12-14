package ca.ulaval.glo4003.sulvlo.app.payment;

import ca.ulaval.glo4003.locator.domain.annotation.Autowired;
import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.locator.domain.annotation.InjectionFactory;
import ca.ulaval.glo4003.sulvlo.docgen.domain.generator.ReceiptGenerator;
import ca.ulaval.glo4003.sulvlo.payment.domain.billing.Bank;
import ca.ulaval.glo4003.sulvlo.payment.domain.billing.BillingAccountRepository;
import ca.ulaval.glo4003.sulvlo.payment.domain.billing.PaymentInfoRepository;
import ca.ulaval.glo4003.sulvlo.payment.infra.*;
import ca.ulaval.glo4003.sulvlo.payment.infra.memory.assembler.InvoiceMemoryAssembler;
import ca.ulaval.glo4003.sulvlo.payment.infra.memory.assembler.PaymentInfoMemoryAssembler;
import ca.ulaval.glo4003.sulvlo.payment.infra.memory.factory.BillingAccountMemoryFactory;
import ca.ulaval.glo4003.sulvlo.payment.infra.memory.factory.PaymentInfoMemoryFactory;
import ca.ulaval.glo4003.sulvlo.payment.infra.memory.repository.BillingAccountRepositoryImpl;
import ca.ulaval.glo4003.sulvlo.payment.infra.memory.repository.PaymentInfoRepositoryImpl;

import java.util.ArrayList;
import java.util.List;

@InjectionFactory
public class PaymentInfraInjectionFactory {
	@Component(uniqueName = "invoiceInfraDtos")
	public List<InvoiceInfraDto> createInvoices() {
		return new ArrayList<>();
	}

	@Component(uniqueName = "basicPassOrderInfraDtos")
	public List<BasicPassOrderInfraDto> createBasicPassOrderInfraDtos() {
		return new ArrayList<>();
	}

	@Component(uniqueName = "paymentInfoInfraDtos")
	public List<PaymentInfoInfraDto> createPaymentInfoInfraDtos() {
		return new ArrayList<>();
	}

	@Component(uniqueName = "paymentInfoRepository")
	public PaymentInfoRepository createPaymentInfoRepository(
			@Autowired(uniqueName = "paymentInfoDtoDao") PaymentInfoDtoDao paymentInfoDtoDao,
			@Autowired(uniqueName = "instaCash") Bank bank) {
		return new PaymentInfoRepositoryImpl(paymentInfoDtoDao, new PaymentInfoMemoryAssembler(),
				new PaymentInfoMemoryFactory(bank));
	}

	@Component(uniqueName = "billingAccountRepository")
	public BillingAccountRepository createBillingAccountRepository(@Autowired(uniqueName = "instaCash") Bank bank,
	                                                               @Autowired(uniqueName = "receiptGenerator") ReceiptGenerator receiptGenerator,
	                                                               @Autowired(uniqueName = "invoiceDtoDao") InvoiceDtoDao invoiceDtoDao,
	                                                               @Autowired(uniqueName = "paymentInfoRepository") PaymentInfoRepository paymentInfoRepository) {
		BillingAccountMemoryFactory billingAccountMemoryFactory =
				new BillingAccountMemoryFactory(new PaymentInfoMemoryFactory(bank), receiptGenerator);
		InvoiceMemoryAssembler invoiceMemoryAssembler = new InvoiceMemoryAssembler(new PaymentInfoMemoryAssembler());
		return new BillingAccountRepositoryImpl(billingAccountMemoryFactory, invoiceDtoDao, paymentInfoRepository,
				invoiceMemoryAssembler);
	}
}
