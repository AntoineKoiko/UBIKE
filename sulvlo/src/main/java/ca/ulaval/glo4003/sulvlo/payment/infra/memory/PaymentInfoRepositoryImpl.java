package ca.ulaval.glo4003.sulvlo.payment.infra.memory;

import ca.ulaval.glo4003.sulvlo.account.domain.identification.Idul;
import ca.ulaval.glo4003.sulvlo.payment.domain.billing.PaymentInfo;
import ca.ulaval.glo4003.sulvlo.payment.domain.billing.PaymentInfoRepository;

import java.util.List;
import java.util.Optional;

public class PaymentInfoRepositoryImpl implements PaymentInfoRepository {
    @Override
    public void save(PaymentInfo paymentInfo) {

    }

    @Override
    public Optional<PaymentInfo> findPaymentInfo(String paymentInfoNumber, Idul idul) {
        return Optional.empty();
    }

    @Override
    public List<PaymentInfo> findPaymentInfo(Idul idul) {
        return null;
    }
}
