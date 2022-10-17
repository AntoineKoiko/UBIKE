package ca.ulaval.glo4003.station.domain;

public interface StationRepository {
	Station findStationByName(String location);
}
