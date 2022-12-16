package ca.ulaval.glo4003.sulvlo.payment.infra.memory.factory;

import ca.ulaval.glo4003.sulvlo.account.domain.AccountId;
import ca.ulaval.glo4003.sulvlo.docgen.domain.generator.ReceiptGenerator;
import ca.ulaval.glo4003.sulvlo.payment.domain.billing.BillingAccount;
import ca.ulaval.glo4003.sulvlo.payment.domain.billing.Invoice;
import ca.ulaval.glo4003.sulvlo.payment.domain.billing.InvoiceFactory;
import ca.ulaval.glo4003.sulvlo.payment.domain.exception.InvalidCreditCardException;
import ca.ulaval.glo4003.sulvlo.payment.infra.InvoiceInfraDto;
import ca.ulaval.glo4003.sulvlo.payment.infra.PaymentInfoInfraDto;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;


public class BillingAccountMemoryFactory {
	private final PaymentInfoMemoryFactory paymentInfoMemoryFactory;
	private final ReceiptGenerator receiptGenerator;

	public BillingAccountMemoryFactory(PaymentInfoMemoryFactory paymentInfoMemoryFactory,
	                                   ReceiptGenerator receiptGenerator) {
		this.paymentInfoMemoryFactory = paymentInfoMemoryFactory;
		this.receiptGenerator = receiptGenerator;
	}

	public BillingAccount createBillingAccount(List<InvoiceInfraDto> invoiceInfraDtos, AccountId accountId,
	                                           InvoiceFactory invoiceFactory) throws InvalidCreditCardException {
		List<Invoice> list = new ArrayList<>();
		for (InvoiceInfraDto invoiceInfraDto : invoiceInfraDtos) {
			Invoice invoice = fromDto(invoiceInfraDto);
			list.add(invoice);
		}
		return new BillingAccount(list,
				accountId, invoiceFactory, receiptGenerator);
	}

	private Invoice fromDto(InvoiceInfraDto invoiceInfraDto) throws InvalidCreditCardException {
		Optional<PaymentInfoInfraDto> paymentInfoInfraDto = invoiceInfraDto.paymentInfoInfraDto();
		if (paymentInfoInfraDto.isPresent()) {
			return new Invoice(invoiceInfraDto.duDate(), invoiceInfraDto.sum(),
					Optional.ofNullable(paymentInfoMemoryFactory.createPaymentInfo(paymentInfoInfraDto.get())),
					invoiceInfraDto.invoiceNumber());
		} else {
			return new Invoice(invoiceInfraDto.duDate(), invoiceInfraDto.sum(),
					Optional.empty(),
					invoiceInfraDto.invoiceNumber());
		}

	}
}
