package ca.ulaval.glo4003.sulvlo.app.integration.payment;


import ca.ulaval.glo4003.exception.api.response.ErrorExceptionResponse;
import ca.ulaval.glo4003.sulvlo.account.api.request.AccountLoginRequest;
import ca.ulaval.glo4003.sulvlo.account.api.request.ClientAccountCreationRequest;
import ca.ulaval.glo4003.sulvlo.account.api.response.AccountLoginResponse;
import ca.ulaval.glo4003.sulvlo.app.integration.ServerTestIT;
import ca.ulaval.glo4003.sulvlo.payment.api.request.PassCreationRequest;
import ca.ulaval.glo4003.sulvlo.payment.api.response.NewPaymentResponse;
import ca.ulaval.glo4003.sulvlo.payment.domain.exception.DuplicatePassOrderException;
import ca.ulaval.glo4003.sulvlo.payment.domain.exception.NoPaymentInfoFound;
import com.fasterxml.jackson.core.JsonProcessingException;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.security.InvalidParameterException;

import static ca.ulaval.glo4003.sulvlo.app.integration.account.AccountRequestHelper.*;
import static ca.ulaval.glo4003.sulvlo.app.integration.payment.PaymentRequestHelper.*;


public class PaymentTestIT extends ServerTestIT {
    private ClientAccountCreationRequest createdAccount;
    private String token;

    @BeforeEach
    void setup() throws JsonProcessingException {
        createdAccount = getUserCreationRequest();
        createAccount(createdAccount);
        token = loginAccount(new AccountLoginRequest(createdAccount.getEmail(),
                createdAccount.getPassword()), createdAccount.getiDUL())
                .as(AccountLoginResponse.class).getToken();
    }

    @Test
    void givenOrderAndPaymentInfo_whenPay_thenOrderIsPayed() throws JsonProcessingException {
        //given
        createPassOrder(getPassCreationRequest(), createdAccount.getiDUL(), token);
        String paymentNumber =
                createPaymentInfo(createCreditInfoRequest(), createdAccount.getiDUL(), token).as(NewPaymentResponse.class)
                        .getPaymentNumber();
        //when
        //then
        payOrder(paymentNumber, createdAccount.getiDUL(), token).then().statusCode(204);
    }

    @Test
    void givenOrderAndNoPaymentInfo_whenPay_thenException() throws JsonProcessingException {
        //given
        createPassOrder(getPassCreationRequest(), createdAccount.getiDUL(), token);
        //when
        String exceptionName = payOrder("anyInvalidPaymentNumber", createdAccount.getiDUL(), token)
                .as(ErrorExceptionResponse.class).getExceptionName();
        //then
        Assertions.assertEquals(NoPaymentInfoFound.class.getSimpleName(), exceptionName);
    }

    @Test
    void givenOrderAndMultiplePaymentInfo_whenPay_thenOrderIsPayed() throws JsonProcessingException {
        //given
        createPassOrder(getPassCreationRequest(), createdAccount.getiDUL(), token);
        String paymentNumber =
                createPaymentInfo(createCreditInfoRequest(), createdAccount.getiDUL(), token).as(NewPaymentResponse.class)
                        .getPaymentNumber();
        createPaymentInfo(createCreditInfoRequest(), createdAccount.getiDUL(), token);
        //when
        //then
        payOrder(paymentNumber, createdAccount.getiDUL(), token)
                .then().statusCode(204);
    }

    @Test
    void given2SameOrder_whenPay_thenException() throws JsonProcessingException {
        //given
        createPassOrder(getPassCreationRequest(), createdAccount.getiDUL(), token);
        //when
        String exceptionName = createPassOrder(getPassCreationRequest(), createdAccount.getiDUL(), token).as(ErrorExceptionResponse.class).getExceptionName();
        //then
        Assertions.assertEquals(DuplicatePassOrderException.class.getSimpleName(), exceptionName);
    }

    @Test
    void givenAlreadyOwnedPass_whenPay_thenException() throws JsonProcessingException {
        //given
        createPassOrder(getPassCreationRequest(), createdAccount.getiDUL(), token);
        String paymentNumber =
                createPaymentInfo(createCreditInfoRequest(), createdAccount.getiDUL(), token).as(NewPaymentResponse.class)
                        .getPaymentNumber();
        payOrder(paymentNumber, createdAccount.getiDUL(), token);
        //when
        String exceptionName = createPassOrder(getPassCreationRequest(), createdAccount.getiDUL(), token).as(ErrorExceptionResponse.class).getExceptionName();
        //then
        Assertions.assertEquals(DuplicatePassOrderException.class.getSimpleName(), exceptionName);
    }

    @Test
    void givenPassedTerm_whenCreateOrder_thenException() throws JsonProcessingException {
        //given
        PassCreationRequest passCreationRequest = getPassCreationRequest();
        passCreationRequest.setTerm("A2021");
        //when
        String exceptionName = createPassOrder(passCreationRequest, createdAccount.getiDUL(), token).as(ErrorExceptionResponse.class).getExceptionName();
        //then
        Assertions.assertEquals(InvalidParameterException.class.getSimpleName(), exceptionName);
    }

    @Test
    void givenInvalidTerm_whenCreateOrder_thenException() throws JsonProcessingException {
        //given
        PassCreationRequest passCreationRequest = getPassCreationRequest();
        passCreationRequest.setTerm("A3004");
        //when
        String exceptionName = createPassOrder(passCreationRequest, createdAccount.getiDUL(), token).as(ErrorExceptionResponse.class).getExceptionName();
        //then
        Assertions.assertEquals(InvalidParameterException.class.getSimpleName(), exceptionName);
    }
}
