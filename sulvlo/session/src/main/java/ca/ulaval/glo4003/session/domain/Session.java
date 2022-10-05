package ca.ulaval.glo4003.session.domain;

import java.time.MonthDay;
import java.time.Year;

public abstract class Session {
	private final Year year;
	private final MonthDay end;
	private final MonthDay start;

	protected Session(Year year, MonthDay end, MonthDay start) {
		this.year = year;
		this.end = end;
		this.start = start;
	}

	public boolean isActive() {
		return Year.now().getValue() == year.getValue() &&
				(start.isBefore(MonthDay.now()) && end.isAfter(MonthDay.now()));
	}
}
