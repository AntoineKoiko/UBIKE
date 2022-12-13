package ca.ulaval.glo4003.sulvlo.station.infra.memory;

import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.sulvlo.bike.domain.Bike;
import ca.ulaval.glo4003.sulvlo.station.domain.BikeLocation;
import ca.ulaval.glo4003.sulvlo.station.domain.Station;
import ca.ulaval.glo4003.sulvlo.station.infra.BikeLocationInfraDto;
import ca.ulaval.glo4003.sulvlo.station.infra.BikeRackInfraDto;
import ca.ulaval.glo4003.sulvlo.station.infra.StationInfraDto;

import java.util.Optional;
import java.util.stream.Collectors;

@Component(uniqueName = "stationMemoryAssembler")
public class StationMemoryAssembler {
    public BikeRackInfraDto toDto(Station station) {
        return new BikeRackInfraDto(station.getBikeRack().getBikeLocations().stream()
                .map(bikeLocation -> new BikeLocationInfraDto(bikeLocation.getNumber(),
                        bikeLocation.getBikeSerialNumber()))
                .collect(Collectors.toSet()));
    }

    public StationInfraDto toDto(Station station, BikeRackInfraDto bikeRackInfraDto) {
        return new StationInfraDto(bikeRackInfraDto, station.getLocation(), station.getName(), station.getStationMode(), station.getStationNumber());
    }

    public BikeLocation fromDto(BikeLocationInfraDto bikeLocationInfraDto, Optional<Bike> bike) {
        return new BikeLocation(bikeLocationInfraDto.number(), bike);
    }
}
