package ca.ulaval.glo4003.payment.domain;

import ca.ulaval.glo4003.payment.service.PaymentDataDto;

import java.util.UUID;

public interface PaymentDataRepository {

    public void save(PaymentData paymentData);
    public PaymentData  findById(UUID id);
    public PaymentData  findByUserId(UUID userId);
}
