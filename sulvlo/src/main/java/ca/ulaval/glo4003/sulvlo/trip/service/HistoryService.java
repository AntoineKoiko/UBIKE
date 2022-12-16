package ca.ulaval.glo4003.sulvlo.trip.service;

import ca.ulaval.glo4003.locator.domain.annotation.Autowired;
import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.sulvlo.account.domain.AccountId;
import ca.ulaval.glo4003.sulvlo.trip.domain.History;
import ca.ulaval.glo4003.sulvlo.trip.domain.HistoryRepository;
import ca.ulaval.glo4003.sulvlo.trip.domain.Trip;
import ca.ulaval.glo4003.sulvlo.trip.domain.TripException;

import java.util.List;

@Component(uniqueName = "historyService")
public class HistoryService {
	private final HistoryRepository historyRepository;

	public HistoryService(@Autowired(uniqueName = "historyRepository") HistoryRepository historyRepository) {
		this.historyRepository = historyRepository;
	}

	public TripDto fetchTripDetails(AccountId accountId, String tripId) throws TripException {
		History history = historyRepository.findByAccountId(accountId);

		Trip trip = history.findTripById(tripId);

		return new TripDto(trip.getFromStationName(), trip.getStart(),
				trip.getToStationName().orElse(null), trip.getEnd().orElse(null), trip.computeTimeSecondes());
	}

	public List<String> fetchAllTripNumbers(AccountId accountId) {
		History history = historyRepository.findByAccountId(accountId);
		return history.getTripNumbers();
	}

	public HistoryStatsDto computeHistoryStats(AccountId accountId) {
		History history = historyRepository.findByAccountId(accountId);

		String favoriteStationName = history.computeFavoriteStationName();
		long totalTripTime = history.computeTotalTripTime();
		Double averageTripTime = history.computeAverageTripTime();
		long numberOfTrips = history.computeNumberOfTrips();

		return new HistoryStatsDto(totalTripTime, averageTripTime, numberOfTrips, favoriteStationName);
	}
}
