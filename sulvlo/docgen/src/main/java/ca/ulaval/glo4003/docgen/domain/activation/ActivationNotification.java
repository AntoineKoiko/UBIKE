package ca.ulaval.glo4003.docgen.domain.activation;

import ca.ulaval.glo4003.docgen.domain.Document;
import ca.ulaval.glo4003.user.domain.Language;
import ca.ulaval.glo4003.user.domain.User;

public class ActivationNotification implements Document {
	private final User user;
	private final String tokenNumber;

	public ActivationNotification(User user, String tokenNumber) {
		this.user = user;
		this.tokenNumber = tokenNumber;
	}

	@Override
	public String toPrintable(Language language) {
		return new StringBuilder()
				.append(ActivationNotificationTraduction.MESSAGE.getFromLanguage(language))
				.append("\n")
				.append("TOKEN_NUMBER: ").append(tokenNumber).toString();
	}

	public User getUser() {
		return user;
	}
}
