package ca.ulaval.glo4003.sulvlo.user.service;

import ca.ulaval.glo4003.locator.domain.annotation.Autowired;
import ca.ulaval.glo4003.locator.domain.annotation.Component;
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
import jakarta.ws.rs.NotFoundException;

@Component(uniqueName = "userLeaseService")
public class UserLeaseService {
	private final UserRepository userRepository;
	private final StationRepository stationRepository;

	public UserLeaseService(@Autowired(uniqueName = "userRepository") UserRepository userRepository,
	                        @Autowired(uniqueName = "stationRepository") StationRepository stationRepository) {
		this.userRepository = userRepository;
		this.stationRepository = stationRepository;
	}

	public void authorizeTravels(AccountId accountId) throws LeaseException, InvalidCreditCardException {
		User user = userRepository.findUserByAccountId(accountId);
		user.generateLeaseToken();
		userRepository.update(user);
	}

	public String leaseBike(AccountId accountId, LeaseBikeDto leaseBikeDto)
			throws TripException, BikeLocationException, LeaseException, StationModeException, StationRackException,
			       BikeBatteryException, InvalidCreditCardException {

		Station station = stationRepository.findByStationName(leaseBikeDto.fromStationName())
				.orElseThrow(() -> new NotFoundException("Invalid station name"));
		User user = userRepository.findUserByAccountId(accountId);

		String bikeSerialNumber = user.leaseBike(station, new LeaseUserBikeDto(leaseBikeDto.leaseTokenNumber(),
				leaseBikeDto.fromStationName(), leaseBikeDto.bikeLocationNumber()));

		stationRepository.update(station);
		userRepository.update(user);
		return bikeSerialNumber;
	}

	public void returnBike(ReturnBikeDto returnBikeDto)
			throws BikeLocationException, NoPaymentInfoFound, StationRackException, StationModeException,
			       AccountException, InvalidCreditCardException {

		User user = userRepository.findUserByOwnedBike(returnBikeDto.bikeSerialNumber())
				.orElseThrow(() -> new NotFoundException("This bike cannot be found in lease"));
		Station station = stationRepository.findByStationName(returnBikeDto.toStationName())
				.orElseThrow(() -> new NotFoundException("Invalid station name"));

		user.returnBike(station, new ReturnUserBikeDto(returnBikeDto.bikeSerialNumber(),
				returnBikeDto.toStationName(), returnBikeDto.bikeLocationNumber()));

		stationRepository.update(station);
		userRepository.update(user);
	}
}
