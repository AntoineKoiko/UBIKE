package ca.ulaval.glo4003.sulvlo.user.infra.memory;

import ca.ulaval.glo4003.locator.domain.annotation.Autowired;
import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.sulvlo.account.domain.identification.Idul;
import ca.ulaval.glo4003.sulvlo.account.infra.IdentificationDao;
import ca.ulaval.glo4003.sulvlo.account.infra.IdentificationInfraDto;
import ca.ulaval.glo4003.sulvlo.auth.domain.Token;
import ca.ulaval.glo4003.sulvlo.bike.domain.Bike;
import ca.ulaval.glo4003.sulvlo.bike.domain.BikeRepository;
import ca.ulaval.glo4003.sulvlo.pass.domain.PassWalletRepository;
import ca.ulaval.glo4003.sulvlo.trip.domain.HistoryRepository;
import ca.ulaval.glo4003.sulvlo.user.domain.User;
import ca.ulaval.glo4003.sulvlo.user.domain.UserRepository;
import ca.ulaval.glo4003.sulvlo.user.infra.UserDtoDao;
import ca.ulaval.glo4003.sulvlo.user.infra.UserInfraDto;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Component(uniqueName = "userRepository")
public class UserRepositoryImpl implements UserRepository {
    private final HistoryRepository historyRepository;
    private final PassWalletRepository passWalletRepository;
    private final BikeRepository bikeRepository;
    private final IdentificationDao identificationDao;
    private final UserMemoryFactory userMemoryFactory;
    private final UserDtoDao userDtoDao;

    public UserRepositoryImpl(@Autowired(uniqueName = "historyRepository") HistoryRepository historyRepository,
                              @Autowired(uniqueName = "passWalletRepository") PassWalletRepository passWalletRepository,
                              @Autowired(uniqueName = "bikeRepository") BikeRepository bikeRepository,
                              @Autowired(uniqueName = "identificationDao") IdentificationDao identificationDao,
                              @Autowired(uniqueName = "userMemoryFactory") UserMemoryFactory userMemoryFactory,
                              @Autowired(uniqueName = "userDtoDao") UserDtoDao userDtoDao) {
        this.historyRepository = historyRepository;
        this.passWalletRepository = passWalletRepository;
        this.bikeRepository = bikeRepository;
        this.identificationDao = identificationDao;
        this.userMemoryFactory = userMemoryFactory;
        this.userDtoDao = userDtoDao;
    }


    @Override
    public User findUserByIdul(Idul idul) {
        Optional<UserInfraDto> userInfraDto = userDtoDao.findByIdul(idul);
        return userMemoryFactory.createUser(identificationDao.findByIdul(idul).role(), idul, getBikes(userInfraDto),
                historyRepository.findByIdul(idul), getToken(userInfraDto),
                passWalletRepository.findByIdul(idul));
    }


    @Override
    public void update(User user) {
        userDtoDao.update(new UserInfraDto(user.getIdul(), user.getActiveBikeSerialNumbers(), user.getLeaseToken()));

        historyRepository.update(user.getHistory(), user.getIdul());

        passWalletRepository.update(user.getPassWallet());
    }

    @Override
    public Optional<User> findUserByOwnedBike(String bikeSerialNumber) {
        return userDtoDao.findByBikeSerialNumber(bikeSerialNumber)
                .map(UserInfraDto::idul)
                .map(this::findUserByIdul);
    }

    @Override
    public <E extends User> List<E> findUserByType(Class<E> clazz) {
        return identificationDao.findAll().stream().map(IdentificationInfraDto::idul)
                .map(this::findUserByIdul).filter(clazz::isInstance).map(clazz::cast).collect(Collectors.toList());
    }

    @Override
    public <E extends User> Optional<E> findUserByTypeAndIdul(Class<E> clazz, Idul idul) {
        return findUserByType(clazz).stream().filter(user -> user.getIdul().equals(idul)).findFirst();
    }

    private List<Bike> getBikes(Optional<UserInfraDto> userInfraDto) {
        return userInfraDto.map(dto ->
                dto.ownedBikeSerialNumbers().stream()
                        .map(bikeRepository::findBySerialNumber)
                        .filter(Optional::isPresent)
                        .map(Optional::get)
                        .collect(Collectors.toList())).orElse(new ArrayList<>());
    }

    private Optional<Token> getToken(Optional<UserInfraDto> userInfraDto) {
        Optional<Token> token;
        if (userInfraDto.isPresent()) {
            token = userInfraDto.get().token();
        } else {
            token = Optional.empty();
        }
        return token;
    }

}
