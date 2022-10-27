package ca.ulaval.glo4003.docgen.domain.receipt;

import ca.ulaval.glo4003.docgen.service.dto.ReceiptDto;
import ca.ulaval.glo4003.locator.domain.annotation.Component;

@Component(uniqueName = "receiptFactory")
public class ReceiptFactory {
	public Receipt createReceipt(ReceiptDto receiptDto) {
		return new Receipt(receiptDto.getUser(), receiptDto.getTotal());
	}
}
