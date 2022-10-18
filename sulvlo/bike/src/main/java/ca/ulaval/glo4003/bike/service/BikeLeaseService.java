package ca.ulaval.glo4003.bike.service;

import ca.ulaval.glo4003.bike.domain.bike.ActiveBikeRepository;
import ca.ulaval.glo4003.bike.domain.bike.Bike;
import ca.ulaval.glo4003.bike.domain.bike.interaction.Lease;
import ca.ulaval.glo4003.bike.domain.station.Station;
import ca.ulaval.glo4003.bike.service.dto.LeaseDto;
import ca.ulaval.glo4003.locator.domain.annotation.Autowired;
import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.user.domain.Idul;
import ca.ulaval.glo4003.user.domain.User;
import ca.ulaval.glo4003.user.service.UserService;

import java.time.LocalDateTime;

@Component(uniqueName = "bikeLeaseService")
public class BikeLeaseService {
	private final ActiveBikeRepository activeBikeRepository;
	private final UserService userService;
	private final StationService stationService;

	public BikeLeaseService(@Autowired(uniqueName = "activeBikeRepository") ActiveBikeRepository activeBikeRepository,
	                        @Autowired(uniqueName = "userService") UserService userService,
	                        @Autowired(uniqueName = "stationService") StationService stationService) {
		this.activeBikeRepository = activeBikeRepository;
		this.userService = userService;
		this.stationService = stationService;
	}

	public String leaseBikeAtStation(LeaseDto leaseDto, Idul idul) {
		User user = userService.findUserByIdul(idul);
		Station station = stationService.stationByName(leaseDto.stationName());
		Bike bike = station.removeBike(leaseDto.locationNumber());
		bike.lease(new Lease(LocalDateTime.now(), user));
		stationService.updateStation(station);
		activeBikeRepository.save(bike);
		return bike.generateUnlockCode();
	}
}
