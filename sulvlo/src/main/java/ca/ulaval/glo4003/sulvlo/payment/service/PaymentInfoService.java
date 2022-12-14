package ca.ulaval.glo4003.sulvlo.payment.service;

import ca.ulaval.glo4003.locator.domain.annotation.Autowired;
import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.sulvlo.account.domain.identification.Idul;
import ca.ulaval.glo4003.sulvlo.payment.domain.billing.PaymentInfo;
import ca.ulaval.glo4003.sulvlo.payment.domain.billing.PaymentInfoFactory;
import ca.ulaval.glo4003.sulvlo.payment.domain.billing.PaymentInfoRepository;
import ca.ulaval.glo4003.sulvlo.payment.service.dto.CreditCardDto;
import jakarta.ws.rs.NotFoundException;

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

    public List<String> fetchAllPaymentInfoNumbers(Idul idul) {
        return paymentInfoRepository.findPaymentInfo(idul).stream().map(PaymentInfo::paymentInfoNumber).toList();
    }

    public PaymentInfoDetailsDto fetchPaymentInfoDetails(String paymentInfoNumber, Idul idul) {
        return paymentInfoRepository.findPaymentInfo(paymentInfoNumber, idul)
                .map(paymentInfo -> new PaymentInfoDetailsDto(paymentInfo.paymentInfoNumber(),
                        paymentInfo.creditCard().getLastCardNumber()))
                .orElseThrow(() -> new NotFoundException("did not find paymentInfoNumber"));
    }
}
