package ca.ulaval.glo4003.sulvlo.user.service;

import ca.ulaval.glo4003.locator.domain.annotation.Autowired;
import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.sulvlo.station.domain.Station;
import ca.ulaval.glo4003.sulvlo.station.domain.StationRepository;
import ca.ulaval.glo4003.sulvlo.user.domain.TechUser;
import ca.ulaval.glo4003.sulvlo.user.domain.UserRepository;
import ca.ulaval.glo4003.sulvlo.user.service.dto.NeedRepairDto;
import jakarta.ws.rs.NotFoundException;

@Component(uniqueName = "maintenanceService")
public class MaintenanceService {
    private final UserRepository userRepository;
    private final StationRepository stationRepository;

    public MaintenanceService(@Autowired(uniqueName = "userRepository") UserRepository userRepository,
                              @Autowired(uniqueName = "stationRepository") StationRepository stationRepository) {
        this.userRepository = userRepository;
        this.stationRepository = stationRepository;
    }

    public void markNeedForRepair(NeedRepairDto needRepairDto) {
        Station station = stationRepository.findByStationName(needRepairDto.stationName())
                .orElseThrow(() -> new NotFoundException("Invalid station name"));
        station.setInRepairMode();
        userRepository.findUserByType(TechUser.class)
                .forEach(techUser -> techUser.notifyMaintenance(needRepairDto.stationName()));
        stationRepository.update(station);
    }
}
