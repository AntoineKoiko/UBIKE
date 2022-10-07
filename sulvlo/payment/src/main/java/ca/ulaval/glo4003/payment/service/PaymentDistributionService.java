package ca.ulaval.glo4003.payment.service;

import ca.ulaval.glo4003.distribution.domain.DistributorComposite;
import ca.ulaval.glo4003.docgen.domain.Document;
import ca.ulaval.glo4003.docgen.service.ActivationAccNotificationGenerationService;
import ca.ulaval.glo4003.docgen.service.ReceiptGenerationService;
import ca.ulaval.glo4003.docgen.service.dto.ActivationAccNotificationDto;
import ca.ulaval.glo4003.docgen.service.dto.ReceiptDto;
import ca.ulaval.glo4003.locator.domain.annotation.Autowired;
import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.payment.domain.Payment;
import ca.ulaval.glo4003.user.domain.User;

@Component(uniqueName = "paymentDistributionService")
public class PaymentDistributionService {
	private final ReceiptGenerationService receiptGenerationService;
	private final ReceiptDtoAssembler receiptDtoAssembler;
	private final ActivationAccNotificationGenerationService activationAccNotificationGenerationService;
	private final ActivationAccDtoAssembler activationAccDtoAssembler;
	private final DistributorComposite distributorComposite;

	public PaymentDistributionService(
			@Autowired(uniqueName = "receiptGenerationService") ReceiptGenerationService receiptGenerationService,
			@Autowired(uniqueName = "receiptDtoAssembler") ReceiptDtoAssembler receiptDtoAssembler,
			@Autowired(uniqueName = "activationAccDtoAssembler") ActivationAccDtoAssembler activationAccDtoAssembler,
			@Autowired(uniqueName = "activationAccNotificationGenerationService") ActivationAccNotificationGenerationService activationAccNotificationGenerationService,
			@Autowired(uniqueName = "distributorComposite") DistributorComposite distributorComposite) {
		this.receiptGenerationService = receiptGenerationService;
		this.receiptDtoAssembler = receiptDtoAssembler;
		this.activationAccDtoAssembler = activationAccDtoAssembler;
		this.activationAccNotificationGenerationService = activationAccNotificationGenerationService;
		this.distributorComposite = distributorComposite;
	}

	public void generateActivationNotification(Payment payment) {
		ReceiptDto receiptDto = receiptDtoAssembler.toDto(payment);
		Document document = receiptGenerationService.generateReceipt(receiptDto);
		distributorComposite.distribute(document, payment.getUser());
		generateActivationAccountNotification(payment.getUser());
	}

	//TODO envoyer une notification pour chaque item acheter au lieu d'une notif générique pour tout le order
	private void generateActivationAccountNotification(User user) {
		ActivationAccNotificationDto activationAccNotificationDto = activationAccDtoAssembler.toDto(user);
		Document document = activationAccNotificationGenerationService.generateActivationAccNotification(
				activationAccNotificationDto);
		distributorComposite.distribute(document, user);
	}
}
