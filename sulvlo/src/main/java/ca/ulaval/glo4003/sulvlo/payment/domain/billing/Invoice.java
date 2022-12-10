package ca.ulaval.glo4003.sulvlo.payment.domain.billing;

import java.time.LocalDate;

public class Invoice {
	private final LocalDate dueDate;
	private final Sum dueSum;
	private final PaymentInfo paymentInfo;

	public Invoice(LocalDate duDate, Sum sum, PaymentInfo paymentInfo) {
		this.dueDate = duDate;
		this.dueSum = sum;
		this.paymentInfo = paymentInfo;
	}

	public boolean mustBePayed() {
		return (LocalDate.now().isAfter(dueDate) || LocalDate.now().isEqual(dueDate)) && !dueSum.isZero();
	}
	public void pay() {
		if (paymentInfo.bank().chargeCreditCardFor(dueSum.getReminder(), paymentInfo.creditCard())){
			dueSum.withdraw(dueSum.getReminder());
		}
	}
}
