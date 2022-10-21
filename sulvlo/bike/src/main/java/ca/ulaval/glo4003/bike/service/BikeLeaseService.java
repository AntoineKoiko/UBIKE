package ca.ulaval.glo4003.bike.service;

import ca.ulaval.glo4003.bike.domain.bike.ActiveBikeRepository;
import ca.ulaval.glo4003.bike.domain.bike.Bike;
import ca.ulaval.glo4003.bike.domain.interaction.Depot;
import ca.ulaval.glo4003.bike.domain.interaction.Lease;
import ca.ulaval.glo4003.bike.domain.station.Station;
import ca.ulaval.glo4003.bike.domain.trip.Trip;
import ca.ulaval.glo4003.bike.service.dto.LeaseDto;
import ca.ulaval.glo4003.bike.service.dto.ReturnDto;
import ca.ulaval.glo4003.locator.domain.annotation.Autowired;
import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.user.domain.Idul;
import ca.ulaval.glo4003.user.domain.User;
import ca.ulaval.glo4003.user.service.UserService;

import java.security.InvalidParameterException;
import java.time.LocalDateTime;

@Component(uniqueName = "bikeLeaseService")
public class BikeLeaseService {
	private final ActiveBikeRepository activeBikeRepository;
	private final UserService userService;
	private final StationService stationService;
	private final TripService tripService;

	private final PassService passService;

	private final ActivationService activationService;

	public BikeLeaseService(@Autowired(uniqueName = "activeBikeRepository") ActiveBikeRepository activeBikeRepository,
	                        @Autowired(uniqueName = "userService") UserService userService,
	                        @Autowired(uniqueName = "stationService") StationService stationService,
	                        @Autowired(uniqueName = "tripService") TripService tripService,
	                        @Autowired(uniqueName = "passService") PassService passService,
	                        @Autowired(uniqueName = "activationService") ActivationService activationService) {
		this.activeBikeRepository = activeBikeRepository;
		this.userService = userService;
		this.stationService = stationService;
		this.tripService = tripService;
		this.passService = passService;
		this.activationService = activationService;
	}

	public String leaseBikeAtStation(LeaseDto leaseDto, Idul idul) {
		User user = userService.findUserByIdul(idul);
		Station fromStation = stationService.stationByName(leaseDto.stationName());
		if (!activationService.validateActivation(leaseDto.activationCode(), idul.getValue())) {
			throw new InvalidParameterException("Activation code is not valid");
		}
		Bike bike = fromStation.removeBike(leaseDto.locationNumber());
		bike.lease(new Lease(LocalDateTime.now(), user));
		tripService.createTrip(user, fromStation);
		stationService.updateStation(fromStation);
		activeBikeRepository.save(bike);
		return bike.generateUnlockCode();
	}

	public void returnBikeAtStation(ReturnDto returnDto, Idul idul) {
		User user = userService.findUserByIdul(idul);
		Station toStation = stationService.stationByName(returnDto.stationName());
		Bike returningBike = activeBikeRepository.findActiveBikeForUser(user);
		toStation.addBike(returnDto.locationNumber(), returningBike);
		returningBike.deposit(new Depot(LocalDateTime.now(), user, toStation.isWithCharge()));
		Trip trip = tripService.findTrip(user);
		tripService.updateTrip(user, toStation);
		passService.usePass(trip);
		stationService.updateStation(toStation);
		activeBikeRepository.remove(returningBike);
	}
}
