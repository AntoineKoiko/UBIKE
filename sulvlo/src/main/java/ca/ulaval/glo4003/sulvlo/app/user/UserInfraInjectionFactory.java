package ca.ulaval.glo4003.sulvlo.app.user;

import ca.ulaval.glo4003.locator.domain.annotation.Autowired;
import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.locator.domain.annotation.InjectionFactory;
import ca.ulaval.glo4003.sulvlo.account.infra.IdentificationDtoDao;
import ca.ulaval.glo4003.sulvlo.bike.domain.BikeRepository;
import ca.ulaval.glo4003.sulvlo.docgen.domain.generator.BikeActivationGenerator;
import ca.ulaval.glo4003.sulvlo.docgen.domain.generator.MaintenanceGenerator;
import ca.ulaval.glo4003.sulvlo.pass.domain.PassWalletRepository;
import ca.ulaval.glo4003.sulvlo.trip.domain.HistoryRepository;
import ca.ulaval.glo4003.sulvlo.user.domain.LeaseTokenFactory;
import ca.ulaval.glo4003.sulvlo.user.domain.UserRepository;
import ca.ulaval.glo4003.sulvlo.user.infra.UserDtoDao;
import ca.ulaval.glo4003.sulvlo.user.infra.UserInfraDto;
import ca.ulaval.glo4003.sulvlo.user.infra.memory.UserMemoryFactory;
import ca.ulaval.glo4003.sulvlo.user.infra.memory.UserRepositoryImpl;

import java.util.ArrayList;
import java.util.List;

@InjectionFactory
public class UserInfraInjectionFactory {
    @Component(uniqueName = "userInfraDtos")
    public List<UserInfraDto> createUserInfraDtos() {
        return new ArrayList<>();
    }

    @Component(uniqueName = "userRepository")
    public UserRepository createUserRepository(
            @Autowired(uniqueName = "historyRepository") HistoryRepository historyRepository,
            @Autowired(uniqueName = "passWalletRepository") PassWalletRepository passWalletRepository,
            @Autowired(uniqueName = "bikeRepository") BikeRepository bikeRepository,
            @Autowired(uniqueName = "identificationDtoDao") IdentificationDtoDao identificationDtoDao,
            @Autowired(uniqueName = "userDtoDao") UserDtoDao userDtoDao,
            @Autowired(uniqueName = "bikeActivationGenerator") BikeActivationGenerator bikeActivationGenerator,
            @Autowired(uniqueName = "maintenanceGenerator") MaintenanceGenerator maintenanceGenerator) {
        UserMemoryFactory userMemoryFactory =
                new UserMemoryFactory(new LeaseTokenFactory(), bikeActivationGenerator, maintenanceGenerator);
        return new UserRepositoryImpl(historyRepository, passWalletRepository, bikeRepository, identificationDtoDao,
                userMemoryFactory, userDtoDao);

    }
}
