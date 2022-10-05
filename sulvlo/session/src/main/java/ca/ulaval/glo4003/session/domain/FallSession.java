package ca.ulaval.glo4003.session.domain;

import java.time.MonthDay;
import java.time.Year;

public class FallSession extends Session {

	protected FallSession(Year year) {
		super(year, MonthDay.of(12, 16), MonthDay.of(9, 6));
	}
}
