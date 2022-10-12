package ca.ulaval.glo4003.station.domain;

import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.station.service.StationDto;

import java.util.HashMap;
import java.util.Map;

@Component(uniqueName = "stationFactory")
public class StationFactory {

	//private final BikeFactory bikeFactory;

	//public StationFactory(@Autowired(uniqueName = "bikeFactory") BikeFactory bikeFactory) {
	//	this.bikeFactory = bikeFactory;
	//}

	public Station createStation(StationDto stationDto) {
		Integer numberBike = Math.round(stationDto.getCapacity() * 0.8f);
		Map<Integer, Emplacement> emplacementMap = new HashMap<>();

		for (Integer i = 1; i <= stationDto.getCapacity(); i++) {
			Emplacement emplacement;
			if (i <= numberBike) {
				Integer bike = 0;
				//Bike bike = bikeFactory.createBike(80);
				emplacement = new Emplacement(i, bike);
			} else {
				emplacement = new Emplacement(i, null);
			}
			emplacementMap.put(i, emplacement);
		}
		return new Station(stationDto.getLocation(), stationDto.getName(), stationDto.getCapacity(), emplacementMap);
	}
}
