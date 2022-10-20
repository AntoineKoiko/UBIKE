package ca.ulaval.glo4003.bike.domain.pass;

import ca.ulaval.glo4003.order.domain.Dollar;

public enum PassTimeDuration {
	OPTION_10_MINUTES(new Dollar(30f), 10),
	OPTION_30_MINUTES(new Dollar(50f), 30);

	private final Dollar price;
	private final int minutes;

	PassTimeDuration(Dollar price, int minutes) {
		this.price = price;
		this.minutes = minutes;
	}

	public int getMinutes() {
		return minutes;
	}

	public Dollar getPrice() {
		return price;
	}
}