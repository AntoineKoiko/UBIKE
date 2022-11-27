package ca.ulaval.glo4003.docgen.domain.receipt;

import ca.ulaval.glo4003.docgen.domain.Document;
import ca.ulaval.glo4003.user.domain.User;

public class Receipt implements Document {
	private static final String receipt = "Votre facture";
	private final User user;
	private final String total;

	public Receipt(User user, String total) {
		this.user = user;
		this.total = total;
	}

	@Override
	public String toPrintable() {
		return receipt +
				"Total: " + total;
	}

	public User getUser() {
		return user;
	}
}
