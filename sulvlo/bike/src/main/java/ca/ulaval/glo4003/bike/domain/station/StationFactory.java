package ca.ulaval.glo4003.bike.domain.station;

import ca.ulaval.glo4003.bike.domain.bike.BikeFactory;
import ca.ulaval.glo4003.bike.service.dto.StationDto;
import ca.ulaval.glo4003.locator.domain.annotation.Autowired;
import ca.ulaval.glo4003.locator.domain.annotation.Component;

import java.util.LinkedHashSet;
import java.util.Set;

@Component(uniqueName = "stationFactory")
public class StationFactory {

	private static final boolean WITH_CHARGE = true;
	private static final double OCCUPANCY_BIKE_RATE = 0.8;
	private final BikeFactory bikeFactory;

	public StationFactory(@Autowired(uniqueName = "bikeFactory") BikeFactory bikeFactory) {
		this.bikeFactory = bikeFactory;
	}

	public Station createBikePopulatedStation(StationDto stationDto) {
		long numberBike = Math.round(stationDto.capacity() * OCCUPANCY_BIKE_RATE);
		Set<BikeLocation> bikeLocations = new LinkedHashSet<>();

		for (Integer i = 1; i <= stationDto.capacity(); i++) {
			if (i <= numberBike) {
				bikeLocations.add(new BikeLocation(i, bikeFactory.createBike()));
			} else {
				bikeLocations.add(new BikeLocation(i));
			}
		}
		return new Station(stationDto.location(), stationDto.name(), stationDto.capacity(), bikeLocations,
				WITH_CHARGE);
	}
}
