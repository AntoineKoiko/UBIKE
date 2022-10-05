package ca.ulaval.glo4003.docgen.domain.receipt;

import ca.ulaval.glo4003.docgen.service.dto.FactureDto;
import ca.ulaval.glo4003.locator.domain.annotation.Component;

@Component(uniqueName = "receiptFactory")
public class ReceiptFactory {
	public Receipt createReceipt(FactureDto factureDto) {
		//TODO faire une facture
		return new Receipt(factureDto.getUser());
	}
}
