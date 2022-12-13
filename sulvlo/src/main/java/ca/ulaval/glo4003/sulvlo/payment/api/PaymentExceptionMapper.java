package ca.ulaval.glo4003.sulvlo.payment.api;

import ca.ulaval.glo4003.exception.domain.HandledException;
import ca.ulaval.glo4003.exception.service.BasicErrorExceptionMapperService;
import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.sulvlo.payment.domain.exception.DuplicatePassOrderException;
import ca.ulaval.glo4003.sulvlo.payment.domain.exception.InvalidCreditCardException;
import ca.ulaval.glo4003.sulvlo.payment.domain.exception.NoPaymentInfoFound;
import ca.ulaval.glo4003.sulvlo.payment.domain.exception.OrderParamException;

import java.util.List;

@Component(uniqueName = "paymentExceptionMapper")
public class PaymentExceptionMapper extends BasicErrorExceptionMapperService {
    public PaymentExceptionMapper() {
        super(List.of(
                new HandledException(DuplicatePassOrderException.class, 400),
                new HandledException(InvalidCreditCardException.class, 400),
                new HandledException(NoPaymentInfoFound.class, 400),
                new HandledException(OrderParamException.class, 400)
        ));
    }
}
