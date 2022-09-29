package ca.ulaval.glo4003.payment.infra;

import ca.ulaval.glo4003.injection.domain.annotation.Autowired;
import ca.ulaval.glo4003.injection.domain.annotation.Component;
import ca.ulaval.glo4003.payment.domain.Payment;
import ca.ulaval.glo4003.payment.domain.PaymentRepository;

import java.util.Map;
import java.util.UUID;

@Component(uniqueName = "paymentRepository")
public class PaymentRepositoryInMemoryImpl implements PaymentRepository {

    private final Map<UUID, Payment> payments;

    public PaymentRepositoryInMemoryImpl(@Autowired(uniqueName = "payments") Map<UUID, Payment> payments) {
        this.payments = payments;
    }

    @Override
    public void save(Payment payment) {
        this.payments.putIfAbsent(payment.id(), payment);
    }

    @Override
    public Payment findById(UUID id) {
        return this.payments.values()
                .stream()
                .filter(payment -> payment.id().equals(id))
                .findFirst().orElse(null);
    }
}
