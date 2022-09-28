package ca.ulaval.glo4003.order.api;

import ca.ulaval.glo4003.injection.domain.annotation.Component;
import ca.ulaval.glo4003.order.api.request.OrderCreationRequest;
import ca.ulaval.glo4003.order.service.OrderDto;

@Component(uniqueName = "orderAssembler")
public class OrderAssembler {
    public OrderDto toDto(OrderCreationRequest orderCreationRequest) {
        //TODO: make data verification
        String userEmail = "";
        String passe = orderCreationRequest.passe();
        String session = orderCreationRequest.session();

        return new OrderDto(userEmail, passe, session);
    }
}
