package ca.ulaval.glo4003.payment.service;

import ca.ulaval.glo4003.locator.domain.annotation.Autowired;
import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.order.domain.PayableItem;
import ca.ulaval.glo4003.order.service.PaymentService;
import ca.ulaval.glo4003.payment.domain.Payment;
import ca.ulaval.glo4003.payment.domain.PaymentConsumer;
import ca.ulaval.glo4003.payment.domain.PaymentFactory;
import ca.ulaval.glo4003.payment.domain.PaymentRepository;
import ca.ulaval.glo4003.payment.domain.info.PaymentInfo;

@Component(uniqueName = "paymentService")
public class PaymentServiceImpl implements PaymentService {
	private final PaymentInfoService paymentInfoService;
	private final PaymentFactory paymentFactory;
	private final PaymentConsumer paymentConsumer;
	private final PaymentRepository paymentRepository;
	private final PaymentDistributionService paymentDistributionService;

	public PaymentServiceImpl(
			@Autowired(uniqueName = "paymentInfoService") PaymentInfoService paymentInfoService,
			@Autowired(uniqueName = "paymentFactory") PaymentFactory paymentFactory,
			@Autowired(uniqueName = "paymentConsumer") PaymentConsumer paymentConsumer,
			@Autowired(uniqueName = "paymentRepository") PaymentRepository paymentRepository,
			@Autowired(uniqueName = "paymentDistributionService") PaymentDistributionService paymentDistributionService) {
		this.paymentInfoService = paymentInfoService;
		this.paymentFactory = paymentFactory;
		this.paymentConsumer = paymentConsumer;
		this.paymentRepository = paymentRepository;
		this.paymentDistributionService = paymentDistributionService;
	}

	@Override
	public void payFor(PayableItem payableItem, boolean payMinimum) {
		if ((payableItem.computeMinimumPrice().isZero() && payMinimum)
				|| (payableItem.computePrice().isZero() && !payMinimum)) {
			return;
		}
		PaymentInfo paymentInfo = paymentInfoService.fetchDefaultPaymentInfo(payableItem.getPayee());
		Payment payment = this.paymentFactory.createPayment(payableItem, paymentInfo, payMinimum);
		paymentConsumer.charge(payment);
		paymentRepository.save(payment);
		paymentDistributionService.generateReceiptNotification(payment);
	}
}