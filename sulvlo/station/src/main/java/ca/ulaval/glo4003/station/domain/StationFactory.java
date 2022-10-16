package ca.ulaval.glo4003.station.domain;

import ca.ulaval.glo4003.bike.domain.bike.BikeFactory;
import ca.ulaval.glo4003.locator.domain.annotation.Autowired;
import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.station.service.StationDto;

import java.util.LinkedHashSet;
import java.util.Set;

@Component(uniqueName = "stationFactory")
public class StationFactory {

	private static final boolean withCharge = true;
	private final BikeFactory bikeFactory;

	public StationFactory(@Autowired(uniqueName = "bikeFactory") BikeFactory bikeFactory) {
		this.bikeFactory = bikeFactory;
	}

	public Station createStation(StationDto stationDto) {
		Integer numberBike = Math.round(stationDto.getCapacity() * 0.8f);
		Set<BikeLocation> bikeLocations = new LinkedHashSet<>();

		for (Integer i = 1; i <= stationDto.getCapacity(); i++) {
			if (i <= numberBike) {
				bikeLocations.add(new BikeLocation(i, bikeFactory.createBike()));
			} else {
				bikeLocations.add(new BikeLocation(i, null));
			}
		}
		return new Station(stationDto.getLocation(), stationDto.getName(), stationDto.getCapacity(), bikeLocations,
				withCharge);
	}
}
