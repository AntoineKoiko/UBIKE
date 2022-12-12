package ca.ulaval.glo4003.sulvlo.user.service;

import ca.ulaval.glo4003.sulvlo.account.domain.identification.Idul;
import ca.ulaval.glo4003.sulvlo.bike.domain.Bike;
import ca.ulaval.glo4003.sulvlo.station.domain.Station;
import ca.ulaval.glo4003.sulvlo.station.domain.StationRepository;
import ca.ulaval.glo4003.sulvlo.user.domain.LeaseUserBikeDto;
import ca.ulaval.glo4003.sulvlo.user.domain.ReturnUserBikeDto;
import ca.ulaval.glo4003.sulvlo.user.domain.User;
import ca.ulaval.glo4003.sulvlo.user.domain.UserRepository;
import ca.ulaval.glo4003.sulvlo.user.service.dto.LeaseBikeDto;
import ca.ulaval.glo4003.sulvlo.user.service.dto.ReturnBikeDto;
import jakarta.ws.rs.NotFoundException;

public class UserLeaseService {
    private final UserRepository userRepository;
    private final StationRepository stationRepository;

    public UserLeaseService(UserRepository userRepository, StationRepository stationRepository) {
        this.userRepository = userRepository;
        this.stationRepository = stationRepository;
    }

    public void generateLeaseToken(Idul idul) {
        User user = userRepository.findUserByIdul(idul);
        user.generateLeaseToken();
        userRepository.update(user);
    }

    public void leaseBike(Idul idul, LeaseBikeDto leaseBikeDto) {
        Station station = stationRepository.findByStationName(leaseBikeDto.fromStationName())
                .orElseThrow(() -> new NotFoundException("Invalid station name"));
        Bike bike = station.removeBikeForLease(leaseBikeDto.bikeLocationNumber());

        User user = userRepository.findUserByIdul(idul);
        user.leaseBike(bike, new LeaseUserBikeDto(leaseBikeDto.leaseTokenNumber(), leaseBikeDto.fromStationName()));

        stationRepository.update(station);
        userRepository.update(user);
    }

    public void returnBike(ReturnBikeDto returnBikeDto) {
        User user = userRepository.findUserByOwnedBike(returnBikeDto.bikeSerialNumber())
                .orElseThrow(() -> new NotFoundException("This bike cannot be found in lease"));
        Bike bike = user.returnBike(new ReturnUserBikeDto(returnBikeDto.bikeSerialNumber(), returnBikeDto.toStationName()));

        Station station = stationRepository.findByStationName(returnBikeDto.toStationName())
                .orElseThrow(() -> new NotFoundException("Invalid station name"));
        station.addBike(returnBikeDto.bikeLocationNumber(), bike);

        stationRepository.update(station);
        userRepository.update(user);
    }
}
