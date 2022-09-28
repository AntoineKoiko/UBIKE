package ca.ulaval.glo4003.order.service;

import ca.ulaval.glo4003.injection.domain.annotation.Autowired;
import ca.ulaval.glo4003.injection.domain.annotation.Component;
import ca.ulaval.glo4003.order.domain.Order;
import ca.ulaval.glo4003.order.domain.OrderFactory;
import ca.ulaval.glo4003.order.domain.OrderRepository;

@Component(uniqueName = "orderService")
public class OrderService {

    private final OrderFactory orderFactory;

    private final OrderRepository orderRepository;

    public OrderService(@Autowired(uniqueName = "orderFactory") OrderFactory orderFactory,
                        @Autowired(uniqueName = "orderRepository") OrderRepository orderRepository) {
        this.orderFactory = orderFactory;
        this.orderRepository = orderRepository;
    }

    public void createOrder(OrderDto orderCreationRequest) {
        Order order = orderFactory.createOrder(orderCreationRequest);
        orderRepository.save(order);
    }
}
