package ca.ulaval.glo4003.payment.service.assembler;

import ca.ulaval.glo4003.docgen.service.dto.ReceiptDto;
import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.payment.domain.Payment;

@Component(uniqueName = "receiptDtoAssembler")
public class ReceiptDtoAssembler {
	public ReceiptDto toDto(Payment payment) {
		return new ReceiptDto(payment.getUser(), payment.getPrice().toStringCanDollar());
	}
}
