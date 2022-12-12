package ca.ulaval.glo4003.sulvlo.station.domain;

import java.util.Optional;

public interface StationRepository {
    Optional<Station> findByStationName(String stationName);

    void update(Station station);

    void save(Station station);
}
