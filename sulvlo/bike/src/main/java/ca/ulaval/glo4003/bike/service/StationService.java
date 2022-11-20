package ca.ulaval.glo4003.bike.service;

import ca.ulaval.glo4003.bike.domain.station.Station;
import ca.ulaval.glo4003.bike.domain.station.StationRepository;
import ca.ulaval.glo4003.locator.domain.annotation.Autowired;
import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.user.domain.Idul;
import ca.ulaval.glo4003.user.domain.User;
import ca.ulaval.glo4003.user.service.UserService;

import java.util.List;
import java.util.Optional;

@Component(uniqueName = "stationService")
public class StationService {
	private final StationRepository stationRepository;

	private final UserService userService;

	public StationService(@Autowired(uniqueName = "stationRepository") StationRepository stationRepository,
	                      @Autowired(uniqueName = "userService") UserService userService) {
		this.stationRepository = stationRepository;
		this.userService = userService;
	}

	public List<Station> getAllStations() {
		return stationRepository.fetchAllStation();
	}

	public void updateStation(Station station) {
		stationRepository.update(station);
	}

	public void setStationRepairMode(String stationName, User technician) {
		Station station = stationByName(stationName);

		station.setInRepairMode(technician);
	}

	public Station stationByName(String stationName) {
		return Optional.ofNullable(stationRepository.findStationByName(stationName))
				.orElseThrow(
						() -> new RuntimeException(String.format("Could find station for %s",
								stationName)));
	}

	public void setStationInService(String stationName, Idul technicianIDul) {
		Station station = stationByName(stationName);
		User technician = userService.findUserByIdul(technicianIDul);

		station.setInService(technician);
	}
}
