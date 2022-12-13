package ca.ulaval.glo4003.sulvlo.trip.api;

import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.sulvlo.trip.api.response.HistoryStatsResponse;
import ca.ulaval.glo4003.sulvlo.trip.api.response.TripDetailedResponse;
import ca.ulaval.glo4003.sulvlo.trip.api.response.TripsResponse;
import ca.ulaval.glo4003.sulvlo.trip.service.HistoryStatsDto;
import ca.ulaval.glo4003.sulvlo.trip.service.TripDto;

import java.util.List;

@Component(uniqueName = "tripAssembler")
public class TripAssembler {
    public TripsResponse toResponse(List<String> tripNumbers) {
        TripsResponse tripsResponse = new TripsResponse();
        tripsResponse.setTripNumbers(tripNumbers);
        return tripsResponse;
    }

    public TripDetailedResponse toResponse(TripDto tripDto) {
        TripDetailedResponse tripDetailedResponse = new TripDetailedResponse();
        tripDetailedResponse.setEnd(tripDto.end());
        tripDetailedResponse.setStart(tripDto.start());
        tripDetailedResponse.setMinutesSpent(tripDto.minutesSpent());
        tripDetailedResponse.setFromStationName(tripDto.fromStationName());
        tripDetailedResponse.setToStationName(tripDto.toStationName());
        return tripDetailedResponse;
    }

    public HistoryStatsResponse toResponse(HistoryStatsDto historyStatsDto) {
        HistoryStatsResponse historyStatsResponse = new HistoryStatsResponse();
        historyStatsResponse.setAverageTripTime(historyStatsResponse.getAverageTripTime());
        historyStatsResponse.setNumberOfTrips(historyStatsDto.numberOfTrips());
        historyStatsResponse.setFavoriteStation(historyStatsDto.favoriteStation());
        historyStatsResponse.setTotalTripTime(historyStatsDto.totalTripTime());
        return historyStatsResponse;
    }
}
