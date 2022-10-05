package ca.ulaval.glo4003.docgen.service;

import ca.ulaval.glo4003.docgen.domain.Document;
import ca.ulaval.glo4003.docgen.domain.receipt.Receipt;
import ca.ulaval.glo4003.docgen.domain.receipt.ReceiptFactory;
import ca.ulaval.glo4003.docgen.domain.receipt.ReceiptWrapperFactory;
import ca.ulaval.glo4003.docgen.service.dto.ReceiptDto;
import ca.ulaval.glo4003.locator.domain.annotation.Autowired;
import ca.ulaval.glo4003.locator.domain.annotation.Component;

@Component(uniqueName = "receiptGenerationService")
public class ReceiptGenerationService {

	private final ReceiptFactory receiptFactory;
	private final ReceiptWrapperFactory receiptWrapperFactory;

	public ReceiptGenerationService(@Autowired(uniqueName = "receiptFactory") ReceiptFactory receiptFactory,
	                                @Autowired(uniqueName = "receiptWrapperFactory") ReceiptWrapperFactory receiptWrapperFactory) {
		this.receiptFactory = receiptFactory;
		this.receiptWrapperFactory = receiptWrapperFactory;
	}

	public Document generateFacture(ReceiptDto receiptDto) {
		Receipt receipt = receiptFactory.createReceipt(receiptDto);
		return receiptWrapperFactory.wrapReceipt(receipt);
	}
}
