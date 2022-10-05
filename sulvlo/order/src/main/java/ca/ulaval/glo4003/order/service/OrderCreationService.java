package ca.ulaval.glo4003.order.service;


import ca.ulaval.glo4003.locator.domain.annotation.Autowired;
import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.order.domain.Order;
import ca.ulaval.glo4003.order.domain.OrderFactory;
import ca.ulaval.glo4003.order.domain.OrderRepository;
import ca.ulaval.glo4003.order.service.dto.OrderCreationDto;
import ca.ulaval.glo4003.user.domain.User;
import ca.ulaval.glo4003.user.service.UserService;

import java.util.Optional;

@Component(uniqueName = "orderCreationService")
public class OrderCreationService {
	private final OrderFactory orderFactory;
	private final OrderRepository orderRepository;
	private final UserService userService;

	public OrderCreationService(@Autowired(uniqueName = "orderFactory") OrderFactory orderFactory,
	                            @Autowired(uniqueName = "orderRepository") OrderRepository orderRepository,
	                            @Autowired(uniqueName = "userService") UserService userService) {
		this.orderFactory = orderFactory;
		this.orderRepository = orderRepository;
		this.userService = userService;
	}

	public Order createNewOrder(String userId, OrderCreationDto orderCreationDto) {
		User user = userService.findUserByIdul(userId);
		Order order = orderFactory.createOrder(user, orderCreationDto);
		orderRepository.save(order);
		return order;
	}

	public Order findCreatedOrder(String orderNumber, User user) {
		return Optional.ofNullable(orderRepository.findByOrderNumberAndUser(orderNumber, user)).orElseThrow();
	}
}
