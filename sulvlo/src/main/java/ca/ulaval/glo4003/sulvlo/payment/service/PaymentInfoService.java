package ca.ulaval.glo4003.sulvlo.payment.service;

import ca.ulaval.glo4003.locator.domain.annotation.Autowired;
import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.sulvlo.account.domain.identification.Idul;
import ca.ulaval.glo4003.sulvlo.payment.domain.billing.PaymentInfo;
import ca.ulaval.glo4003.sulvlo.payment.domain.billing.PaymentInfoFactory;
import ca.ulaval.glo4003.sulvlo.payment.domain.billing.PaymentInfoRepository;
import ca.ulaval.glo4003.sulvlo.payment.service.dto.CreditCardDto;

import java.util.List;

@Component(uniqueName = "paymentInfoService")
public class PaymentInfoService {
    private final PaymentInfoRepository paymentInfoRepository;
    private final PaymentInfoFactory paymentInfoFactory;

    public PaymentInfoService(@Autowired(uniqueName = "paymentInfoRepository") PaymentInfoRepository paymentInfoRepository,
                              @Autowired(uniqueName = "paymentInfoFactory") PaymentInfoFactory paymentInfoFactory) {
        this.paymentInfoRepository = paymentInfoRepository;
        this.paymentInfoFactory = paymentInfoFactory;
    }

    public PaymentInfo addPaymentInfo(Idul idul, CreditCardDto creditCardDto) {
        PaymentInfo paymentInfo = paymentInfoFactory.createCreditCardPaymentInfo(idul, creditCardDto);
        paymentInfoRepository.save(paymentInfo, idul);
        return paymentInfo;
    }

    public List<PaymentInfo> fetchAllPaymentInfo(Idul idul) {
        //todo ne pas retourner directement des obj du domaine. Voir le todo de PaymentResource
        return paymentInfoRepository.findPaymentInfo(idul);
    }
}
