package ca.ulaval.glo4003.order.domain;

public class Dollar {
	private final float can;

	public Dollar(float can) {
		this.can = can;
	}

	public Dollar minus(Dollar dollar) {
		return new Dollar(getCan() - dollar.getCan());
	}

	public float getCan() {
		return can;
	}

	public boolean isZero() {
		return can == 0.00;
	}

	public Dollar plus(Dollar oldDollar) {
		return new Dollar(this.can + oldDollar.getCan());
	}

	public boolean greaterThan(Dollar otherDollar) {
		return this.can > otherDollar.getCan();
	}

	public String toStringCanDollar() {
		return can + " $";
	}
}
