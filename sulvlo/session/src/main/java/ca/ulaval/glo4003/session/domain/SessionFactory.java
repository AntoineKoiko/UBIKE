package ca.ulaval.glo4003.session.domain;

import ca.ulaval.glo4003.injection.domain.annotation.Autowired;
import ca.ulaval.glo4003.injection.domain.annotation.Component;
import ca.ulaval.glo4003.session.service.SessionDto;

import java.security.InvalidParameterException;
import java.time.LocalDate;

@Component(uniqueName = "sessionFactory")
public class SessionFactory {

	private final SessionRepository sessionRepository;

	public SessionFactory(@Autowired(uniqueName = "sessionRepository") SessionRepository sessionRepository) {
		this.sessionRepository = sessionRepository;
	}

	public Session create(String sessionCode) {
		SessionDto session = this.sessionRepository.findByCode(sessionCode);
		if (session == null) {
			throw new InvalidParameterException(
					(String.format("This session is not already available: %s", sessionCode)));
		}
		LocalDate start = LocalDate.parse(session.start());
		LocalDate end = LocalDate.parse(session.end());
		return new Session(session.code(), start, end);
	}
}
