package ca.ulaval.glo4003.sulvlo.order;


import ca.ulaval.glo4003.bike.service.dto.PassDto;
import ca.ulaval.glo4003.locator.domain.annotation.Autowired;
import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.locator.domain.annotation.InjectionFactory;
import ca.ulaval.glo4003.order.domain.Order;
import ca.ulaval.glo4003.order.domain.OrderFactory;
import ca.ulaval.glo4003.order.service.dto.OrderCreationDto;
import ca.ulaval.glo4003.user.domain.Idul;
import ca.ulaval.glo4003.user.domain.Role;
import ca.ulaval.glo4003.user.domain.User;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;


@InjectionFactory
public class OrderRepositoryInjectionFactory {
	@Component(uniqueName = "orders")
	public Map<String, Order> createOrderData(@Autowired(uniqueName = "users") Map<Idul, User> users,
	                                          @Autowired(uniqueName = "orderFactory")
	                                          OrderFactory orderFactory) {
		return users.values().stream().filter(user -> user.identification().getRole().equals(Role.TECH))
				.map(user -> orderFactory.createOrder(user,
						new OrderCreationDto(List.of(new PassDto(user.identification()
								.getIDUL())))))
				.collect(Collectors.toMap(Order::getOrderNumber, o -> o));
	}
}
