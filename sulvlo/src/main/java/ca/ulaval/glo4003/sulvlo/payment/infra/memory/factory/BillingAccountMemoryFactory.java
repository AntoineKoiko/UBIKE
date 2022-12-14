package ca.ulaval.glo4003.sulvlo.payment.infra.memory.factory;

import ca.ulaval.glo4003.sulvlo.account.domain.identification.Idul;
import ca.ulaval.glo4003.sulvlo.docgen.domain.generator.ReceiptGenerator;
import ca.ulaval.glo4003.sulvlo.payment.domain.billing.BillingAccount;
import ca.ulaval.glo4003.sulvlo.payment.domain.billing.Invoice;
import ca.ulaval.glo4003.sulvlo.payment.domain.billing.InvoiceFactory;
import ca.ulaval.glo4003.sulvlo.payment.infra.InvoiceInfraDto;

import java.util.List;
import java.util.stream.Collectors;


public class BillingAccountMemoryFactory {
    private final PaymentInfoMemoryFactory paymentInfoMemoryFactory;
    private final ReceiptGenerator receiptGenerator;

    public BillingAccountMemoryFactory(PaymentInfoMemoryFactory paymentInfoMemoryFactory,
                                       ReceiptGenerator receiptGenerator) {
        this.paymentInfoMemoryFactory = paymentInfoMemoryFactory;
        this.receiptGenerator = receiptGenerator;
    }

    public BillingAccount createBillingAccount(List<InvoiceInfraDto> invoiceInfraDtos, Idul idul, InvoiceFactory invoiceFactory) {
        return new BillingAccount(invoiceInfraDtos.stream()
                .map(this::fromDto).collect(Collectors.toList()),
                idul, invoiceFactory, receiptGenerator);
    }

    private Invoice fromDto(InvoiceInfraDto invoiceInfraDto) {
        return new Invoice(invoiceInfraDto.duDate(), invoiceInfraDto.sum(),
                invoiceInfraDto.paymentInfoInfraDto().map(paymentInfoMemoryFactory::createPaymentInfo),
                invoiceInfraDto.invoiceNumber());
    }
}
