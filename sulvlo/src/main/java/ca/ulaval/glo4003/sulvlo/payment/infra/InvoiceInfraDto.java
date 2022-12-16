package ca.ulaval.glo4003.sulvlo.payment.infra;

import ca.ulaval.glo4003.sulvlo.payment.domain.billing.Sum;

import java.time.LocalDate;
import java.util.Optional;

public record InvoiceInfraDto(String accountUniqueId, LocalDate duDate, Sum sum,
                              Optional<PaymentInfoInfraDto> paymentInfoInfraDto,
                              String invoiceNumber) {
}
