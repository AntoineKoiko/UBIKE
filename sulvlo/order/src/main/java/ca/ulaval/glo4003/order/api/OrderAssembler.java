package ca.ulaval.glo4003.order.api;

import ca.ulaval.glo4003.common.domain.util.FieldValidationUtil;
import ca.ulaval.glo4003.injection.domain.annotation.Component;
import ca.ulaval.glo4003.order.api.request.OrderCreationRequest;
import ca.ulaval.glo4003.order.service.OrderDto;
import ca.ulaval.glo4003.passe.domain.PasseType;

@Component(uniqueName = "orderAssembler")
public class OrderAssembler {
    public OrderDto toDto(String userId, OrderCreationRequest orderCreationRequest) {
        PasseType passe = (PasseType) FieldValidationUtil.validateEnum(orderCreationRequest.passe(), "passe", PasseType.values());
        String session = FieldValidationUtil.validateNotEmptyNotNullString(orderCreationRequest.session(), "session");
        Boolean instantBill = FieldValidationUtil.validateNotNullBoolean(orderCreationRequest.instantBill(), "instantBill");

        return new OrderDto(userId, passe, session, instantBill);
    }
}
