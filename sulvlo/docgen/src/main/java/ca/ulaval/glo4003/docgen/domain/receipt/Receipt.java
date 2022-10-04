package ca.ulaval.glo4003.docgen.domain.receipt;

import ca.ulaval.glo4003.docgen.domain.Document;
import ca.ulaval.glo4003.user.domain.Language;
import ca.ulaval.glo4003.user.domain.User;

public class Receipt implements Document {
	private final User user;

	public Receipt(User user) {
		this.user = user;
	}

	@Override
	public String toPrintable(Language language) {
		return new StringBuilder().append(ReceiptTraduction.TITLE.getFromLanguage(language))
				.append("param de facture ici").toString();
	}

	public User getUser() {
		return user;
	}
}
