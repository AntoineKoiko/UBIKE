package ca.ulaval.glo4003.payment.service;

import ca.ulaval.glo4003.locator.domain.annotation.Autowired;
import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.order.domain.Order;
import ca.ulaval.glo4003.order.service.OrderDataService;
import ca.ulaval.glo4003.payment.domain.Payment;
import ca.ulaval.glo4003.payment.domain.PaymentConsumer;
import ca.ulaval.glo4003.payment.domain.PaymentFactory;
import ca.ulaval.glo4003.payment.domain.PaymentRepository;
import ca.ulaval.glo4003.payment.domain.info.PaymentInfo;
import ca.ulaval.glo4003.payment.service.dto.PaymentDto;
import ca.ulaval.glo4003.user.domain.Idul;
import ca.ulaval.glo4003.user.domain.User;
import ca.ulaval.glo4003.user.service.UserService;

import java.security.InvalidParameterException;

@Component(uniqueName = "paymentCreationService")
public class PaymentCreationService implements ca.ulaval.glo4003.order.service.PaymentService {
	private final OrderDataService orderDataService;
	private final PaymentInfoService paymentInfoService;
	private final UserService userService;
	private final PaymentFactory paymentFactory;
	private final PaymentConsumer paymentConsumer;
	private final PaymentRepository paymentRepository;
	private final PaymentDistributionService paymentDistributionService;

	public PaymentCreationService(
			@Autowired(uniqueName = "orderDataService") OrderDataService orderDataService,
			@Autowired(uniqueName = "paymentInfoService") PaymentInfoService paymentInfoService,
			@Autowired(uniqueName = "userService") UserService userService,
			@Autowired(uniqueName = "paymentFactory") PaymentFactory paymentFactory,
			@Autowired(uniqueName = "paymentConsumer") PaymentConsumer paymentConsumer,
			@Autowired(uniqueName = "paymentRepository") PaymentRepository paymentRepository,
			@Autowired(uniqueName = "paymentDistributionService") PaymentDistributionService paymentDistributionService) {
		this.orderDataService = orderDataService;
		this.paymentInfoService = paymentInfoService;
		this.userService = userService;
		this.paymentFactory = paymentFactory;
		this.paymentConsumer = paymentConsumer;
		this.paymentRepository = paymentRepository;
		this.paymentDistributionService = paymentDistributionService;
	}

	public void payFor(Idul idul, PaymentDto paymentDto) {
		User user = userService.findUserByIdul(idul);
		Order order = orderDataService.findCreatedOrder(paymentDto.orderNumber(), user);
		PaymentInfo paymentInfo = paymentInfoService.fetchPaymentInfo(paymentDto.paymentInfoNumber());
		Payment payment = this.paymentFactory.createPayment(order, paymentInfo);

		if (payment.getPrice().isZero()) {
			throw new InvalidParameterException("Order is already payed");
		}
		paymentRepository.save(payment);
		paymentConsumer.charge(payment);
		if (payment.isPayed()) {
			paymentDistributionService.generateActivationNotification(payment);
			paymentDistributionService.generateActivationAccountNotification(payment.getUser());
		} else {
			throw new InvalidParameterException("Failed to pay");
		}
	}

	@Override
	public void payFor(Order order) {
		//TODO: permet de payer pour une Order en fonction d'un PaymentInfo par default (NE PAS IMPLEMENTER POUR MEP1)
	}
}
