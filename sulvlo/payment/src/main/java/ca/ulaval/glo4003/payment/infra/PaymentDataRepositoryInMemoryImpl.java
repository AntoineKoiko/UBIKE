package ca.ulaval.glo4003.payment.infra;

import ca.ulaval.glo4003.injection.domain.annotation.Autowired;
import ca.ulaval.glo4003.injection.domain.annotation.Component;
import ca.ulaval.glo4003.payment.domain.PaymentData;
import ca.ulaval.glo4003.payment.domain.PaymentDataRepository;

import java.util.Map;
import java.util.UUID;

@Component(uniqueName = "paymentDataRepository")
public class PaymentDataRepositoryInMemoryImpl implements PaymentDataRepository {

    private final Map<UUID, PaymentData> paymentsData;

    public PaymentDataRepositoryInMemoryImpl(@Autowired(uniqueName = "paymentsData")Map<UUID, PaymentData> paymentsData) {
        this.paymentsData = paymentsData;
    }

    @Override
    public void save(PaymentData paymentData) {
        this.paymentsData.putIfAbsent(paymentData.id(), paymentData);
    }

    //TODO add exception DoesNotExist
    @Override
    public void delete(UUID paymentDataID) {
       this.paymentsData.remove(paymentDataID);
    }

    @Override
    public PaymentData findById(UUID id) {
        return this.paymentsData.values()
                .stream()
                .filter(paymentData -> paymentData.id().equals(id))
                .findFirst().orElse(null);
    }

    @Override
    public PaymentData findByUserId(String userId) {
        return this.paymentsData.values()
                .stream()
                .filter(paymentData -> paymentData.userID().equals(userId))
                .findFirst().orElse(null);
    }
}
