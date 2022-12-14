package ca.ulaval.glo4003.sulvlo.user.service;

import ca.ulaval.glo4003.locator.domain.annotation.Autowired;
import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.sulvlo.account.domain.identification.Idul;
import ca.ulaval.glo4003.sulvlo.station.domain.Station;
import ca.ulaval.glo4003.sulvlo.station.domain.StationRepository;
import ca.ulaval.glo4003.sulvlo.user.domain.ReturnUserBikeDto;
import ca.ulaval.glo4003.sulvlo.user.domain.TechUser;
import ca.ulaval.glo4003.sulvlo.user.domain.UserRepository;
import ca.ulaval.glo4003.sulvlo.user.service.dto.MoveBatchBikeDto;
import ca.ulaval.glo4003.sulvlo.user.service.dto.ReturnBatchBikeDto;
import jakarta.ws.rs.NotFoundException;

import java.util.List;

@Component(uniqueName = "techMaintenanceService")
public class TechMaintenanceService {
    private final UserRepository userRepository;
    private final StationRepository stationRepository;

    public TechMaintenanceService(@Autowired(uniqueName = "userRepository") UserRepository userRepository,
                                  @Autowired(uniqueName = "stationRepository") StationRepository stationRepository) {
        this.userRepository = userRepository;
        this.stationRepository = stationRepository;
    }

    public List<String> removeBatchBikeFromStation(MoveBatchBikeDto batchBikeDto, Idul idul) {
        TechUser techUser = findTechUser(idul);
        Station station = finStation(batchBikeDto.stationName());

        List<String> bikeSerialNumbers =
                techUser.maintenanceBike(station, station.getName(), batchBikeDto.bikeLocationNumbers());

        stationRepository.update(station);
        userRepository.update(techUser);

        return bikeSerialNumbers;
    }

    public void addBatchBikeToStation(ReturnBatchBikeDto returnBatchBikeDto, Idul idul) {
        TechUser techUser = findTechUser(idul);
        Station station = finStation(returnBatchBikeDto.toStationName());

        returnBatchBikeDto.locationNumberByBikeSerialNumbers().entrySet()
                .forEach(entry -> techUser.returnBike(station,
                        new ReturnUserBikeDto(entry.getKey(), station.getName(), entry.getValue())));

        stationRepository.update(station);
        userRepository.update(techUser);
    }

    private Station finStation(String returnBatchBikeDto) {
        return stationRepository.findByStationName(returnBatchBikeDto)
                .orElseThrow(() -> new NotFoundException("Cannot find station"));
    }

    private TechUser findTechUser(Idul idul) {
        return userRepository.findUserByTypeAndIdul(TechUser.class, idul)
                .orElseThrow(() -> new NotFoundException("You must be a tech user"));
    }
}
