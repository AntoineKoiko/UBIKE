package ca.ulaval.glo4003.sulvlo.user.service;

import ca.ulaval.glo4003.sulvlo.account.domain.AccountId;
import ca.ulaval.glo4003.sulvlo.station.domain.Station;
import ca.ulaval.glo4003.sulvlo.station.domain.StationRepository;
import ca.ulaval.glo4003.sulvlo.user.domain.LeaseUserBikeDto;
import ca.ulaval.glo4003.sulvlo.user.domain.ReturnUserBikeDto;
import ca.ulaval.glo4003.sulvlo.user.domain.User;
import ca.ulaval.glo4003.sulvlo.user.domain.UserRepository;
import ca.ulaval.glo4003.sulvlo.user.service.dto.LeaseBikeDto;
import ca.ulaval.glo4003.sulvlo.user.service.dto.ReturnBikeDto;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;
import java.util.UUID;

import static ca.ulaval.glo4003.sulvlo.account.domain.AccountValidDataHelper.ACCOUNT_ID;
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
	void givenExistingAccountId_whenAuthorizeTravels_thenGenerateLeaseToken() {
		//given
		AccountId accountId = ACCOUNT_ID;
		when(userRepository.findUserByAccountId(accountId)).thenReturn(user);
		//when
		userLeaseService.authorizeTravels(accountId);
		//then
		verify(user).generateLeaseToken();
	}

	@Test
	void givenLeaseBikeDto_whenLeaseBike_thenUserLeaseBikeAtStation() {
		//given
		AccountId accountId = ACCOUNT_ID;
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
	void givenReturnBikeDto_whenReturnBike_thenUserReturnBikeAtStation() {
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
	void givenReturnBikeDto_whenReturnBike_thenUserAndStationAreUpdated() {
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
	void givenLeaseBikeDto_whenLeaseBike_thenUserAndStationAreUpdated() {
		//given
		AccountId accountId = ACCOUNT_ID;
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
	void givenExistingAccountId_whenAuthorizeTravels_thenUserIsUpdated() {
		//given
		AccountId accountId = ACCOUNT_ID;
		when(userRepository.findUserByAccountId(accountId)).thenReturn(user);
		//when
		userLeaseService.authorizeTravels(accountId);
		//then
		verify(userRepository).update(user);
	}
}