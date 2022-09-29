package ca.ulaval.glo4003.payment.domain;

import java.util.UUID;

public interface PaymentRepository {
    void save(Payment payment);

    Payment findById(UUID id);
}
