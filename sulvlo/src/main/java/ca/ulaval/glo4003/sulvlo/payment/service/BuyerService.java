package ca.ulaval.glo4003.sulvlo.payment.service;

import ca.ulaval.glo4003.locator.domain.annotation.Autowired;
import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.sulvlo.account.domain.identification.Idul;
import ca.ulaval.glo4003.sulvlo.pass.domain.BasicPassOrderDto;
import ca.ulaval.glo4003.sulvlo.payment.domain.billing.BillingAccountRepository;
import ca.ulaval.glo4003.sulvlo.payment.domain.buyer.PassBuyer;
import ca.ulaval.glo4003.sulvlo.payment.domain.buyer.PassBuyerRepository;
import ca.ulaval.glo4003.sulvlo.payment.service.dto.PaymentDto;

@Component(uniqueName = "buyerService")
public class BuyerService {
    private final BillingAccountRepository billingAccountRepository;
    private final PassBuyerRepository passBuyerRepository;

    public BuyerService(@Autowired(uniqueName = "billingAccountRepository") BillingAccountRepository billingAccountRepository,
                        @Autowired(uniqueName = "passBuyerRepository") PassBuyerRepository passBuyerRepository) {
        this.billingAccountRepository = billingAccountRepository;
        this.passBuyerRepository = passBuyerRepository;
    }

    public void payForOrder(Idul idul, PaymentDto paymentDto) {
        PassBuyer passBuyer = passBuyerRepository.findByIdulAndPaymentInfoNumber(idul, paymentDto.paymentInfoNumber());
        passBuyer.buyAllPasses();
        passBuyerRepository.update(passBuyer);
    }

    public void addToOrder(Idul idul, BasicPassOrderDto basicPassOrderDto) {
        PassBuyer passBuyer = passBuyerRepository.findByIdul(idul);
        passBuyer.addPass(basicPassOrderDto);
        passBuyerRepository.update(passBuyer);
    }
}
