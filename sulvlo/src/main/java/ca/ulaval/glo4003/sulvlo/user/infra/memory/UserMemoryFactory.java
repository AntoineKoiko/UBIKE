package ca.ulaval.glo4003.sulvlo.user.infra.memory;

import ca.ulaval.glo4003.locator.domain.annotation.Autowired;
import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.sulvlo.account.domain.identification.Idul;
import ca.ulaval.glo4003.sulvlo.account.domain.identification.Role;
import ca.ulaval.glo4003.sulvlo.auth.domain.Token;
import ca.ulaval.glo4003.sulvlo.bike.domain.Bike;
import ca.ulaval.glo4003.sulvlo.docgen.domain.generator.BikeActivationGenerator;
import ca.ulaval.glo4003.sulvlo.docgen.domain.generator.MaintenanceGenerator;
import ca.ulaval.glo4003.sulvlo.pass.domain.PassWallet;
import ca.ulaval.glo4003.sulvlo.trip.domain.History;
import ca.ulaval.glo4003.sulvlo.user.domain.LeaseTokenFactory;
import ca.ulaval.glo4003.sulvlo.user.domain.TechUser;
import ca.ulaval.glo4003.sulvlo.user.domain.User;

import java.util.List;
import java.util.Optional;

@Component(uniqueName = "userMemoryFactory")
public class UserMemoryFactory {
    private final LeaseTokenFactory leaseTokenFactory;
    private final BikeActivationGenerator bikeActivationGenerator;
    private final MaintenanceGenerator maintenanceGenerator;

    public UserMemoryFactory(@Autowired(uniqueName = "leaseTokenFactory") LeaseTokenFactory leaseTokenFactory,
                             @Autowired(uniqueName = "bikeActivationGenerator") BikeActivationGenerator bikeActivationGenerator,
                             @Autowired(uniqueName = "maintenanceGenerator") MaintenanceGenerator maintenanceGenerator) {
        this.leaseTokenFactory = leaseTokenFactory;
        this.bikeActivationGenerator = bikeActivationGenerator;
        this.maintenanceGenerator = maintenanceGenerator;
    }

    public User createUser(Role role, Idul idul, List<Bike> bikes, History history, Optional<Token> token,
                           PassWallet passWallet) {
        if (Role.TECH.equals(role)) {
            return new TechUser(idul, bikes, history, leaseTokenFactory, token, passWallet,
                    bikeActivationGenerator, maintenanceGenerator);
        } else {
            return new User(idul, bikes, history, leaseTokenFactory, token, passWallet, bikeActivationGenerator);
        }
    }
}
