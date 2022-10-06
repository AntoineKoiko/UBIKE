package ca.ulaval.glo4003.payment.service;

import ca.ulaval.glo4003.distribution.domain.DistributorComposite;
import ca.ulaval.glo4003.docgen.domain.Document;
import ca.ulaval.glo4003.docgen.service.ReceiptGenerationService;
import ca.ulaval.glo4003.docgen.service.dto.ReceiptDto;
import ca.ulaval.glo4003.locator.domain.annotation.Autowired;
import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.payment.domain.Payment;

@Component(uniqueName = "paymentFactureDistributionService")
public class PaymentFactureDistributionService {
	private final ReceiptGenerationService receiptGenerationService;
	private final ReceiptDtoAssembler receiptDtoAssembler;
	private final DistributorComposite distributorComposite;

	public PaymentFactureDistributionService(
			@Autowired(uniqueName = "receiptGenerationService") ReceiptGenerationService receiptGenerationService,
			@Autowired(uniqueName = "receiptDtoAssembler") ReceiptDtoAssembler receiptDtoAssembler,
			@Autowired(uniqueName = "distributorComposite") DistributorComposite distributorComposite) {
		this.receiptGenerationService = receiptGenerationService;
		this.receiptDtoAssembler = receiptDtoAssembler;
		this.distributorComposite = distributorComposite;
	}

	public void generateActivationNotification(Payment payment) {
		ReceiptDto receiptDto = receiptDtoAssembler.toDto(payment);
		Document document = receiptGenerationService.generateReceipt(receiptDto);
		distributorComposite.distribute(document, payment.getUser());
	}
}
