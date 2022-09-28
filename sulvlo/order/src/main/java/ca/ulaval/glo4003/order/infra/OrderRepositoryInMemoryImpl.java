package ca.ulaval.glo4003.order.infra;

import ca.ulaval.glo4003.injection.domain.annotation.Autowired;
import ca.ulaval.glo4003.injection.domain.annotation.Component;
import ca.ulaval.glo4003.order.domain.Order;
import ca.ulaval.glo4003.order.domain.OrderRepository;

import java.util.List;

@Component(uniqueName = "orderRepository")
public class OrderRepositoryInMemoryImpl implements OrderRepository {

    private final List<Order> orders;

    public OrderRepositoryInMemoryImpl(@Autowired(uniqueName = "orders") List<Order> orders) { this.orders = orders;}

    @Override
    public void save(Order order) { orders.add(order);}
}
