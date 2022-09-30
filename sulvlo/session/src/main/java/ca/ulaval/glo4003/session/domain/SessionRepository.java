package ca.ulaval.glo4003.session.domain;

import ca.ulaval.glo4003.session.service.SessionDto;

public interface SessionRepository {

	void save(SessionDto sessionDto);

	void loadSessions();

	SessionDto findByCode(String code);
}
