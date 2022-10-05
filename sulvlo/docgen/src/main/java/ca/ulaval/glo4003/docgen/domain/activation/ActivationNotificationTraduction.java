package ca.ulaval.glo4003.docgen.domain.activation;

import ca.ulaval.glo4003.user.domain.Language;

public enum ActivationNotificationTraduction {
	MESSAGE("Votre code d'activation de Velo:", "Your Bike Activation Code:");
	private final String fr;
	private final String en;

	ActivationNotificationTraduction(String fr, String en) {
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
