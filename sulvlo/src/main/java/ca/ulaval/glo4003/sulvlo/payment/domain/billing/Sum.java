package ca.ulaval.glo4003.sulvlo.payment.domain.billing;

public class Sum {
	private Dollar innerDollar;

	public Sum(Dollar dollar) {
		this.innerDollar = dollar;
	}

	public boolean greaterThan(Dollar price) {
		return this.innerDollar.greaterThan(price);
	}

	public boolean greaterThanOrEqual(Dollar price) {
		return this.innerDollar.greaterThanOrEq(price);
	}

	public boolean isZero() {
		return innerDollar.isZero();
	}

	public Dollar getReminder() {
		return innerDollar;
	}

	public void withdraw(Sum otherSum) {
		innerDollar = otherSum.withdraw(innerDollar);
	}

	public Dollar withdraw(Dollar unPaidAmount) {
		if (innerDollar.greaterThan(unPaidAmount)) {
			innerDollar = innerDollar.minus(unPaidAmount);
			return new Dollar(0);
		} else {
			Dollar newUnPaidAmount = unPaidAmount.minus(innerDollar);
			innerDollar = new Dollar(0);
			return newUnPaidAmount;
		}
	}
}
