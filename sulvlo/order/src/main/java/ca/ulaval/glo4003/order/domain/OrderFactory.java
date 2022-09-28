package ca.ulaval.glo4003.order.domain;

import ca.ulaval.glo4003.injection.domain.annotation.Autowired;
import ca.ulaval.glo4003.injection.domain.annotation.Component;
import ca.ulaval.glo4003.order.service.OrderDto;

@Component(uniqueName = "orderFactory")
public class OrderFactory {

    private final OrderRepository orderRepository;

    public OrderFactory(@Autowired(uniqueName = "orderRepository") OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    public Order createOrder(OrderDto orderDto) {
        return new Order(orderDto.userId(), orderDto.passe(), orderDto.session(), orderDto.instantBill());
    }
}
