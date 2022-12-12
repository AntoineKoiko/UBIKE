package ca.ulaval.glo4003.sulvlo.payment.infra.memory.repository;

import ca.ulaval.glo4003.locator.domain.annotation.Autowired;
import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.sulvlo.account.domain.identification.Idul;
import ca.ulaval.glo4003.sulvlo.payment.domain.billing.PaymentInfo;
import ca.ulaval.glo4003.sulvlo.payment.domain.billing.PaymentInfoRepository;
import ca.ulaval.glo4003.sulvlo.payment.infra.PaymentInfoDtoDao;
import ca.ulaval.glo4003.sulvlo.payment.infra.PaymentInfoInfraDto;
import ca.ulaval.glo4003.sulvlo.payment.infra.memory.assembler.PaymentInfoMemoryAssembler;
import ca.ulaval.glo4003.sulvlo.payment.infra.memory.factory.PaymentInfoMemoryFactory;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Component(uniqueName = "paymentInfoRepository")
public class PaymentInfoRepositoryImpl implements PaymentInfoRepository {

    private final PaymentInfoDtoDao paymentInfoDtoDao;
    private final PaymentInfoMemoryAssembler paymentInfoMemoryAssembler;
    private final PaymentInfoMemoryFactory paymentInfoMemoryFactory;

    public PaymentInfoRepositoryImpl(@Autowired(uniqueName = "paymentInfoDtoDao") PaymentInfoDtoDao paymentInfoDtoDao,
                                     @Autowired(uniqueName = "paymentInfoMemoryAssembler") PaymentInfoMemoryAssembler paymentInfoMemoryAssembler,
                                     @Autowired(uniqueName = "paymentInfoMemoryFactory") PaymentInfoMemoryFactory paymentInfoMemoryFactory) {
        this.paymentInfoDtoDao = paymentInfoDtoDao;
        this.paymentInfoMemoryAssembler = paymentInfoMemoryAssembler;
        this.paymentInfoMemoryFactory = paymentInfoMemoryFactory;
    }

    @Override
    public void save(PaymentInfo paymentInfo, Idul idul) {
        paymentInfoDtoDao.save(paymentInfoMemoryAssembler.toDto(idul, paymentInfo));
    }

    @Override
    public Optional<PaymentInfo> findPaymentInfo(String paymentInfoNumber, Idul idul) {
        Optional<PaymentInfoInfraDto> paymentInfoDto = paymentInfoDtoDao.findPaymentInfoDto(paymentInfoNumber, idul);
        return paymentInfoDto.map(paymentInfoMemoryFactory::createPaymentInfo);
    }

    @Override
    public List<PaymentInfo> findPaymentInfo(Idul idul) {
        return paymentInfoDtoDao.findPaymentInfoDto(idul).stream()
                .map(paymentInfoMemoryFactory::createPaymentInfo).collect(Collectors.toList());
    }
}
