package ca.ulaval.glo4003.docgen.domain.receipt;

import ca.ulaval.glo4003.user.domain.Language;

public enum ReceiptTraduction {
	TITLE("Votre facture", "Your Receipt");
	private final String fr;
	private final String en;

	ReceiptTraduction(String fr, String en) {
		this.fr = fr;
		this.en = en;
	}

	public String getFromLanguage(Language language) {
		if (language.equals(Language.FR)) {
			return fr;
		} else {
			return en;
		}
	}
}
