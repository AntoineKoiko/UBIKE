package ca.ulaval.glo4003.sulvlo.payment.infra.memory.assembler;

import ca.ulaval.glo4003.sulvlo.account.domain.identification.Idul;
import ca.ulaval.glo4003.sulvlo.payment.domain.billing.Invoice;
import ca.ulaval.glo4003.sulvlo.payment.infra.InvoiceInfraDto;
import ca.ulaval.glo4003.sulvlo.payment.infra.PaymentInfoInfraDto;

import java.util.Optional;


public class InvoiceMemoryAssembler {
    private final PaymentInfoMemoryAssembler paymentInfoMemoryAssembler;

    public InvoiceMemoryAssembler(PaymentInfoMemoryAssembler paymentInfoMemoryAssembler) {
        this.paymentInfoMemoryAssembler = paymentInfoMemoryAssembler;
    }

    public InvoiceInfraDto toDto(Idul idul, Invoice invoice) {
        return new InvoiceInfraDto(idul, invoice.getDueDate(), invoice.getDueSum(), getPaymentInfoInfraDto(idul, invoice),
                invoice.getInvoiceNumber());
    }

    private Optional<PaymentInfoInfraDto> getPaymentInfoInfraDto(Idul idul, Invoice invoice) {
        return invoice.getPaymentInfo()
                .map(value -> paymentInfoMemoryAssembler.toDto(idul, value));
    }
}
