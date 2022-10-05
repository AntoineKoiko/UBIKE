package ca.ulaval.glo4003.session.domain;

import java.time.MonthDay;
import java.time.Year;

public class WinterSession extends Session {
	protected WinterSession(Year year) {
		super(year, MonthDay.of(4, 21), MonthDay.of(1, 9));
	}
}
