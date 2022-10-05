package ca.ulaval.glo4003.payment.service;

import ca.ulaval.glo4003.locator.domain.annotation.Autowired;
import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.order.domain.Order;
import ca.ulaval.glo4003.order.service.OrderCreationService;
import ca.ulaval.glo4003.payment.domain.Payment;
import ca.ulaval.glo4003.payment.domain.PaymentFactory;
import ca.ulaval.glo4003.payment.domain.info.PaymentInfo;
import ca.ulaval.glo4003.payment.service.dto.PaymentDto;
import ca.ulaval.glo4003.user.domain.User;
import ca.ulaval.glo4003.user.service.UserService;

@Component(uniqueName = "paymentCreationService")
public class PaymentCreationService implements ca.ulaval.glo4003.order.service.PaymentService {
	private final OrderCreationService orderCreationService;
	private final PaymentInfoService paymentInfoService;
	private final UserService userService;
	private final PaymentFactory paymentFactory;

	public PaymentCreationService(
			@Autowired(uniqueName = "orderCreationService") OrderCreationService orderCreationService,
			@Autowired(uniqueName = "paymentInfoService") PaymentInfoService paymentInfoService,
			@Autowired(uniqueName = "userService") UserService userService,
			@Autowired(uniqueName = "paymentFactory") PaymentFactory paymentFactory) {
		this.orderCreationService = orderCreationService;
		this.paymentInfoService = paymentInfoService;
		this.userService = userService;
		this.paymentFactory = paymentFactory;
	}

	public void payFor(String userId, PaymentDto paymentDto) {
		User user = userService.findUserByIdul(userId);
		Order order = orderCreationService.findCreatedOrder(paymentDto.orderNumber(), user);
		PaymentInfo paymentInfo = paymentInfoService.fetchPaymentInfo(paymentDto.paymentInfoNumber());
		Payment payment = this.paymentFactory.createPayment(order, paymentInfo);
		this.paymentRepository.save(payment);
	}

	@Override
	public void payFor(Order order) {

	}
}
