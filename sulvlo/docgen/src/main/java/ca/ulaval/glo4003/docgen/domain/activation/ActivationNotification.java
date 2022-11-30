package ca.ulaval.glo4003.docgen.domain.activation;

import ca.ulaval.glo4003.docgen.domain.Document;
import ca.ulaval.glo4003.user.domain.User;

public class ActivationNotification implements Document {
	private static final String activation = "Votre code d'activation de Velo:";
	private final User user;
	private final String tokenNumber;

	public ActivationNotification(User user, String tokenNumber) {
		this.user = user;
		this.tokenNumber = tokenNumber;
	}

	@Override
	public String toPrintable() {
		return activation +
				"\n" +
				"TOKEN_NUMBER: " + tokenNumber;
	}

	public User getUser() {
		return user;
	}
}
