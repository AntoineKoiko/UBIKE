package ca.ulaval.glo4003.station.infra;

import ca.ulaval.glo4003.locator.domain.annotation.Autowired;
import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.station.domain.Station;
import ca.ulaval.glo4003.station.domain.StationRepository;

import java.util.Map;

@Component(uniqueName = "stationRepository")
public class StationRepositoryInMemoryImpl implements StationRepository {
	private final Map<String, Station> stationsByName;

	public StationRepositoryInMemoryImpl(@Autowired(uniqueName = "stations") Map<String, Station> stationsByName) {
		this.stationsByName = stationsByName;
	}

	@Override
	public Station findStationByName(String location) {
		return stationsByName.get(location);
	}
}
