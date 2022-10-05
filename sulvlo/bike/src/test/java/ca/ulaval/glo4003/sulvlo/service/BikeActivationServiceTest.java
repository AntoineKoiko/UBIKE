package ca.ulaval.glo4003.sulvlo.service;

import ca.ulaval.glo4003.bike.domain.activation.Activation;
import ca.ulaval.glo4003.bike.domain.activation.ActivationFactory;
import ca.ulaval.glo4003.bike.infra.ActivationRepository;
import ca.ulaval.glo4003.bike.service.ActivationService;
import ca.ulaval.glo4003.distribution.domain.DistributorComposite;
import ca.ulaval.glo4003.docgen.domain.Document;
import ca.ulaval.glo4003.docgen.service.ActivationNotificationGenerationService;
import ca.ulaval.glo4003.docgen.service.dto.ActivationNotificationDto;
import ca.ulaval.glo4003.user.domain.Email;
import ca.ulaval.glo4003.user.domain.Gender;
import ca.ulaval.glo4003.user.domain.User;
import ca.ulaval.glo4003.user.service.UserCreationDto;
import ca.ulaval.glo4003.user.service.UserService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;

@ExtendWith(MockitoExtension.class)
public class BikeActivationServiceTest {
    @Mock
    private UserService userService;
    @Mock
    private ActivationFactory activationFactory;
    @Mock
    private ActivationRepository activationRepository;
    @Mock
    private ActivationNotificationGenerationService activationNotificationGenerationService;
    @Mock
    private DistributorComposite distributorComposite;
    @InjectMocks
    private ActivationService activationService;

    private UserCreationDto userCreationRequest;

    @BeforeEach
    void  setup() {
        this.userCreationRequest =  new UserCreationDto("anyFistName", "anyLastName", LocalDate.now(),
                Gender.MALE, "SEBEV123", new Email("dasd@qq.co"), "pwd");
        userService.createUser(this.userCreationRequest);
    }

    private void createCurrentUser() {
        userService.createUser(userCreationRequest);
    }

    @Test
    void givenCreatedUser_when_whenAuthorizeTravels_thenFindUserWithIDUL() {
        //givin
        createCurrentUser();
        //when
        activationService.authorizeTravels(userCreationRequest.iDUL());
        //then
        Mockito.verify(userService, Mockito.times(1))
                .findUserByIdul(userCreationRequest.iDUL());
    }

    @Test
    void givenCreatedUser_when_whenAuthorizeTravels_thenCreateActivation() {
        //givin
        createCurrentUser();
        User currentUser = userService.findUserByIdul(userCreationRequest.iDUL());
        //when
        activationService.authorizeTravels(userCreationRequest.iDUL());
        //then
        Mockito.verify(activationFactory, Mockito.times(1))
                .createActivation(currentUser);
    }


    @Test
    void givenCreatedUser_when_whenAuthorizeTravels_thenSaveActivation() {
        //givin
        createCurrentUser();
        User currentUser = userService.findUserByIdul(userCreationRequest.iDUL());
        Activation activation = activationFactory.createActivation(currentUser);
        //when
        activationService.authorizeTravels(userCreationRequest.iDUL());
        //then
        Mockito.verify(activationRepository, Mockito.times(1))
                .save(activation);
    }

    @Test
    void givenCreatedUser_when_whenAuthorizeTravels_thenGenerateNotification() {
        //givin
        createCurrentUser();
        User currentUser = userService.findUserByIdul(userCreationRequest.iDUL());
        Activation activation = activationFactory.createActivation(currentUser);
        //when
        activationService.authorizeTravels(userCreationRequest.iDUL());
        //then
        Mockito.verify(activationNotificationGenerationService, Mockito.times(1))
                .generateActivationNotification(
                        new ActivationNotificationDto(currentUser, activation.tokenNumber()));
    }

    @Test
    void givenCreatedUser_when_whenAuthorizeTravels_thenSendingNotificationByEMail() {
        //givin
        createCurrentUser();
        User currentUser = userService.findUserByIdul(userCreationRequest.iDUL());
        Activation activation = activationFactory.createActivation(currentUser);
        Document document = activationNotificationGenerationService.generateActivationNotification(
                new ActivationNotificationDto(currentUser, activation.tokenNumber()));
        //when
        activationService.authorizeTravels(userCreationRequest.iDUL());
        //then
        Mockito.verify(distributorComposite, Mockito.times(1))
                .distribute(document, currentUser);
    }
}
