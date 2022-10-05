package ca.ulaval.glo4003.auth.domain;

import ca.ulaval.glo4003.user.domain.*;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.assertEquals;

@ExtendWith(MockitoExtension.class)
class AuthFactoryTest {
    @InjectMocks
    private AuthFactory authFactory;


    @Test
    void givenAnyUser_whenCreateAuth_thenAuth(){
        //given
        User anyUser = getAnyUser();
        //when
        Auth auth = authFactory.createAuth(anyUser);
        //then
        assertEquals(anyUser, auth.getUser());
        assertEquals(LocalDateTime.now(), auth.createdOn());
    }

    private User getAnyUser() {
        Email email = new Email("dasd@qq.co");
        return new User(new LoginInfo(email, "pwd"),
                new Identification("anyFistName",
                        "anyLastName", LocalDate.now(), Gender.MALE, "SEBEV123", new ContactInfo(email, Language.EN)));
    }

}