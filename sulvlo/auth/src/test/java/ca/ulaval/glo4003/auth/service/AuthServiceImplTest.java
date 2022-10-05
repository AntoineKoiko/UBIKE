package ca.ulaval.glo4003.auth.service;

import ca.ulaval.glo4003.auth.domain.Auth;
import ca.ulaval.glo4003.auth.domain.AuthFactory;
import ca.ulaval.glo4003.auth.infra.AuthRepositoryImplInMemory;
import ca.ulaval.glo4003.token.domain.TokenRepository;
import ca.ulaval.glo4003.user.domain.*;
import ca.ulaval.glo4003.user.service.UserCreationDto;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

@ExtendWith(MockitoExtension.class)
class AuthServiceImplTest {
    @Mock
    private AuthFactory authFactory;
    @Mock
    private  TokenRepository<Auth> authRepository;
    @InjectMocks
    private AuthServiceImpl authService;


    @Test
    void givenAnyUser_whenGenerateToken_thenCreateAuth() {
        //given
        User anyUser  = getAnyUser();
        //when
        authService.generateToken(anyUser);
        //then
        Mockito.verify(authFactory, Mockito.times(1)).createAuth(anyUser);
    }


    private User getAnyUser() {
        Email email = new Email("dasd@qq.co");
        return new User(new LoginInfo(email, "pwd"),
                new Identification("anyFistName",
                        "anyLastName", LocalDate.now(), Gender.MALE, "SEBEV123", new ContactInfo(email, Language.EN)));
    }

    @Test
    void givenAnyUser_whenGenerateToken_thenSaveAuth() {
        //given
        User anyUser  = getAnyUser();
        Auth auth = authFactory.createAuth(anyUser);
        //when
        authService.generateToken(anyUser);
        //then
        Mockito.verify(authRepository, Mockito.times(1)).save(auth);
    }

    @Test
    void givenAuthentificatedAnyUser_whenValidateToken_thenFindByTokenNumberWithHolderNumber() {
        //given
        User anyUser  = getAnyUser();
        String token = authService.generateToken(anyUser);
        //when
        authService.validateToken(token, anyUser.identification().getIDUL());
        //then
        Mockito.verify(authRepository, Mockito.times(1))
                .findByTokenNumberWithHolderNumber(token, anyUser.identification().getIDUL());
    }

    @Test
    void givenAuthentificatedAnyUser_whenValidateToken_thenValidateIsTrue() {
        //given
        User anyUser  = getAnyUser();
        String token = authService.generateToken(anyUser);
        //when
        boolean tokenValidation = authService.validateToken(token, anyUser.identification().getIDUL());
        //then
        assertTrue(tokenValidation);
    }
}