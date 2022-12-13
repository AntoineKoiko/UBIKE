package ca.ulaval.glo4003.sulvlo.payment.infra.memory.dao;

import ca.ulaval.glo4003.locator.domain.annotation.Autowired;
import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.sulvlo.account.domain.identification.Idul;
import ca.ulaval.glo4003.sulvlo.payment.infra.PaymentInfoDtoDao;
import ca.ulaval.glo4003.sulvlo.payment.infra.PaymentInfoInfraDto;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Component(uniqueName = "paymentInfoDtoDao")
public class PaymentInfoDtoDaoImpl implements PaymentInfoDtoDao {
    private final List<PaymentInfoInfraDto> paymentInfoInfraDtos;

    public PaymentInfoDtoDaoImpl(@Autowired(uniqueName = "paymentInfoInfraDtos") List<PaymentInfoInfraDto> paymentInfoInfraDtos) {
        this.paymentInfoInfraDtos = paymentInfoInfraDtos;
    }

    @Override
    public void save(PaymentInfoInfraDto paymentInfoInfraDto) {
        paymentInfoInfraDtos.add(paymentInfoInfraDto);
    }

    @Override
    public List<PaymentInfoInfraDto> findPaymentInfoDto(Idul idul) {
        return paymentInfoInfraDtos.stream()
                .filter(paymentInfoInfraDto -> paymentInfoInfraDto.idul().equals(idul)).collect(Collectors.toList());
    }

    @Override
    public Optional<PaymentInfoInfraDto> findPaymentInfoDto(String paymentInfoNumber, Idul idul) {
        return findPaymentInfoDto(idul).stream()
                .filter(paymentInfoInfraDto -> paymentInfoInfraDto.paymentInfoNumber().equalsIgnoreCase(paymentInfoNumber))
                .findFirst();
    }
}
