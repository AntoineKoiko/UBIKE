package ca.ulaval.glo4003.sulvlo.user.service;

import ca.ulaval.glo4003.locator.domain.annotation.Autowired;
import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.sulvlo.account.domain.identification.Idul;
import ca.ulaval.glo4003.sulvlo.station.domain.Station;
import ca.ulaval.glo4003.sulvlo.station.domain.StationRepository;
import ca.ulaval.glo4003.sulvlo.user.domain.LeaseUserBikeDto;
import ca.ulaval.glo4003.sulvlo.user.domain.ReturnUserBikeDto;
import ca.ulaval.glo4003.sulvlo.user.domain.User;
import ca.ulaval.glo4003.sulvlo.user.domain.UserRepository;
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

    public void authorizeTravels(Idul idul) {
        User user = userRepository.findUserByIdul(idul);
        user.generateLeaseToken();
        userRepository.update(user);
    }

    public String leaseBike(Idul idul, LeaseBikeDto leaseBikeDto) {

        Station station = stationRepository.findByStationName(leaseBikeDto.fromStationName())
                .orElseThrow(() -> new NotFoundException("Invalid station name"));
        User user = userRepository.findUserByIdul(idul);

        String bikeSerialNumber = user.leaseBike(station, new LeaseUserBikeDto(leaseBikeDto.leaseTokenNumber(),
                station.getName(), leaseBikeDto.bikeLocationNumber()));

        stationRepository.update(station);
        userRepository.update(user);
        return bikeSerialNumber;
    }

    public void returnBike(ReturnBikeDto returnBikeDto) {

        User user = userRepository.findUserByOwnedBike(returnBikeDto.bikeSerialNumber())
                .orElseThrow(() -> new NotFoundException("This bike cannot be found in lease"));
        Station station = stationRepository.findByStationName(returnBikeDto.toStationName())
                .orElseThrow(() -> new NotFoundException("Invalid station name"));

        user.returnBike(station, new ReturnUserBikeDto(returnBikeDto.bikeSerialNumber(),
                station.getName(), returnBikeDto.bikeLocationNumber()));

        stationRepository.update(station);
        userRepository.update(user);
    }
}
