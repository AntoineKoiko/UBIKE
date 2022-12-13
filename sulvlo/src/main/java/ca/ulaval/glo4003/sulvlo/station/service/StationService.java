package ca.ulaval.glo4003.sulvlo.station.service;

import ca.ulaval.glo4003.locator.domain.annotation.Autowired;
import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.sulvlo.station.domain.BikeLocation;
import ca.ulaval.glo4003.sulvlo.station.domain.Station;
import ca.ulaval.glo4003.sulvlo.station.domain.StationRepository;
import jakarta.ws.rs.NotFoundException;

import java.util.Map;
import java.util.stream.Collectors;

@Component(uniqueName = "stationService")
public class StationService {
    private final StationRepository stationRepository;

    public StationService(@Autowired(uniqueName = "stationRepository") StationRepository stationRepository) {
        this.stationRepository = stationRepository;
    }

    public Map<String, String> fetchAllStationNameByNumber() {
        return stationRepository.findAll().stream().collect(Collectors.toMap(Station::getStationNumber, Station::getName));
    }


    public StationDetailsDto fetchStationDetails(String stationNumber) {
        return stationRepository.findByStationNumber(stationNumber)
                .map(station -> new StationDetailsDto(station.getStationNumber(), station.getName(),
                        station.getStationMode(), station.getLocation()))
                .orElseThrow(() -> new NotFoundException("Could not find station name"));
    }

    public Map<Integer, Boolean> fetchStationBikeRackDetails(String stationNumber) {
        return stationRepository.findByStationNumber(stationNumber)
                .map(station -> station.getBikeRack().getBikeLocations())
                .map(bikeLocations -> bikeLocations.stream()
                        .collect(Collectors.toMap(BikeLocation::getNumber, BikeLocation::hasBike)))
                .orElseThrow(() -> new NotFoundException("Could not find station name"));
    }
}
