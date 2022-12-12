package ca.ulaval.glo4003.sulvlo.app.user;

import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.locator.domain.annotation.InjectionFactory;
import ca.ulaval.glo4003.sulvlo.user.infra.UserInfraDto;

import java.util.ArrayList;
import java.util.List;

@InjectionFactory
public class UserDataInjectionFactory {
    @Component(uniqueName = "userInfraDtos")
    public List<UserInfraDto> createUserInfraDtos() {
        return new ArrayList<>();
    }
}
