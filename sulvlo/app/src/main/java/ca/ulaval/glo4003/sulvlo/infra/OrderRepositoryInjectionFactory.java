package ca.ulaval.glo4003.sulvlo.infra;

import ca.ulaval.glo4003.injection.domain.annotation.Component;
import ca.ulaval.glo4003.injection.domain.annotation.InjectionFactory;
import ca.ulaval.glo4003.order.domain.Order;

import java.util.ArrayList;
import java.util.List;

@InjectionFactory
public class OrderRepositoryInjectionFactory {
    @Component(uniqueName = "orders")
    public List<Order> createOrderData() { return new ArrayList<>(); }
}
