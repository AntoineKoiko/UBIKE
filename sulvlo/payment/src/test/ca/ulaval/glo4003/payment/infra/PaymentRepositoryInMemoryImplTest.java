package ca.ulaval.glo4003.payment.infra;

import ca.ulaval.glo4003.payment.domain.Payment;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
class PaymentRepositoryInMemoryImplTest {
    private List<Payment> payments;
    private PaymentRepositoryInMemoryImpl paymentRepositoryInMemory;

    @BeforeEach
    void setup() {
        payments = new ArrayList<>();
        paymentRepositoryInMemory = new PaymentRepositoryInMemoryImpl(payments);
    }

    @Test
    void givenAnyPayment_whenSave_tehnGetPaymentInMemory() {
        //given
        Payment payment = Mockito.mock(Payment.class);
        //when
        paymentRepositoryInMemory.save(payment);
        //then
        assertTrue(payments.contains(payment));
    }
}