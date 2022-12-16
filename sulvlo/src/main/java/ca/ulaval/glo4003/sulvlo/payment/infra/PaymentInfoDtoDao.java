package ca.ulaval.glo4003.sulvlo.payment.infra;

import java.util.List;
import java.util.Optional;

public interface PaymentInfoDtoDao {
	void save(PaymentInfoInfraDto paymentInfoInfraDto);

	List<PaymentInfoInfraDto> findPaymentInfoDto(String accountUniqueId);

	Optional<PaymentInfoInfraDto> findPaymentInfoDto(String paymentInfoNumber, String accountUniqueId);
}
