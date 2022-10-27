package ca.ulaval.glo4003.bike.api.assembler;

import ca.ulaval.glo4003.bike.api.response.LocationResponse;
import ca.ulaval.glo4003.bike.api.response.StationResponse;
import ca.ulaval.glo4003.bike.domain.station.Station;
import ca.ulaval.glo4003.locator.domain.annotation.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Component(uniqueName = "stationAssembler")
public class StationAssembler {

	public List<StationResponse> toResponse(List<Station> stationList) {
		return stationList.stream().map(StationAssembler::stationToResponse).collect(Collectors.toList());
	}

	private static StationResponse stationToResponse(Station station) {
		StationResponse stationResponse = new StationResponse();
		Integer stationCapacity = station.getCapacity();
		List<LocationResponse> locationResponses = new ArrayList<>();

		for (int i = 1; i <= stationCapacity; i++) {
			LocationResponse locationResponse = new LocationResponse();

			locationResponse.setNumber(i);
			locationResponse.setHasBike(station.locationHasBike(i));
			locationResponses.add(locationResponse);
		}
		stationResponse.setName(station.getName());
		stationResponse.setLocation(station.getLocation());
		stationResponse.setCapacity(stationCapacity);
		stationResponse.setBikeLocationDesc(locationResponses);
		return stationResponse;
	}
}
