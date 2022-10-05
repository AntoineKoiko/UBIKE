package ca.ulaval.glo4003.payment.service;

import ca.ulaval.glo4003.distribution.domain.DistributorComposite;
import ca.ulaval.glo4003.docgen.domain.Document;
import ca.ulaval.glo4003.docgen.domain.receipt.Receipt;
import ca.ulaval.glo4003.docgen.domain.receipt.ReceiptFactory;
import ca.ulaval.glo4003.docgen.domain.receipt.ReceiptWrapperFactory;
import ca.ulaval.glo4003.docgen.service.dto.ReceiptDto;
import ca.ulaval.glo4003.locator.domain.annotation.Autowired;
import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.payment.domain.Payment;

@Component(uniqueName = "paymentFactureDistributionService")
public class PaymentFactureDistributionService {
	private final ReceiptWrapperFactory receiptWrapperFactory;
	private final ReceiptFactory receiptFactory;
	private final ReceiptDtoAssembler receiptDtoAssembler;
	private final DistributorComposite distributorComposite;

	public PaymentFactureDistributionService(
			@Autowired(uniqueName = "receiptWrapperFactory") ReceiptWrapperFactory receiptWrapperFactory,
			@Autowired(uniqueName = "receiptFactory") ReceiptFactory receiptFactory,
			@Autowired(uniqueName = "receiptDtoAssembler") ReceiptDtoAssembler receiptDtoAssembler,
			@Autowired(uniqueName = "distributorComposite") DistributorComposite distributorComposite) {
		this.receiptWrapperFactory = receiptWrapperFactory;
		this.receiptFactory = receiptFactory;
		this.receiptDtoAssembler = receiptDtoAssembler;
		this.distributorComposite = distributorComposite;
	}

	public void generateActivationNotification(Payment payment) {
		ReceiptDto receiptDto = receiptDtoAssembler.toDto(payment);
		Receipt receipt = receiptFactory.createReceipt(receiptDto);
		Document document = receiptWrapperFactory.wrapReceipt(receipt);
		distributorComposite.distribute(document, payment.getUser());
	}
}
