package ca.ulaval.glo4003.bike.domain.station;

import java.util.List;

public interface StationRepository {
	Station findStationByName(String location);

	List<Station> fetchAllStation();

	void update(Station station);
}
