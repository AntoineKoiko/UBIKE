package ca.ulaval.glo4003.station.service;

import ca.ulaval.glo4003.bike.service.BikeLeaseService;
import ca.ulaval.glo4003.locator.domain.annotation.Autowired;
import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.station.domain.StationRepository;
import ca.ulaval.glo4003.station.service.dto.LeaseDto;
import ca.ulaval.glo4003.user.domain.Idul;
import ca.ulaval.glo4003.user.domain.User;
import ca.ulaval.glo4003.user.service.UserService;

import java.util.Optional;

@Component(uniqueName = "stationLeaseService")
public class StationLeaseService {
	private final StationRepository stationRepository;
	private final UserService userService;
	private final BikeLeaseService bikeLeaseService;

	public StationLeaseService(@Autowired(uniqueName = "stationRepository") StationRepository stationRepository,
	                           @Autowired(uniqueName = "userService") UserService userService,
	                           @Autowired(uniqueName = "bikeLeaseService") BikeLeaseService bikeLeaseService) {
		this.stationRepository = stationRepository;
		this.userService = userService;
		this.bikeLeaseService = bikeLeaseService;
	}

	public String leaseAt(LeaseDto leaseDto, Idul userIdul) {
		User user = userService.findUserByIdul(userIdul);
		return Optional.ofNullable(stationRepository.findStationByName(leaseDto.stationName()))
				.map(station -> station.leaseBike(leaseDto.locationNumber(), user))
				.map(bike -> bikeLeaseService.generateUnlockCode(bike, user))
				.orElseThrow(
						() -> new RuntimeException(String.format("Could not lease bike at station %s",
								leaseDto.stationName())));
	}
}
