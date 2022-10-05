package ca.ulaval.glo4003.session.domain;


import ca.ulaval.glo4003.locator.domain.annotation.Component;

import java.time.Year;
import java.util.regex.Pattern;

@Component(uniqueName = "sessionFactory")
public class SessionFactory {

	private static final Pattern sessionValidator = Pattern.compile("^(A|H|E)(d{4})$", Pattern.CASE_INSENSITIVE);

	//TODO loader les sessions dispo dans une liste
	public Session create(String sessionCode) {
		if (!sessionValidator.matcher(sessionCode).matches()) {
			throw new RuntimeException();
		}
		Year year = Year.parse(sessionCode.substring(1));
		if (sessionCode.startsWith("A")) {
			return new FallSession(year);
		} else if (sessionCode.startsWith("H")) {
			return new SummerSession(year);
		} else if (sessionCode.startsWith("E")) {
			return new WinterSession(year);
		} else {
			throw new RuntimeException();
		}
	}
}
