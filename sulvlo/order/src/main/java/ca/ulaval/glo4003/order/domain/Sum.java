package ca.ulaval.glo4003.order.domain;

public class Sum {
	private Dollar innerDollar;

	public Sum(Dollar dollar) {
		this.innerDollar = dollar;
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

	public boolean greaterThan(Dollar price) {
		return this.innerDollar.greaterThan(price);
	}
}
