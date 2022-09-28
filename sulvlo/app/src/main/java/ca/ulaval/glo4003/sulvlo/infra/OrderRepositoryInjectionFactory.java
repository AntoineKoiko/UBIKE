package ca.ulaval.glo4003.sulvlo.infra;

import ca.ulaval.glo4003.injection.domain.annotation.Component;
import ca.ulaval.glo4003.injection.domain.annotation.InjectionFactory;
import ca.ulaval.glo4003.order.domain.Order;

import java.util.HashMap;
import java.util.Map;

@InjectionFactory
public class OrderRepositoryInjectionFactory {
    @Component(uniqueName = "orders")
    public Map<String, Order> createOrderData() {
        return new HashMap<>();
    }
}
