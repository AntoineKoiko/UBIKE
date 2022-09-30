package ca.ulaval.glo4003.session.infra;

import ca.ulaval.glo4003.injection.domain.annotation.Component;
import ca.ulaval.glo4003.session.domain.SessionRepository;
import ca.ulaval.glo4003.session.service.SessionDto;
import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;

import java.io.FileReader;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

@Component(uniqueName = "sessionRepository")
public class SessionRepositoryLoadFileImpl implements SessionRepository {

	private static final Map<String, SessionDto> sessions = new HashMap<>();

	private static final JSONParser parser = new JSONParser();

	private String sessionFile = "sessions.json";

	public SessionRepositoryLoadFileImpl() {
		loadSessions();
	}

	@Override
	public void save(SessionDto session) {
		sessions.putIfAbsent(session.code(), session);
	}

	@Override
	public void loadSessions() {
		try {
			JSONArray a = (JSONArray) parser.parse(new FileReader("./" + sessionFile));

			for (Object object : a) {
				JSONObject session = (JSONObject) object;

				String code = (String) session.get("code");
				String start = (String) session.get("start");
				String end = (String) session.get("end");
				save(new SessionDto(code, start, end));
			}
		} catch (IOException | ParseException e) {
			System.err.println("SessionFactory.parseJsonFile: " + e);
		}
		System.out.println("SessionRepositoryLoadFile: nb sessions loaded: " + sessions.size());
	}

	@Override
	public SessionDto findByCode(String code) {
		if (sessions.containsKey(code)) {
			return sessions.get(code);
		}
		return null;
	}

}
