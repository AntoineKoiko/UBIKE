package ca.ulaval.glo4003.session.domain;

import java.time.MonthDay;
import java.time.Year;

public class SummerSession extends Session {
	protected SummerSession(Year year) {
		super(year, MonthDay.of(8, 11), MonthDay.of(5, 1));
	}
}
