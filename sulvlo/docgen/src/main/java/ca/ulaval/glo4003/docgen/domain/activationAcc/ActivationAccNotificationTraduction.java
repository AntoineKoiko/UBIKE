package ca.ulaval.glo4003.docgen.domain.activationAcc;

import ca.ulaval.glo4003.user.domain.Language;

public enum ActivationAccNotificationTraduction {

	MESSAGE("Votre compte SULVLO est maintenant actif.", "Your SULVLO account is now active.");

	private final String fr;
	private final String en;

	ActivationAccNotificationTraduction(String fr, String en) {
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
