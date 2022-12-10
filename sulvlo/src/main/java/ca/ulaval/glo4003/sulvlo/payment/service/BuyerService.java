package ca.ulaval.glo4003.sulvlo.payment.service;

import ca.ulaval.glo4003.sulvlo.account.domain.identification.Idul;
import ca.ulaval.glo4003.sulvlo.pass.domain.BasicPassDto;
import ca.ulaval.glo4003.sulvlo.payment.domain.billing.PaymentInfo;
import ca.ulaval.glo4003.sulvlo.payment.domain.billing.PaymentInfoRepository;
import ca.ulaval.glo4003.sulvlo.payment.domain.buyer.PassBuyer;
import ca.ulaval.glo4003.sulvlo.payment.domain.buyer.PassBuyerRepository;
import ca.ulaval.glo4003.sulvlo.payment.service.dto.PaymentDto;

public class BuyerService {
    private final PaymentInfoRepository paymentInfoRepository;
    private final PassBuyerRepository passBuyerRepository;

    public BuyerService(PaymentInfoRepository paymentInfoRepository, PassBuyerRepository passBuyerRepository) {
        this.paymentInfoRepository = paymentInfoRepository;
        this.passBuyerRepository = passBuyerRepository;
    }

    public void payForOrder(Idul idul, PaymentDto paymentDto) {
        PaymentInfo paymentInfo = paymentInfoRepository.findPaymentInfo(paymentDto.paymentInfoNumber(), idul).orElseThrow(RuntimeException::new);
        PassBuyer passBuyer = passBuyerRepository.findByIdul(idul).orElseThrow(RuntimeException::new);
        passBuyer.buyAllPasses(paymentInfo);
        passBuyerRepository.update(passBuyer);
    }

    public void addToOrder(Idul idul, BasicPassDto basicPassDto) {
        PassBuyer passBuyer = passBuyerRepository.findByIdul(idul).orElseThrow(RuntimeException::new);
        passBuyer.addPass(basicPassDto);
        passBuyerRepository.update(passBuyer);
    }
}
