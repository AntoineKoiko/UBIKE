package ca.ulaval.glo4003.sulvlo.station.domain;

import java.util.List;
import java.util.Optional;

public interface StationRepository {
    Optional<Station> findByStationName(String stationName);

    void update(Station station);

    void save(Station station);

    Optional<Station> findByStationNumber(String stationNumber);

    List<Station> findAll();
}
