package ca.ulaval.glo4003.sulvlo.trip.service;

import ca.ulaval.glo4003.sulvlo.account.domain.AccountException;
import ca.ulaval.glo4003.sulvlo.account.domain.AccountId;
import ca.ulaval.glo4003.sulvlo.account.domain.identification.Idul;
import ca.ulaval.glo4003.sulvlo.trip.domain.*;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.ArrayList;
import java.util.List;

import static org.mockito.Mockito.mock;

@ExtendWith(MockitoExtension.class)
class HistoryServiceTest {

    @Test
    void givenValidIdulAndValidBikeId_whenFetchTripDetails_thenTripDetails() throws AccountException, TripException {
        //given
        AccountId accountId = new AccountId(new Idul("ANCOU264"));
        HistoryRepository historyRepository = mock(HistoryRepository.class);
        History history = new History(new ArrayList<>(), new TripFactory());
        String bikeSerialNumber = "1234";
        history.addTrip(bikeSerialNumber, "PEPS", Reason.LEASE);
        history.endTrip(bikeSerialNumber, "PEPS OUT");
        String tripId = history.getTripNumbers().get(0);
        Mockito.when(historyRepository.findByAccountId(accountId))
                .thenReturn(history);

        HistoryService historyService = new HistoryService(historyRepository);
        //when
        historyService.fetchTripDetails(accountId, tripId);
        //then
        Mockito.verify(historyRepository).findByAccountId(accountId);
    }

    @Test
    void givenValidIdul_whenFetchAllTripNumber_thenTripNumbers() {
        //given
        String tripId = "1234";
        AccountId accountId = mock(AccountId.class);
        List<String> tripNumbers = List.of(tripId);
        HistoryRepository historyRepository = mock(HistoryRepository.class);
        History history = mock(History.class);
        Mockito.when(historyRepository.findByAccountId(accountId))
                .thenReturn(history);
        Mockito.when(history.getTripNumbers()).thenReturn(tripNumbers);

        HistoryService historyService = new HistoryService(historyRepository);
        //when
        historyService.fetchAllTripNumbers(accountId);
        //then
        Mockito.verify(history).getTripNumbers();
    }

    @Test
    void givenValidIdul_whenComputeHistoryStats_thenHistoryStatsComputed() {
        //given
        AccountId accountId = mock(AccountId.class);
        HistoryRepository historyRepository = mock(HistoryRepository.class);
        History history = mock(History.class);
        Mockito.when(historyRepository.findByAccountId(accountId))
                .thenReturn(history);

        Mockito.when(history.computeFavoriteStationName()).thenReturn("PEPS");
        Mockito.when(history.computeTotalTripTime()).thenReturn(42L);
        Mockito.when(history.computeAverageTripTime()).thenReturn(24.0);
        Mockito.when(history.computeNumberOfTrips()).thenReturn(12L);

        HistoryService historyService = new HistoryService(historyRepository);
        //when
        historyService.computeHistoryStats(accountId);
        //then
        Mockito.verify(history).computeFavoriteStationName();
        Mockito.verify(history).computeTotalTripTime();
        Mockito.verify(history).computeAverageTripTime();
        Mockito.verify(history).computeNumberOfTrips();
    }
}