package ca.ulaval.glo4003.sulvlo.payment.infra.memory.repository;

import ca.ulaval.glo4003.sulvlo.account.domain.AccountId;
import ca.ulaval.glo4003.sulvlo.payment.domain.billing.*;
import ca.ulaval.glo4003.sulvlo.payment.domain.exception.InvalidCreditCardException;
import ca.ulaval.glo4003.sulvlo.payment.infra.InvoiceDtoDao;
import ca.ulaval.glo4003.sulvlo.payment.infra.InvoiceInfraDto;
import ca.ulaval.glo4003.sulvlo.payment.infra.memory.assembler.InvoiceMemoryAssembler;
import ca.ulaval.glo4003.sulvlo.payment.infra.memory.factory.BillingAccountMemoryFactory;

import java.util.List;
import java.util.Optional;


public class BillingAccountRepositoryImpl implements BillingAccountRepository {
	private final BillingAccountMemoryFactory billingAccountMemoryFactory;
	private final InvoiceDtoDao invoiceDtoDao;
	private final PaymentInfoRepository paymentInfoRepository;
	private final InvoiceMemoryAssembler invoiceMemoryAssembler;

	public BillingAccountRepositoryImpl(BillingAccountMemoryFactory billingAccountMemoryFactory,
	                                    InvoiceDtoDao invoiceDtoDao,
	                                    PaymentInfoRepository paymentInfoRepository,
	                                    InvoiceMemoryAssembler invoiceMemoryAssembler) {
		this.billingAccountMemoryFactory = billingAccountMemoryFactory;
		this.invoiceDtoDao = invoiceDtoDao;
		this.paymentInfoRepository = paymentInfoRepository;
		this.invoiceMemoryAssembler = invoiceMemoryAssembler;
	}

	@Override
	public BillingAccount findByAccountIdWithPaymentInfoNumber(AccountId accountId, String paymentInfoNumber)
			throws InvalidCreditCardException {
		List<InvoiceInfraDto> invoiceInfraDtos = invoiceDtoDao.findByAccountUniqueId(accountId.getUniqueId());
		Optional<PaymentInfo> paymentInfo = paymentInfoRepository.findPaymentInfo(paymentInfoNumber, accountId);

		return billingAccountMemoryFactory.createBillingAccount(invoiceInfraDtos, accountId,
				new InvoiceFactory(paymentInfo));
	}

	@Override
	public BillingAccount findAnyByAccountId(AccountId accountId) throws InvalidCreditCardException {
		List<InvoiceInfraDto> invoiceInfraDtos = invoiceDtoDao.findByAccountUniqueId(accountId.getUniqueId());
		Optional<PaymentInfo> paymentInfo = paymentInfoRepository.findPaymentInfo(accountId).stream().findAny();

		return billingAccountMemoryFactory.createBillingAccount(invoiceInfraDtos, accountId,
				new InvoiceFactory(paymentInfo));
	}

	@Override
	public void update(BillingAccount billingAccount) {
		billingAccount.getInvoices()
				.stream()
				.map(invoice -> invoiceMemoryAssembler.toDto(billingAccount.getAccountId(), invoice))
				.forEach(invoiceDtoDao::update);
	}
}
