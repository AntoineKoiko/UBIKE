package ca.ulaval.glo4003.sulvlo.station.api.assembler;

import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.sulvlo.station.api.response.BikeLocationResponse;
import ca.ulaval.glo4003.sulvlo.station.api.response.StationDetailsResponse;
import ca.ulaval.glo4003.sulvlo.station.api.response.StationSimplifiedResponse;
import ca.ulaval.glo4003.sulvlo.station.service.StationDetailsDto;

import java.util.List;
import java.util.Map;

@Component(uniqueName = "stationAssembler")
public class StationAssembler {
    public StationDetailsResponse toResponse(StationDetailsDto stationDetailsDto) {
        StationDetailsResponse stationDetailsResponse = new StationDetailsResponse();
        stationDetailsResponse.setStationMode(stationDetailsDto.stationMode().name());
        stationDetailsResponse.setStationNumber(stationDetailsDto.stationNumber());
        stationDetailsResponse.setName(stationDetailsDto.name());
        stationDetailsResponse.setLocation(stationDetailsDto.location());
        return stationDetailsResponse;

    }

    public List<StationSimplifiedResponse> toStationSimplifiedResponse(Map<String, String> allStationNameByNumber) {
        return allStationNameByNumber.entrySet().stream().map(entry -> {
            StationSimplifiedResponse stationSimplifiedResponse = new StationSimplifiedResponse();
            stationSimplifiedResponse.setStationName(entry.getValue());
            stationSimplifiedResponse.setStationNumber(entry.getKey());
            return stationSimplifiedResponse;
        }).toList();

    }

    public List<BikeLocationResponse> toBikeLocationResponse(Map<Integer, Boolean> hasBikeByPosition) {
        return hasBikeByPosition.entrySet().stream().map(entry -> {
            BikeLocationResponse bikeLocationResponse = new BikeLocationResponse();
            bikeLocationResponse.setAvailable(!entry.getValue());
            bikeLocationResponse.setPosition(entry.getKey());
            return bikeLocationResponse;
        }).toList();
    }
}
