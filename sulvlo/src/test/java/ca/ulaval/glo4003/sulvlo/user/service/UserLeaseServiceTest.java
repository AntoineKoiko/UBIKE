package ca.ulaval.glo4003.sulvlo.user.service;

import ca.ulaval.glo4003.sulvlo.account.domain.AccountException;
import ca.ulaval.glo4003.sulvlo.account.domain.AccountId;
import ca.ulaval.glo4003.sulvlo.bike.domain.exception.BikeBatteryException;
import ca.ulaval.glo4003.sulvlo.payment.domain.exception.InvalidCreditCardException;
import ca.ulaval.glo4003.sulvlo.payment.domain.exception.NoPaymentInfoFound;
import ca.ulaval.glo4003.sulvlo.station.domain.Station;
import ca.ulaval.glo4003.sulvlo.station.domain.StationRepository;
import ca.ulaval.glo4003.sulvlo.station.domain.exception.BikeLocationException;
import ca.ulaval.glo4003.sulvlo.station.domain.exception.StationModeException;
import ca.ulaval.glo4003.sulvlo.station.domain.exception.StationRackException;
import ca.ulaval.glo4003.sulvlo.trip.domain.TripException;
import ca.ulaval.glo4003.sulvlo.user.domain.LeaseUserBikeDto;
import ca.ulaval.glo4003.sulvlo.user.domain.ReturnUserBikeDto;
import ca.ulaval.glo4003.sulvlo.user.domain.User;
import ca.ulaval.glo4003.sulvlo.user.domain.UserRepository;
import ca.ulaval.glo4003.sulvlo.user.domain.exception.LeaseException;
import ca.ulaval.glo4003.sulvlo.user.service.dto.LeaseBikeDto;
import ca.ulaval.glo4003.sulvlo.user.service.dto.ReturnBikeDto;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;
import java.util.UUID;

import static ca.ulaval.glo4003.sulvlo.account.domain.AccountValidDataHelper.getAccountId;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class UserLeaseServiceTest {
	@Mock
	private UserRepository userRepository;
	@Mock
	private StationRepository stationRepository;
	@InjectMocks
	private UserLeaseService userLeaseService;
	@Mock
	private User user;
	@Mock
	private Station station;

	@Test
	void givenExistingAccountId_whenAuthorizeTravels_thenGenerateLeaseToken()
			throws LeaseException, InvalidCreditCardException {
		//given
		AccountId accountId = getAccountId();
		when(userRepository.findUserByAccountId(accountId)).thenReturn(user);
		//when
		userLeaseService.authorizeTravels(accountId);
		//then
		verify(user).generateLeaseToken();
	}

	@Test
	void givenLeaseBikeDto_whenLeaseBike_thenUserLeaseBikeAtStation()
			throws TripException, BikeLocationException, LeaseException, StationModeException, StationRackException,
			       BikeBatteryException, InvalidCreditCardException {
		//given
		AccountId accountId = getAccountId();
		LeaseBikeDto leaseBikeDto = new LeaseBikeDto(UUID.randomUUID().toString(), UUID.randomUUID().toString(), 2);
		when(userRepository.findUserByAccountId(accountId)).thenReturn(user);
		when(stationRepository.findByStationName(leaseBikeDto.fromStationName())).thenReturn(Optional.of(station));
		//when
		userLeaseService.leaseBike(accountId, leaseBikeDto);
		//then
		verify(user).leaseBike(station, new LeaseUserBikeDto(leaseBikeDto.leaseTokenNumber(),
				leaseBikeDto.fromStationName(), leaseBikeDto.bikeLocationNumber()));
	}

	@Test
	void givenReturnBikeDto_whenReturnBike_thenUserReturnBikeAtStation()
			throws BikeLocationException, NoPaymentInfoFound, StationRackException, StationModeException,
			       AccountException, InvalidCreditCardException {
		//given
		ReturnBikeDto returnBikeDto = new ReturnBikeDto(UUID.randomUUID().toString(), UUID.randomUUID().toString(), 2);
		when(userRepository.findUserByOwnedBike(returnBikeDto.bikeSerialNumber())).thenReturn(Optional.of(user));
		when(stationRepository.findByStationName(returnBikeDto.toStationName())).thenReturn(Optional.of(station));
		//when
		userLeaseService.returnBike(returnBikeDto);
		//then
		verify(user).returnBike(station, new ReturnUserBikeDto(returnBikeDto.bikeSerialNumber(),
				returnBikeDto.toStationName(), returnBikeDto.bikeLocationNumber()));
	}

	@Test
	void givenReturnBikeDto_whenReturnBike_thenUserAndStationAreUpdated()
			throws BikeLocationException, NoPaymentInfoFound, StationRackException, StationModeException,
			       AccountException, InvalidCreditCardException {
		//given
		ReturnBikeDto returnBikeDto = new ReturnBikeDto(UUID.randomUUID().toString(), UUID.randomUUID().toString(), 2);
		when(userRepository.findUserByOwnedBike(returnBikeDto.bikeSerialNumber())).thenReturn(Optional.of(user));
		when(stationRepository.findByStationName(returnBikeDto.toStationName())).thenReturn(Optional.of(station));
		//when
		userLeaseService.returnBike(returnBikeDto);
		//then
		verify(userRepository).update(user);
		verify(stationRepository).update(station);
	}

	@Test
	void givenLeaseBikeDto_whenLeaseBike_thenUserAndStationAreUpdated()
			throws TripException, BikeLocationException, LeaseException, StationModeException, StationRackException,
			       BikeBatteryException, InvalidCreditCardException {
		//given
		AccountId accountId = getAccountId();
		LeaseBikeDto leaseBikeDto = new LeaseBikeDto(UUID.randomUUID().toString(), UUID.randomUUID().toString(), 2);
		when(userRepository.findUserByAccountId(accountId)).thenReturn(user);
		when(stationRepository.findByStationName(leaseBikeDto.fromStationName())).thenReturn(Optional.of(station));
		//when
		userLeaseService.leaseBike(accountId, leaseBikeDto);
		//then
		verify(userRepository).update(user);
		verify(stationRepository).update(station);
	}

	@Test
	void givenExistingAccountId_whenAuthorizeTravels_thenUserIsUpdated()
			throws LeaseException, InvalidCreditCardException {
		//given
		AccountId accountId = getAccountId();
		when(userRepository.findUserByAccountId(accountId)).thenReturn(user);
		//when
		userLeaseService.authorizeTravels(accountId);
		//then
		verify(userRepository).update(user);
	}
}