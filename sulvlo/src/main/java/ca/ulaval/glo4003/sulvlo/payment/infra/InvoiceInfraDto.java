package ca.ulaval.glo4003.sulvlo.payment.infra;

import ca.ulaval.glo4003.sulvlo.account.domain.identification.Idul;
import ca.ulaval.glo4003.sulvlo.payment.domain.billing.Sum;

import java.time.LocalDate;
import java.util.Optional;

public record InvoiceInfraDto(Idul idul, LocalDate duDate, Sum sum, Optional<PaymentInfoInfraDto> paymentInfoInfraDto,
                              String invoiceNumber) {
}
