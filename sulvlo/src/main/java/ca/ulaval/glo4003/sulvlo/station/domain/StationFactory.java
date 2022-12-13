package ca.ulaval.glo4003.sulvlo.station.domain;

import ca.ulaval.glo4003.locator.domain.annotation.Autowired;
import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.sulvlo.bike.domain.BikeFactory;
import ca.ulaval.glo4003.sulvlo.station.service.StationCreationDto;

import java.util.LinkedHashSet;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;

@Component(uniqueName = "stationFactory")
public class StationFactory {
    private static final double OCCUPANCY_BIKE_RATE = 0.8;
    private final BikeFactory bikeFactory;

    public StationFactory(@Autowired(uniqueName = "bikeFactory") BikeFactory bikeFactory) {
        this.bikeFactory = bikeFactory;
    }

    public Station createBikePopulatedStation(StationCreationDto stationDto) {
        long bikeSize = Math.round(stationDto.capacity() * OCCUPANCY_BIKE_RATE);

        Set<BikeLocation> bikeLocations = new LinkedHashSet<>();
        for (int i = 1; i <= stationDto.capacity(); i = i + 1) {
            if (i <= bikeSize) {
                bikeLocations.add(new BikeLocation(i, Optional.of(this.bikeFactory.createBike())));
            } else {
                bikeLocations.add(new BikeLocation(i));
            }
        }

        return new Station(new BikeRack(bikeLocations), stationDto.location(), stationDto.name(), StationMode.OK, UUID.randomUUID().toString());
    }
}
