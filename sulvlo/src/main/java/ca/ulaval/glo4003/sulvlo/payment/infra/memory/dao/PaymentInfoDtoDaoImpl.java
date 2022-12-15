package ca.ulaval.glo4003.sulvlo.payment.infra.memory.dao;

import ca.ulaval.glo4003.locator.domain.annotation.Autowired;
import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.sulvlo.payment.infra.PaymentInfoDtoDao;
import ca.ulaval.glo4003.sulvlo.payment.infra.PaymentInfoInfraDto;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Component(uniqueName = "paymentInfoDtoDao")
public class PaymentInfoDtoDaoImpl implements PaymentInfoDtoDao {
	private final List<PaymentInfoInfraDto> paymentInfoInfraDtos;

	public PaymentInfoDtoDaoImpl(
			@Autowired(uniqueName = "paymentInfoInfraDtos") List<PaymentInfoInfraDto> paymentInfoInfraDtos) {
		this.paymentInfoInfraDtos = paymentInfoInfraDtos;
	}

	@Override
	public void save(PaymentInfoInfraDto paymentInfoInfraDto) {
		paymentInfoInfraDtos.add(paymentInfoInfraDto);
	}

	@Override
	public List<PaymentInfoInfraDto> findPaymentInfoDto(String accountUniqueId) {
		return paymentInfoInfraDtos.stream()
				.filter(paymentInfoInfraDto -> paymentInfoInfraDto.accountUniqueId().equals(accountUniqueId))
				.collect(Collectors.toList());
	}

	@Override
	public Optional<PaymentInfoInfraDto> findPaymentInfoDto(String paymentInfoNumber, String accountUniqueId) {
		return findPaymentInfoDto(accountUniqueId).stream()
				.filter(paymentInfoInfraDto -> paymentInfoInfraDto.paymentInfoNumber()
						.equalsIgnoreCase(paymentInfoNumber))
				.findFirst();
	}
}
