package ca.ulaval.glo4003.sulvlo.trip.service;

import ca.ulaval.glo4003.locator.domain.annotation.Autowired;
import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.sulvlo.account.domain.identification.Idul;
import ca.ulaval.glo4003.sulvlo.trip.domain.History;
import ca.ulaval.glo4003.sulvlo.trip.domain.HistoryRepository;
import ca.ulaval.glo4003.sulvlo.trip.domain.Trip;

import java.util.List;

@Component(uniqueName = "historyService")
public class HistoryService {
    private final HistoryRepository historyRepository;

    public HistoryService(@Autowired(uniqueName = "historyRepository") HistoryRepository historyRepository) {
        this.historyRepository = historyRepository;
    }

    public TripDto fetchTripDetails(Idul idul, String tripId) {
        History history = historyRepository.findByIdul(idul);

        Trip trip = history.findTripById(tripId);

        return new TripDto(trip.getFromStationName(), trip.getStart(),
                trip.getToStationName().orElse(null), trip.getEnd().orElse(null), trip.computeTimeMinutes());
    }

    public List<String> fetchAllTripNumbers(Idul idul) {
        History history = historyRepository.findByIdul(idul);
        return history.getTripNumbers();
    }

    public HistoryStatsDto computeHistoryStats(Idul idul) {
        History history = historyRepository.findByIdul(idul);

        String favoriteStationName = history.computeFavoriteStationName();
        long totalTripTime = history.computeTotalTripTime();
        double averageTripTime = history.computeAverageTripTime();
        long numberOfTrips = history.computeNumberOfTrips();

        return new HistoryStatsDto(totalTripTime, averageTripTime, numberOfTrips, favoriteStationName);
    }
}
