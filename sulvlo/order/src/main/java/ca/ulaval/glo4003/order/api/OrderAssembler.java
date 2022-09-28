package ca.ulaval.glo4003.order.api;

import ca.ulaval.glo4003.common.domain.util.FieldValidationUtil;
import ca.ulaval.glo4003.injection.domain.annotation.Component;
import ca.ulaval.glo4003.order.api.request.OrderCreationRequest;
import ca.ulaval.glo4003.order.service.OrderDto;

@Component(uniqueName = "orderAssembler")
public class OrderAssembler {
    public OrderDto toDto(OrderCreationRequest orderCreationRequest) {

        String userEmail = "";
        String passe = FieldValidationUtil.validateNotEmptyNotNullString(orderCreationRequest.passe(), "passe");
        String session = FieldValidationUtil.validateNotEmptyNotNullString(orderCreationRequest.session(), "session");
        Boolean instantBill = FieldValidationUtil.validateNotNullBoolean(orderCreationRequest.instantBill(), "instantBill");

        return new OrderDto(userEmail, passe, session, instantBill);
    }
}
