package ca.ulaval.glo4003.payment.external;

import ca.ulaval.glo4003.order.domain.Dollar;
import ca.ulaval.glo4003.payment.PaymentHelper;
import ca.ulaval.glo4003.payment.domain.Payment;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class PaymentConsumerImplTest {

	private PaymentConsumerImpl paymentConsumer;

	@BeforeEach
	void createPaymentConsumerImpl() {
		paymentConsumer = new PaymentConsumerImpl();
	}

	@Test
	void givenPayement_whenPay_PayementIsPayed() {
		//Given
		Payment payment = PaymentHelper.mockDollarPayment(new Dollar(30.0f));
		//When
		paymentConsumer.charge(payment);
		//Then
		Assertions.assertTrue(payment.isPayed());
	}

}