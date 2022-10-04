package ca.ulaval.glo4003.payment.domain;

import java.util.UUID;

public interface PaymentDataRepository {

    public void save(PaymentData paymentData);
    public void delete(UUID paymentDataID);
    public PaymentData  findById(UUID id);
    public PaymentData  findByUserId(String userId);
}
