package ca.ulaval.glo4003.sulvlo.payment.domain.billing;

import ca.ulaval.glo4003.sulvlo.account.domain.identification.Idul;

import java.util.List;
import java.util.Optional;

public interface PaymentInfoRepository {
    void save(PaymentInfo paymentInfo, Idul idul);

    List<PaymentInfo> findPaymentInfo(Idul idul);

    Optional<PaymentInfo> findPaymentInfo(String paymentInfoNumber, Idul idul);
}
