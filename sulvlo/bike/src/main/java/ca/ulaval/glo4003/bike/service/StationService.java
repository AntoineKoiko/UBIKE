package ca.ulaval.glo4003.bike.service;

import ca.ulaval.glo4003.bike.domain.station.Station;
import ca.ulaval.glo4003.bike.domain.station.StationRepository;
import ca.ulaval.glo4003.locator.domain.annotation.Autowired;
import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.user.domain.Idul;
import ca.ulaval.glo4003.user.domain.User;
import ca.ulaval.glo4003.user.service.UserService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;
import java.util.Optional;

@Component(uniqueName = "stationService")
public class StationService {
	private static final Logger LOGGER = LoggerFactory.getLogger(StationService.class);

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

	public void setStationRepairMode(String stationName, Idul technicianIDul) {
		Station station = stationByName(stationName);

		station.setInRepairMode(userService.findUserByIdul(technicianIDul));
		//TODO send email to techs (plus clean svp)
		userService.findAllTechnicien()
				.forEach(tech -> LOGGER.info(String.format("EMAIL: for %s msg: station %s, out of service",
						tech.identification().getContactInfo().getEmail().toString(), stationName)));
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
