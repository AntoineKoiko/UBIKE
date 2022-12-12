package ca.ulaval.glo4003.sulvlo.payment.infra;

import ca.ulaval.glo4003.sulvlo.account.domain.identification.Idul;

import java.util.List;
import java.util.Optional;

public interface PaymentInfoDtoDao {
    void save(PaymentInfoInfraDto paymentInfoInfraDto);

    List<PaymentInfoInfraDto> findPaymentInfoDto(Idul idul);

    Optional<PaymentInfoInfraDto> findPaymentInfoDto(String paymentInfoNumber, Idul idul);
}
