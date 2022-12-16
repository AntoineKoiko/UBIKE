package ca.ulaval.glo4003.sulvlo.user.service;

import ca.ulaval.glo4003.locator.domain.annotation.Autowired;
import ca.ulaval.glo4003.locator.domain.annotation.Component;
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
import jakarta.ws.rs.NotFoundException;

import java.util.List;
import java.util.Map;

@Component(uniqueName = "techMaintenanceService")
public class TechMaintenanceService {
	private final UserRepository userRepository;
	private final StationRepository stationRepository;

	public TechMaintenanceService(@Autowired(uniqueName = "userRepository") UserRepository userRepository,
	                              @Autowired(uniqueName = "stationRepository") StationRepository stationRepository) {
		this.userRepository = userRepository;
		this.stationRepository = stationRepository;
	}

	public List<String> removeBatchBikeFromStation(MoveBatchBikeDto batchBikeDto, AccountId accountId)
			throws TripException, BikeLocationException, StationRackException, BikeBatteryException,
			       InvalidCreditCardException {
		TechUser techUser = findTechUser(accountId);
		Station station = finStation(batchBikeDto.stationName());

		List<String> bikeSerialNumbers =
				techUser.maintenanceBike(station, batchBikeDto.stationName(), batchBikeDto.bikeLocationNumbers());

		stationRepository.update(station);
		userRepository.update(techUser);

		return bikeSerialNumbers;
	}

	private TechUser findTechUser(AccountId accountId) throws InvalidCreditCardException {
		return userRepository.findUserByTypeAndAccountId(TechUser.class, accountId)
				.orElseThrow(() -> new NotFoundException("You must be a tech user"));
	}

	private Station finStation(String returnBatchBikeDto) {
		return stationRepository.findByStationName(returnBatchBikeDto)
				.orElseThrow(() -> new NotFoundException("Cannot find station"));
	}

	public void addBatchBikeToStation(ReturnBatchBikeDto returnBatchBikeDto, AccountId accountId)
			throws BikeLocationException, NoPaymentInfoFound, StationRackException, StationModeException,
			       InvalidCreditCardException {
		TechUser techUser = findTechUser(accountId);
		Station station = finStation(returnBatchBikeDto.toStationName());

		for (Map.Entry<String, Integer> entry : returnBatchBikeDto.locationNumberByBikeSerialNumbers().entrySet()) {
			techUser.returnBike(station,
					new ReturnUserBikeDto(entry.getKey(), returnBatchBikeDto.toStationName(), entry.getValue()));
		}

		stationRepository.update(station);
		userRepository.update(techUser);
	}
}
