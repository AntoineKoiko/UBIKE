package ca.ulaval.glo4003.payment.service;

import ca.ulaval.glo4003.injection.domain.annotation.Autowired;
import ca.ulaval.glo4003.injection.domain.annotation.Component;
import ca.ulaval.glo4003.payment.domain.PaymentData;
import ca.ulaval.glo4003.payment.domain.PaymentDataFactory;
import ca.ulaval.glo4003.payment.domain.PaymentDataRepository;

@Component(uniqueName = "paymentDataService")
public class PaymentDataService {
    private final PaymentDataFactory paymentDataFactory;
    private final PaymentDataRepository paymentDataRepository;

    public PaymentDataService(
            @Autowired(uniqueName = "paymentDataFactory")PaymentDataFactory paymentDataFactory,
            @Autowired(uniqueName = "paymentDataRepository")PaymentDataRepository paymentDataRepository
    ) {
        this.paymentDataFactory = paymentDataFactory;
        this.paymentDataRepository = paymentDataRepository;
    }

    public void createPaymentData(PaymentDataDto paymentDataDto) {
        PaymentData existingPaymentData = this.paymentDataRepository.findByUserId(paymentDataDto.userID());
        if (existingPaymentData != null  && existingPaymentData.alreaddyFailed()) {
            PaymentData paymentData = this.paymentDataFactory.create(paymentDataDto);
            this.paymentDataRepository.save(paymentData);
            this.paymentDataRepository.delete(existingPaymentData.id());
        } else if  (existingPaymentData == null) {
            PaymentData paymentData = this.paymentDataFactory.create(paymentDataDto);
            this.paymentDataRepository.save(paymentData);
        }
    }
}
