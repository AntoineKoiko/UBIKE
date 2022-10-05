package ca.ulaval.glo4003.order.domain;

public class Sum {
	private Dollar innerDollar;

	public Sum(Dollar dollar) {
		this.innerDollar = dollar;
	}

	public Dollar withdraw(Dollar unPaidedAmount) {
		if (innerDollar.greaterThan(unPaidedAmount)) {
			innerDollar = innerDollar.minus(unPaidedAmount);
			return new Dollar(0);
		} else {
			innerDollar = new Dollar(0);
			return unPaidedAmount.minus(innerDollar);
		}
	}
}
