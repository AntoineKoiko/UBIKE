package ca.ulaval.glo4003.order.service;

import ca.ulaval.glo4003.injection.domain.annotation.Autowired;
import ca.ulaval.glo4003.injection.domain.annotation.Component;
import ca.ulaval.glo4003.order.domain.Order;
import ca.ulaval.glo4003.order.domain.OrderFactory;
import ca.ulaval.glo4003.order.domain.OrderRepository;
import ca.ulaval.glo4003.passe.service.PasseDto;
import ca.ulaval.glo4003.passe.service.PasseService;

import java.util.UUID;

@Component(uniqueName = "orderService")
public class OrderService {
    private final OrderFactory orderFactory;

    private final OrderRepository orderRepository;

    private final PasseService passeService;

    public OrderService(@Autowired(uniqueName = "orderFactory") OrderFactory orderFactory,
                        @Autowired(uniqueName = "orderRepository") OrderRepository orderRepository,
                        @Autowired(uniqueName = "passeService") PasseService passeService) {
        this.orderFactory = orderFactory;
        this.orderRepository = orderRepository;
        this.passeService = passeService;
    }

    public void createOrder(OrderDto orderCreationRequest) {
        //passeService.getPassePrice(orderCreationRequest.pass)

        Order order = orderFactory.createOrder(orderCreationRequest);
        orderRepository.save(order);
        this.validateOrder(order.id());
    }

    public void validateOrder(UUID orderId) {
        Order order = orderRepository.findById(orderId);

        PasseDto passe = new PasseDto(order.userId(), order.session(), order.instantBill(), order.passeType());
        UUID passeId = passeService.createPasse(passe);
    }
}
