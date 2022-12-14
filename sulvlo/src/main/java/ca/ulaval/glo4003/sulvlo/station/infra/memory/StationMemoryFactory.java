package ca.ulaval.glo4003.sulvlo.station.infra.memory;

import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.sulvlo.station.domain.BikeLocation;
import ca.ulaval.glo4003.sulvlo.station.domain.BikeRack;
import ca.ulaval.glo4003.sulvlo.station.domain.Station;
import ca.ulaval.glo4003.sulvlo.station.infra.StationInfraDto;

import java.util.Optional;
import java.util.Set;

@Component(uniqueName = "stationMemoryFactory")
public class StationMemoryFactory {
    public Optional<Station> createStation(Optional<StationInfraDto> stationInfraDto,
                                           Optional<Set<BikeLocation>> bikeLocations) {
        return stationInfraDto.flatMap(infraDto -> bikeLocations
                .map(locations -> new Station(new BikeRack(locations), infraDto.location(),
                        infraDto.name(), infraDto.stationMode(), stationInfraDto.get().stationNumber())));
    }
}
