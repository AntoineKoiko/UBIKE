package ca.ulaval.glo4003.sulvlo.payment.api.assembler;


import ca.ulaval.glo4003.common.domain.util.FieldValidationUtil;
import ca.ulaval.glo4003.locator.domain.annotation.Autowired;
import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.sulvlo.pass.domain.BasicPassOrderDto;
import ca.ulaval.glo4003.sulvlo.pass.domain.params.BillingType;
import ca.ulaval.glo4003.sulvlo.pass.domain.params.Frequency;
import ca.ulaval.glo4003.sulvlo.pass.domain.params.PassTimeDuration;
import ca.ulaval.glo4003.sulvlo.payment.api.request.OrderPaymentRequest;
import ca.ulaval.glo4003.sulvlo.payment.api.request.PassCreationRequest;
import ca.ulaval.glo4003.sulvlo.payment.service.dto.PaymentDto;
import ca.ulaval.glo4003.sulvlo.term.domain.Term;
import ca.ulaval.glo4003.sulvlo.term.domain.TermCode;
import ca.ulaval.glo4003.sulvlo.term.service.TermService;

@Component(uniqueName = "orderAssembler")
public class OrderAssembler {
    private final TermService termService;

    public OrderAssembler(@Autowired(uniqueName = "termService") TermService termService) {
        this.termService = termService;
    }

    public BasicPassOrderDto toDto(PassCreationRequest buyableItemRequest) {
        Term term = termService.fetchSession(new TermCode(buyableItemRequest.getTerm()));

        Frequency frequency =
                (Frequency) FieldValidationUtil.validateEnum(buyableItemRequest.getFrequency(), "Frequency",
                        Frequency.values());

        BillingType billingType =
                (BillingType) FieldValidationUtil.validateEnum(buyableItemRequest.getBillingType(), "billingType",
                        BillingType.values());

        PassTimeDuration passTimeDuration =
                (PassTimeDuration) FieldValidationUtil.validateEnum(buyableItemRequest.getPassTimeDuration(),
                        "passTimeDuration", PassTimeDuration.values());

        return new BasicPassOrderDto(term, passTimeDuration, frequency, billingType);
    }

    public PaymentDto toDto(OrderPaymentRequest orderPaymentRequest) {
        return new PaymentDto(
                FieldValidationUtil.validateNotEmptyNotNullString(orderPaymentRequest.getPaymentInfoNumber(),
                        "paymentInfoNumber"));
    }
}
