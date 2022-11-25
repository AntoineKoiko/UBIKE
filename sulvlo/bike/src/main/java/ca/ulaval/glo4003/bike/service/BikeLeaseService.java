package ca.ulaval.glo4003.bike.service;

import ca.ulaval.glo4003.bike.api.request.ReturnBikesRequest;
import ca.ulaval.glo4003.bike.domain.bike.ActiveBikeRepository;
import ca.ulaval.glo4003.bike.domain.bike.Bike;
import ca.ulaval.glo4003.bike.domain.interaction.Depot;
import ca.ulaval.glo4003.bike.domain.interaction.Lease;
import ca.ulaval.glo4003.bike.domain.interaction.TechnicianLease;
import ca.ulaval.glo4003.bike.domain.station.Station;
import ca.ulaval.glo4003.bike.domain.trip.Trip;
import ca.ulaval.glo4003.bike.service.dto.LeaseDto;
import ca.ulaval.glo4003.bike.service.dto.MoveBikeDto;
import ca.ulaval.glo4003.bike.service.dto.ReturnDto;
import ca.ulaval.glo4003.locator.domain.annotation.Autowired;
import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.user.domain.Idul;
import ca.ulaval.glo4003.user.domain.User;
import ca.ulaval.glo4003.user.service.UserService;

import java.security.InvalidParameterException;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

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

	public void leaseBikeAtStation(LeaseDto leaseDto, Idul idul) {
		User user = userService.findUserByIdul(idul);
		Station fromStation = stationService.stationByName(leaseDto.stationName());
		if (fromStation.getInRepair()) {
			throw new InvalidParameterException("cannot lease: station is in repair mode");
		}
		activationService.revokeActivation(leaseDto.activationCode(), idul.getValue());
		Bike bike = fromStation.removeBike(leaseDto.locationNumber());
		bike.lease(new Lease(LocalDateTime.now(), user));
		tripService.createTrip(user, fromStation);
		stationService.updateStation(fromStation);
		activeBikeRepository.save(bike);
	}

	public List<String> moveBikeAtStation(MoveBikeDto moveBikeDto, Idul idul) {
		User user = userService.findUserByIdul(idul);
		Station fromStation = stationService.stationByName(moveBikeDto.stationName());
		List<Bike> bikes = new ArrayList<>();

		for (int i = 0; i < moveBikeDto.locationsNumber().size(); i++) {
			Bike bike = fromStation.removeBike(moveBikeDto.locationsNumber().get(i));
			bike.moveBike(new TechnicianLease(LocalDateTime.now(), user));
			bikes.add(bike);
		}
		stationService.updateStation(fromStation);
		bikes.forEach(activeBikeRepository::save);
		return bikes.stream().map(Bike::getId).toList();
	}

	public void returnBikeAtStation(ReturnBikesRequest returnBikesRequest, Idul idul) {
		User user = userService.findUserByIdul(idul);
		Station toStation = stationService.stationByName(returnBikesRequest.getStationName());

		returnBikesRequest.getBikeIdsByEmplacement()
				.forEach((emplacement, bikeId) ->
						Optional.ofNullable(activeBikeRepository.findById(bikeId))
								.ifPresentOrElse(bike -> {
											toStation.addBike(emplacement, bike);
											bike.deposit(new Depot(LocalDateTime.now(), user, toStation.isWithCharge()));
										},
										() -> {
											throw new InvalidParameterException("could not find bike id");
										}));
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
