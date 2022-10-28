package ca.ulaval.glo4003.sulvlo.domain.activation;

import ca.ulaval.glo4003.bike.domain.activation.Activation;
import ca.ulaval.glo4003.bike.domain.activation.ActivationFactory;
import ca.ulaval.glo4003.user.domain.*;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
public class ActivationFactoryTest {
    @InjectMocks
    private ActivationFactory activationFactory;

    @Test
    void givenAnyUser_whenCreateActivation_thenCreateActvation() {
        //given
        User anyUser = getAnyUser();
        //when
        Activation activation = activationFactory.createActivation(anyUser);
        //then
        assertEquals(anyUser, activation.getUser());
        assertEquals(LocalDateTime.now(), activation.createdOn());
        assertTrue(activation.minutes() > 0 );
        assertNotNull(activation.tokenNumber());
    }

    private User getAnyUser() {
        Email email = new Email("dasd@qq.co");
        return new User(new LoginInfo(email, "pwd"),
                new Identification("anyFistName",
                        "anyLastName", LocalDate.now(), Gender.MALE, "SEBEV123", new ContactInfo(email, Language.EN)));
    }

    @Test
    void givenAnyUser_whenCreateActivation_thenIsNotExpired() {
        //given
        User anyUser = getAnyUser();
        //when
        Activation activation = activationFactory.createActivation(anyUser);
        //then
        assertFalse(activation.isExpired());
    }
}
