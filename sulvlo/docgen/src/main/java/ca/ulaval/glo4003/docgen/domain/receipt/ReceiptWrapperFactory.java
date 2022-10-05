package ca.ulaval.glo4003.docgen.domain.receipt;

import ca.ulaval.glo4003.docgen.domain.Document;
import ca.ulaval.glo4003.docgen.domain.email.Email;
import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.user.domain.ContactType;

import java.util.List;

@Component(uniqueName = "receiptWrapperFactory")
public class ReceiptWrapperFactory {
	public Document wrapReceipt(Receipt receipt) {
		if (receipt.getUser().identification().getContactInfo().canUse(ContactType.EMAIL)) {
			return new Email(List.of(receipt));
		} else {
			return receipt;
		}
	}
}
