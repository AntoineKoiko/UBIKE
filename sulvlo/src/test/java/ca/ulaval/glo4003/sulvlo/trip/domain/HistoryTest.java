package ca.ulaval.glo4003.sulvlo.trip.domain;

import ca.ulaval.glo4003.sulvlo.pass.domain.PassUsageDto;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.api.function.Executable;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.ArrayList;
import java.util.Objects;
import java.util.Optional;
import java.util.concurrent.TimeUnit;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.mock;

@ExtendWith(MockitoExtension.class)
class HistoryTest {
    private List<Trip> trips;
    private History history;

    @BeforeEach
    void setup() {
        this.trips = new ArrayList<>();
        TripFactory tripFactory = new TripFactory();
        history = new History(trips, tripFactory);
    }

    @Test
    void givenNewLeaseTrip_whenAddingTrip_thenTripIsSavedInHistory() {
        //given
        String bikeSerialNumber = "1234";
        String fromStation = "PEPS";
        Reason reason = Reason.LEASE;
        //when
        history.addTrip(bikeSerialNumber, fromStation, reason);
        //then
        Assertions.assertEquals(1, trips.size());
        Optional<Trip> savedTrip = trips.stream().findFirst();
        Assertions.assertEquals(bikeSerialNumber, savedTrip.get().getBikeSerialNumber());
        Assertions.assertEquals(fromStation, savedTrip.get().getFromStationName());
        Assertions.assertEquals(reason, savedTrip.get().getReason());
    }

    @Test
    void givenAlreadySavedTrip_whenAddingTrip_thenTripExceptionisThrow() {
        //given
        String bikeSerialNumber = "1234";
        String fromStation = "PEPS";
        Reason reason = Reason.LEASE;
        history.addTrip(bikeSerialNumber, fromStation, reason);
        //when
        Executable addTrip = () ->  history.addTrip(bikeSerialNumber, fromStation, reason);
        //then
        Assertions.assertThrows(TripException.class, addTrip);
    }

    @Test
    void givenEndStation_whenEndTrip_thenEndAllRelatedTrips() {
        //given
        String bikeSerialNumber = "1234";
        String fromStation = "PEPS IN";
        String fromStation2 = "PEPS IN2";
        String toStation = "PEPS OUT";
        Reason reason = Reason.LEASE;
        history.addTrip(bikeSerialNumber, fromStation, reason);
        history.addTrip(bikeSerialNumber, fromStation2, reason);
        //when
        history.endTrip(bikeSerialNumber, toStation);
        //then
        List<Trip> endedTrips = trips.stream()
                .filter(trip -> trip.hasBikeSerialNumber(bikeSerialNumber) && trip.hasEnded())
                .toList();
        Assertions.assertEquals(2, endedTrips.size());
    }

    @Test
    void givenEndStation_whenEndTrip_thenGetComputedTripDuration() {
        //given
        String bikeSerialNumber = "1234";
        String fromStation = "PEPS IN";
        String toStation = "PEPS OUT";
        Reason reason = Reason.LEASE;
        history.addTrip(bikeSerialNumber, fromStation, reason);
        //when
        PassUsageDto passUsageDto = history.endTrip(bikeSerialNumber, toStation);
        //then
        Assertions.assertEquals(TimeUnit.MINUTES, passUsageDto.timeUnit());
        Assertions.assertEquals(0, passUsageDto.duration());
    }

    @Test
    void givenNothing_whenGetTips_thenGetConcreteTripList() {
        //given
        //when
        List<Trip> tripList = history.getTrips();
        //then
        Assertions.assertEquals(trips, tripList);
    }

    @Test
    void givenSavedTrip_whenFindTripById_thenGetTripObject() {
        //given
        String bikeSerialNumber = "1234";
        String fromStation = "PEPS IN";
        Reason reason = Reason.LEASE;
        history.addTrip(bikeSerialNumber, fromStation, reason);
        Optional<Trip> savedTrip = trips.stream().findFirst();
        //when
        Trip foundTrip = history.findTripById(savedTrip.get().getTripNumber());
        //then
        Assertions.assertEquals(savedTrip.get(), foundTrip);
    }

    @Test
    void givenNoSavedTrip_whenFindTripById_thenTripExceptionIsThrow() {
        //given
        //when
        Executable findTirp = () -> history.findTripById("1234");
        //then
        Assertions.assertThrows(TripException.class, findTirp);
    }

