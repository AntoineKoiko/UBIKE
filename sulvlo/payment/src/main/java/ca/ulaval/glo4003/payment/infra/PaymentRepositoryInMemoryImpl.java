package ca.ulaval.glo4003.payment.infra;

import ca.ulaval.glo4003.locator.domain.annotation.Autowired;
import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.payment.domain.Payment;
import ca.ulaval.glo4003.payment.domain.PaymentRepository;

import java.util.List;

@Component(uniqueName = "paymentRepository")
public class PaymentRepositoryInMemoryImpl implements PaymentRepository {
	private final List<Payment> payments;

	public PaymentRepositoryInMemoryImpl(@Autowired(uniqueName = "payments") List<Payment> payments) {
		this.payments = payments;
	}

	@Override
	public void save(Payment payment) {
		payments.add(payment);
	}
}
