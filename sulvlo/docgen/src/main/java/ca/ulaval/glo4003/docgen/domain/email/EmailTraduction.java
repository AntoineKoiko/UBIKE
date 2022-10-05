package ca.ulaval.glo4003.docgen.domain.email;

import ca.ulaval.glo4003.user.domain.Language;

public enum EmailTraduction {
	GREETINGS("Bonjour", "Hi");
	private final String fr;
	private final String en;

	EmailTraduction(String fr, String en) {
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
