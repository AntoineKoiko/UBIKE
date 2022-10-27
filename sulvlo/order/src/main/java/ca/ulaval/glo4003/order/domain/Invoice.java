package ca.ulaval.glo4003.order.domain;

import java.time.LocalDate;

public class Invoice {
	private final LocalDate dueDate;
	private final Sum dueSum;

	public Invoice(LocalDate duDate, Sum sum) {
		this.dueDate = duDate;
		this.dueSum = sum;
	}

	public boolean mustBePayed() {
		return (LocalDate.now().isAfter(dueDate) || LocalDate.now().isEqual(dueDate)) && !dueSum.isZero();
	}

	public Dollar getReminderToPay() {
		return dueSum.getReminder();
	}

	public void pay(Sum sum) {
		dueSum.withdraw(sum);
	}
}
