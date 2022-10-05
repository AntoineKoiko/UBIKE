package ca.ulaval.glo4003.docgen.service.dto;

import ca.ulaval.glo4003.user.domain.User;

public class FactureDto {
	private final User user;
	//TODO mettre les attributes de l'order et du paiement pour monter la facture

	public FactureDto(User user) {
		this.user = user;
	}

	public User getUser() {
		return user;
	}
}