    @Test
    void givenSavedTrip_whenGetTripNumbers_thenSavedTripNumberInList() {
        //given
        String bikeSerialNumber = "1234";
        String fromStation = "PEPS IN";
        Reason reason = Reason.LEASE;
        history.addTrip(bikeSerialNumber, fromStation, reason);
        Optional<Trip> savedTrip = trips.stream().findFirst();
        //when
        List<String> tripNumbers = history.getTripNumbers();
        //then
        Assertions.assertTrue(tripNumbers.contains(savedTrip.get().getTripNumber()));
    }

    @Test
    void givenNoSavedTrip_whenComputeFavoriteStationName_thenGetEmptyString() {
        //given
        //when
        String favoriteStation = history.computeFavoriteStationName();
        //then
        Assertions.assertEquals("", favoriteStation);
    }

    @Test
    void givenSavedTripFromToPeps_whenComputeFavoriteStation_thenPepsIsFindAsFavorite() {
        //given
        String bikeSerialNumber = "1234";
        String fromStation = "PEPS";
        Reason reason = Reason.LEASE;
        history.addTrip(bikeSerialNumber, fromStation, reason);
        history.endTrip(bikeSerialNumber, fromStation);
        //when
        String favoriteStation = history.computeFavoriteStationName();
        //then
        Assertions.assertEquals(fromStation, favoriteStation);
    }

    @Test
    void givenEndedTrip_whenComputeTotalTripTime_thenGetZeroMinuteDuration() {
        //given
        String bikeSerialNumber = "1234";
        String fromStation = "PEPS";
        Reason reason = Reason.LEASE;
        history.addTrip(bikeSerialNumber, fromStation, reason);
        history.endTrip(bikeSerialNumber, fromStation);
        //when
        Long totalTripTime = history.computeTotalTripTime();
        //then
        Assertions.assertEquals(0, totalTripTime);
    }

    @Test
    void givenNoTrip_whenComputeTotalTripTime_thenGetZeroMinuteDuration() {
        //given
        //when
        Long totalTripTime = history.computeTotalTripTime();
        //then
        Assertions.assertEquals(0, totalTripTime);
    }

    @Test
    void givenEndedTrip_whenComputeAverageTripTime_thenGetZeroMinuteDuration() {
        //given
        String bikeSerialNumber = "1234";
        String fromStation = "PEPS";
        Reason reason = Reason.LEASE;
        history.addTrip(bikeSerialNumber, fromStation, reason);
        history.endTrip(bikeSerialNumber, fromStation);
        //when
        Long averageTripTime = history.computeTotalTripTime();
        //then
        Assertions.assertEquals(0, averageTripTime);
    }

    @Test
    void givenOneEndedLeasedTrip_whenComputeNumberOfTrips_thenFindOneTrip() {
        //given
        String bikeSerialNumber = "1234";
        String fromStation = "PEPS";
        Reason reason = Reason.LEASE;
        history.addTrip(bikeSerialNumber, fromStation, reason);
        history.endTrip(bikeSerialNumber, fromStation);
        //when
        Long numberOfTrips = history.computeNumberOfTrips();
        //then
        Assertions.assertEquals(1, numberOfTrips);
    }

    @Test
    void givenOneNotEndedLeasedTrip_whenComputeNumberOfTrips_thenFindZeroTrip() {
        //given
        String bikeSerialNumber = "1234";
        String fromStation = "PEPS";
        Reason reason = Reason.LEASE;
        history.addTrip(bikeSerialNumber, fromStation, reason);
        //when
        Long numberOfTrips = history.computeNumberOfTrips();
        //then
        Assertions.assertEquals(0, numberOfTrips);
    }

    @Test
    void givenOneEndedMaintenanceTrip_whenComputeNumberOfTrips_thenFindZeroTrip() {
        //given
        String bikeSerialNumber = "1234";
        String fromStation = "PEPS";
        Reason reason = Reason.MAINTENANCE;
        history.addTrip(bikeSerialNumber, fromStation, reason);
        //when
        Long numberOfTrips = history.computeNumberOfTrips();
        //then
        Assertions.assertEquals(0, numberOfTrips);
    }
}