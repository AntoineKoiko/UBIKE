package ca.ulaval.glo4003.bike.service;

import ca.ulaval.glo4003.bike.domain.station.Station;
import ca.ulaval.glo4003.bike.domain.trip.Trip;
import ca.ulaval.glo4003.bike.domain.trip.TripRepository;
import ca.ulaval.glo4003.bike.service.TripService;
import ca.ulaval.glo4003.user.domain.Identification;
import ca.ulaval.glo4003.user.domain.Idul;
import ca.ulaval.glo4003.user.domain.LoginInfo;
import ca.ulaval.glo4003.user.domain.User;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
class TripServiceTest {
    @Mock
    private TripRepository tripRepository;

    @InjectMocks
    private TripService tripService;

    /*
    @Test
    void givenRequest_whhenCreateTrip_thenTripSaved() {
        //given
        User user = mockUser();
        Station station = Mockito.mock(Station.class);
        Trip trip = new Trip(LocalDateTime.now(), user, station);
        //when
        tripService.createTrip(user, station);
        //then
        Mockito.verify(tripRepository, Mockito.times(1)).save(trip);
    }*/

    @Test
    void givenAnyUserIdul_wehnFetchAllUserTrips_tehnGetUserTrips() {
        //given
        User user = mockUser();
        //when
        tripService.fetchAllUserTrips(user.identification().getIDUL());
        //then
        Mockito.verify(tripRepository, Mockito.times(1)).getUserTrips(user.identification().getIDUL());
    }

    private User mockUser() {
        Identification identification = Mockito.mock(Identification.class);
        Mockito.when(identification.getIDUL()).thenReturn(new Idul("SEBEV"));
        return new User(Mockito.mock(LoginInfo.class), identification);
    }

}