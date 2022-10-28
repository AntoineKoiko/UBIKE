package ca.ulaval.glo4003.payment.domain.info;

import ca.ulaval.glo4003.payment.PaymentHelper;
import ca.ulaval.glo4003.payment.domain.exception.InvalidCreditCardException;
import ca.ulaval.glo4003.payment.domain.info.method.CreditCard;
import ca.ulaval.glo4003.payment.domain.info.method.CreditCardValidator;
import ca.ulaval.glo4003.payment.service.dto.CreditCardDto;
import ca.ulaval.glo4003.user.domain.User;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.api.function.Executable;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.mockito.ArgumentMatchers.any;

@ExtendWith(MockitoExtension.class)
class PaymentInfoFactoryTest {

	private User user;

	@Mock
	private CreditCardValidator creditCardValidator;

	@InjectMocks
	private PaymentInfoFactory paymentInfoFactory;

	private CreditCardDto creditCardDto;

	@BeforeEach
	void createCreditCard() {
		creditCardDto = new CreditCardDto("5444444444444123", "101", PaymentHelper.createYearMonth());
	}

	@Test
	void givenCreditCardDto_whenCreatePaymentInfo_ThenPaymentInfoIsCreatedWithSameNumber() {
		//Given
		Mockito.when(creditCardValidator.isValid(any(CreditCard.class))).thenReturn(true);
		//When
		PaymentInfo paymentInfo = paymentInfoFactory.createCreditCardPaymentInfo(user, creditCardDto);
		//Then
		Assertions.assertEquals(paymentInfo.creditCard().getCardNumber(), creditCardDto.cardNumber());
	}

	@Test
	void givenInvalidCreditCard_whenCreatePaymentInfo_ThenThrowInvalidCreditCardException() {
		//Given
		Mockito.when(creditCardValidator.isValid(any(CreditCard.class))).thenReturn(false);
		//When
		Executable createPaymentInfoExc = () -> paymentInfoFactory.createCreditCardPaymentInfo(user, creditCardDto);
		//Then
		Assertions.assertThrows(InvalidCreditCardException.class, createPaymentInfoExc);
	}
}