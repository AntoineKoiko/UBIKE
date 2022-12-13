package ca.ulaval.glo4003.sulvlo.user.service;

import ca.ulaval.glo4003.locator.domain.annotation.Autowired;
import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.sulvlo.account.domain.identification.Idul;
import ca.ulaval.glo4003.sulvlo.bike.domain.Bike;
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

        Station station = stationRepository.findByStationName(batchBikeDto.stationName())
                .orElseThrow(() -> new NotFoundException("Cannot find station"));
        List<Bike> bikes = station.removeBikeForMaintenance(batchBikeDto.bikeLocationNumbers());
        bikes.forEach(bike -> techUser.maintenanceBike(bike, batchBikeDto.stationName()));

        stationRepository.update(station);
        userRepository.update(techUser);

        return bikes.stream().map(Bike::getBikeSerialNumber).toList();
    }

    public void addBatchBikeToStation(ReturnBatchBikeDto returnBatchBikeDto, Idul idul) {
        TechUser techUser = findTechUser(idul);

        List<Bike> returnedBikes = returnBatchBikeDto.locationNumberByBikeSerialNumbers().keySet().stream()
                .map(bikeSerialNumber -> techUser.returnBike(
                        new ReturnUserBikeDto(bikeSerialNumber, returnBatchBikeDto.toStationName()))).toList();

        Station station = stationRepository.findByStationName(returnBatchBikeDto.toStationName())
                .orElseThrow(() -> new NotFoundException("Cannot find station"));

        returnedBikes.forEach(bike -> station
                .addBike(returnBatchBikeDto.locationNumberByBikeSerialNumbers().get(bike.getBikeSerialNumber()),
                        bike));

        stationRepository.update(station);
        userRepository.update(techUser);
    }

    private TechUser findTechUser(Idul idul) {
        return userRepository.findUserByTypeAndIdul(TechUser.class, idul)
                .orElseThrow(() -> new NotFoundException("You must be a tech user"));
    }
}
