package ca.ulaval.glo4003.payment.service;

import ca.ulaval.glo4003.injection.domain.annotation.Autowired;
import ca.ulaval.glo4003.injection.domain.annotation.Component;
import ca.ulaval.glo4003.payment.domain.Payment;
import ca.ulaval.glo4003.payment.domain.PaymentFactory;
import ca.ulaval.glo4003.payment.domain.PaymentRepository;

@Component(uniqueName = "paymentService")
public class PaymentService {
    private final PaymentFactory paymentFactory;
    private final PaymentRepository paymentRepository;

    public PaymentService(
            @Autowired(uniqueName = "paymentFactory") PaymentFactory paymentFactory,
            @Autowired(uniqueName = "paymentRepository") PaymentRepository paymentRepository
    ) {
        this.paymentFactory = paymentFactory;
        this.paymentRepository = paymentRepository;
    }

    public void createPayment(PaymentDto paymentCreationRequest) {
        Payment payment = this.paymentFactory.create(paymentCreationRequest);
        this.paymentRepository.save(payment);
    }
}
