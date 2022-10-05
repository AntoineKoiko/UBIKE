package ca.ulaval.glo4003.order.domain;

public class Price {
	private final float can;

	public Price(float can) {
		this.can = can;
	}

	public Price minus(Price price) {
		return new Price(getCan() - price.getCan());
	}

	public float getCan() {
		return can;
	}

	public boolean isZero() {
		return can == 0.00;
	}

	public Price plus(Price oldPrice) {
		return new Price(this.can + oldPrice.getCan());
	}

	public Price floorMinus(Price priceToSubtract) {
		//TODO
		this.getCan() - priceToSubtract.getCan();
	}
}
