package ca.ulaval.glo4003.sulvlo.station.infra;

import java.util.List;
import java.util.Optional;

public interface StationDtoDao {
    Optional<StationInfraDto> findByStationName(String stationName);

    void update(StationInfraDto stationInfraDto);

    void save(StationInfraDto stationInfraDto);

    Optional<StationInfraDto> findByStationNumber(String stationNumber);

    List<StationInfraDto> findAll();
}
