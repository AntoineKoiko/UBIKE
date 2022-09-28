package ca.ulaval.glo4003.order.infra;

import ca.ulaval.glo4003.injection.domain.annotation.Autowired;
import ca.ulaval.glo4003.injection.domain.annotation.Component;
import ca.ulaval.glo4003.order.domain.Order;
import ca.ulaval.glo4003.order.domain.OrderRepository;

import java.util.Map;
import java.util.UUID;

@Component(uniqueName = "orderRepository")
public class OrderRepositoryInMemoryImpl implements OrderRepository {

    private final Map<UUID, Order> orders;

    public OrderRepositoryInMemoryImpl(@Autowired(uniqueName = "orders") Map<UUID, Order> orders) {
        this.orders = orders;
    }

    @Override
    public void save(Order order) {
        orders.putIfAbsent(order.id(), order);
    }

    @Override
    public Order findById(UUID orderId) {
        return orders.values()
                .stream()
                .filter(order -> order.id().equals(orderId))
                .findFirst().orElse(null);
    }
}
