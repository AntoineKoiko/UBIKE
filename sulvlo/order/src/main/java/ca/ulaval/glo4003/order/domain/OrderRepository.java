package ca.ulaval.glo4003.order.domain;

import java.util.UUID;

public interface OrderRepository {
    void save(Order order);

    Order findById(UUID orderId);
}
