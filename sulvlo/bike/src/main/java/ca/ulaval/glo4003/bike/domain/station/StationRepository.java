package ca.ulaval.glo4003.bike.domain.station;

public interface StationRepository {
	Station findStationByName(String location);

	void update(Station station);
}
