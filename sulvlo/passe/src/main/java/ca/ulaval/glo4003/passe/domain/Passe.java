package ca.ulaval.glo4003.passe.domain;


import ca.ulaval.glo4003.order.domain.BuyableItem;
import ca.ulaval.glo4003.user.domain.User;

public class Passe extends BuyableItem {

	public Passe(User userOwner) {
		super(userOwner);
	}
}