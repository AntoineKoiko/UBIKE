package ca.ulaval.glo4003.sulvlo.trip.domain;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

class TripTest {
    private static final String bikeSerialNumber = "1234";
    private static final String fromStationName = "PEPS";

    private Trip createTrip(LocalDateTime start, Reason reason) {
        return new Trip(fromStationName, start, bikeSerialNumber, reason, UUID.randomUUID().toString());
    }

    @Test
    void givenToStationName_whenEndNowAtStation_thenTripEndedAtStation() {
        //given
        String toStation = "OUT";
        Trip trip = createTrip(LocalDateTime.now(), Reason.LEASE);
        //when
        trip.endNowAtStation(toStation);
        //then
        Assertions.assertEquals(toStation, trip.getToStationName().get());
    }

    @Test
    void givenToStationName_whenEndNowAtStation_thenTripEndedNow() {
        //given
        String toStation = "OUT";
        Trip trip = createTrip(LocalDateTime.now(), Reason.LEASE);
        //when
        LocalDateTime before = LocalDateTime.now();
        trip.endNowAtStation(toStation);
        LocalDateTime after = LocalDateTime.now();
        //then
        Optional<LocalDateTime> end = trip.getEnd();
        Assertions.assertTrue(end.get().isAfter(before) && end.get().isBefore(after));
    }
    
    @Test
    void givenNotEndedTrip_whenComputeTimeSeconds_thenNoTripTime() {
        //given
        Trip trip = createTrip(LocalDateTime.now(), Reason.LEASE);
        //when
        Long tripTime = trip.computeTimeSecondes();
        //then
        Assertions.assertNull(tripTime);
    }

    @Test
    void givenEndedTrip_whenComputeTimeSeconds_thenTripTimeInSeconds() {
        //given
        Trip trip = createTrip(LocalDateTime.now(), Reason.LEASE);
        trip.endNowAtStation("OUT");
        //when
        Long tripTime = trip.computeTimeSecondes();
        //then
        Assertions.assertNotNull(tripTime);
    }

    @Test
    void givenNotEndedTrip_whenComputeTimeMinutes_thenNoTripTime() {
        //given
        Trip trip = createTrip(LocalDateTime.now(), Reason.LEASE);
        //when
        Long tripTime = trip.computeTimeMinutes();
        //then
        Assertions.assertNull(tripTime);
    }

    @Test
    void givenEndedTrip_whenComputeTimeMinutes_thenTripTimeInMinutes() {
        //given
        Trip trip = createTrip(LocalDateTime.now(), Reason.LEASE);
        trip.endNowAtStation("OUT");
        //when
        Long tripTime = trip.computeTimeMinutes();
        //then
        Assertions.assertNotNull(tripTime);
    }

    @Test
    void givenNotEndedTrip_whenIsDuplicate_thenIsDuplicated() {
        //given
        Trip trip = createTrip(LocalDateTime.now(), Reason.LEASE);
        Trip trip2 = createTrip(LocalDateTime.now(), Reason.LEASE);
        //when
        boolean isDuplicated  = trip.isDuplicate(trip2);
        //then
        Assertions.assertTrue(isDuplicated);
    }

    @Test
    void givenEndedTrip_whenIsDuplicate_thenIsNotDuplicated() {
        //given
        Trip trip = createTrip(LocalDateTime.now(), Reason.LEASE);
        Trip trip2 = createTrip(LocalDateTime.now(), Reason.LEASE);
        trip2.endNowAtStation("OUT");
        //when
        boolean isDuplicated  = trip.isDuplicate(trip2);
        //then
        Assertions.assertFalse(isDuplicated);
    }

    @Test
    void givenExistingBikeSerialNumber_whenHasBikeSerialNumber_thenHasBikeSerialNumber() {
        //given
        Trip trip = createTrip(LocalDateTime.now(), Reason.LEASE);
        //when
        boolean hasBikeSerialNumber  = trip.hasBikeSerialNumber(bikeSerialNumber);
        //then
        Assertions.assertTrue(hasBikeSerialNumber);
    }

    @Test
    void givenNotExistingBikeSerialNumber_whenHasBikeSerialNumber_thenHasNotBikeSerialNumber() {
        //given
        Trip trip = createTrip(LocalDateTime.now(), Reason.LEASE);
        //when
        boolean hasBikeSerialNumber  = trip.hasBikeSerialNumber("4321");
        //then
        Assertions.assertFalse(hasBikeSerialNumber);
    }

    @Test
    void givenEndedTrip_whenHasEnded_thenHasEnded() {
        //given
        Trip trip = createTrip(LocalDateTime.now(), Reason.LEASE);
        trip.endNowAtStation("OUT");
        //when
        boolean hasEnded  = trip.hasEnded();
        //then
        Assertions.assertTrue(hasEnded);
    }

    @Test
    void givenNotEndedTrip_whenHasEnded_thenHasNotEnded() {
        //given
        Trip trip = createTrip(LocalDateTime.now(), Reason.LEASE);
        //when
        boolean hasEnded  = trip.hasEnded();
        //then
        Assertions.assertFalse(hasEnded);
    }

    @Test
    void givenLeaseTrip_whenIsLease_thenIsLease() {
        //given
        Trip trip = createTrip(LocalDateTime.now(), Reason.LEASE);
        //when
        boolean isLease  = trip.isLease();
        //then
        Assertions.assertTrue(isLease);
    }

    @Test
    void givenMaintenanceTrip_whenIsLease_thenIsNotLease() {
        //given
        Trip trip = createTrip(LocalDateTime.now(), Reason.MAINTENANCE);
        //when
        boolean isLease  = trip.isLease();
        //then
        Assertions.assertFalse(isLease);
    }

}