package ca.ulaval.glo4003.payment.domain;

public interface PaymentConsumer {
	void charge(Payment payment);
}
