package ca.ulaval.glo4003.payment.service;

import ca.ulaval.glo4003.locator.domain.annotation.Autowired;
import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.order.domain.Order;
import ca.ulaval.glo4003.order.service.OrderDataService;
import ca.ulaval.glo4003.order.service.PaymentService;
import ca.ulaval.glo4003.payment.service.dto.PaymentDto;
import ca.ulaval.glo4003.user.domain.Idul;
import ca.ulaval.glo4003.user.domain.User;
import ca.ulaval.glo4003.user.service.UserService;

@Component(uniqueName = "orderPaymentService")
public class OrderPaymentService {
	private final OrderDataService orderDataService;
	private final PaymentService paymentService;
	private final UserService userService;
	private final PaymentDistributionService paymentDistributionService;

	public OrderPaymentService(
			@Autowired(uniqueName = "orderDataService") OrderDataService orderDataService,
			@Autowired(uniqueName = "paymentService") PaymentService paymentService,
			@Autowired(uniqueName = "userService") UserService userService,
			@Autowired(uniqueName = "paymentDistributionService") PaymentDistributionService paymentDistributionService) {
		this.orderDataService = orderDataService;
		this.userService = userService;
		this.paymentDistributionService = paymentDistributionService;
		this.paymentService = paymentService;
	}

	public void payForOrder(Idul idul, PaymentDto paymentDto) {
		User user = userService.findUserByIdul(idul);
		Order order = orderDataService.findCreatedOrder(paymentDto.orderNumber(), user);
		if (order.computePrice().isZero()) {
			throw new RuntimeException("Due amount for order is 0. No need to pay");
		}
		paymentService.payFor(order, false);
		orderDataService.update(order);
		paymentDistributionService.generateActivationAccountNotification(user);
	}
}
