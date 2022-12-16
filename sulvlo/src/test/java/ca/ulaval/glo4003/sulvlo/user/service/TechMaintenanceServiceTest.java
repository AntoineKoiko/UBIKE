package ca.ulaval.glo4003.sulvlo.user.service;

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
import ca.ulaval.glo4003.sulvlo.user.domain.ReturnUserBikeDto;
import ca.ulaval.glo4003.sulvlo.user.domain.TechUser;
import ca.ulaval.glo4003.sulvlo.user.domain.UserRepository;
import ca.ulaval.glo4003.sulvlo.user.service.dto.MoveBatchBikeDto;
import ca.ulaval.glo4003.sulvlo.user.service.dto.ReturnBatchBikeDto;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.*;

import static ca.ulaval.glo4003.sulvlo.account.domain.AccountValidDataHelper.getAccountId;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class TechMaintenanceServiceTest {
	@Mock
	private UserRepository userRepository;
	@Mock
	private StationRepository stationRepository;
	@InjectMocks
	private TechMaintenanceService techMaintenanceService;
	@Mock
	private TechUser techUser;
	@Mock
	private Station station;

	@Test
	void givenReturnBatchBikeDtoAndAccountId_whenAddBatchBikeToStation_thenStationAndUserAreUpdated()
			throws BikeLocationException, NoPaymentInfoFound, StationRackException, StationModeException,
			       InvalidCreditCardException {
		//given
		AccountId accountId = getAccountId();
		ReturnBatchBikeDto returnBatchBikeDto = new ReturnBatchBikeDto(new HashMap<>(), UUID.randomUUID().toString());
		when(userRepository.findUserByTypeAndAccountId(TechUser.class, accountId)).thenReturn(Optional.of(techUser));
		when(stationRepository.findByStationName(returnBatchBikeDto.toStationName())).thenReturn(Optional.of(station));
		//when
		techMaintenanceService.addBatchBikeToStation(returnBatchBikeDto, accountId);
		//then
		verify(userRepository).update(techUser);
		verify(stationRepository).update(station);
	}

	@Test
	void givenMoveBatchBikeDtoAndAccountId_whenRemoveBatchBikeFromStation_thenStationAndUserAreUpdated()
			throws TripException, BikeLocationException, StationRackException, BikeBatteryException,
			       InvalidCreditCardException {
		//given
		AccountId accountId = getAccountId();
		MoveBatchBikeDto moveBatchBikeDto = new MoveBatchBikeDto(new ArrayList<>(), UUID.randomUUID().toString());
		when(userRepository.findUserByTypeAndAccountId(TechUser.class, accountId)).thenReturn(Optional.of(techUser));
		when(stationRepository.findByStationName(moveBatchBikeDto.stationName())).thenReturn(Optional.of(station));
		//when
		techMaintenanceService.removeBatchBikeFromStation(moveBatchBikeDto, accountId);
		//then
		verify(userRepository).update(techUser);
		verify(stationRepository).update(station);
	}

	@Test
	void givenMoveBatchBikeDtoAndAccountId_whenRemoveBatchBikeFromStation_thenMaintenanceBikeForUser()
			throws TripException, BikeLocationException, StationRackException, BikeBatteryException,
			       InvalidCreditCardException {
		//given
		AccountId accountId = getAccountId();
		List<Integer> bikeLocationNumbers = new ArrayList<>();
		MoveBatchBikeDto moveBatchBikeDto = new MoveBatchBikeDto(bikeLocationNumbers, UUID.randomUUID().toString());
		when(userRepository.findUserByTypeAndAccountId(TechUser.class, accountId)).thenReturn(Optional.of(techUser));
		when(stationRepository.findByStationName(moveBatchBikeDto.stationName())).thenReturn(Optional.of(station));
		//when
		techMaintenanceService.removeBatchBikeFromStation(moveBatchBikeDto, accountId);
		//then
		verify(techUser).maintenanceBike(station, moveBatchBikeDto.stationName(), bikeLocationNumbers);
	}

	@Test
	void givenReturnBatchBikeDtoAndAccountId_whenAddBatchBikeToStation_thenForEachLocationNumberByBikeSerialNumbersBikeIsTaken()
			throws BikeLocationException, NoPaymentInfoFound, StationRackException, StationModeException,
			       InvalidCreditCardException {
		//given
		AccountId accountId = getAccountId();
		Map<String, Integer> locationNumberByBikeSerialNumbers = Collections.singletonMap("bikeId", 1);
		ReturnBatchBikeDto returnBatchBikeDto =
				new ReturnBatchBikeDto(locationNumberByBikeSerialNumbers, UUID.randomUUID().toString());
		when(userRepository.findUserByTypeAndAccountId(TechUser.class, accountId)).thenReturn(Optional.of(techUser));
		when(stationRepository.findByStationName(returnBatchBikeDto.toStationName())).thenReturn(Optional.of(station));
		//when
		techMaintenanceService.addBatchBikeToStation(returnBatchBikeDto, accountId);
		//then
		for (Map.Entry<String, Integer> entry : locationNumberByBikeSerialNumbers.entrySet()) {
			verify(techUser).returnBike(station,
					new ReturnUserBikeDto(entry.getKey(), returnBatchBikeDto.toStationName(),
							entry.getValue()));
		}
	}
}