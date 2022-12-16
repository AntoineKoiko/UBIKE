package ca.ulaval.glo4003.sulvlo.payment.domain.billing;

import ca.ulaval.glo4003.sulvlo.payment.domain.exception.InvalidCreditCardException;
import ca.ulaval.glo4003.sulvlo.payment.service.dto.CreditCardDto;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.api.function.Executable;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static ca.ulaval.glo4003.sulvlo.payment.domain.PaymentValidDataHelper.getCreditCard;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class PaymentInfoFactoryTest {
	@Mock
	private CreditCardValidator creditCardValidator;
	@Mock
	private Bank bank;
	@InjectMocks
	private PaymentInfoFactory paymentInfoFactory;

	@Test
	void givenInvalidCreditCard_whenCreateCreditCard_thenInvalidCreditCardException() {
		//given
		CreditCardDto creditCardDto = new CreditCardDto(getCreditCard().getCardNumber(), getCreditCard().getCardCvc(),
				getCreditCard().getCardExpiration());
		when(creditCardValidator.isValid(any())).thenReturn(false);
		//when
		Executable createCreditCardPaymentInfo = () -> paymentInfoFactory.createCreditCardPaymentInfo(creditCardDto);
		//then
		Assertions.assertThrows(InvalidCreditCardException.class, createCreditCardPaymentInfo);
	}

	@Test
	void givenInvalidCreditCard_whenCreateCreditCard_thePaymentInfoIsCreatedWithBank()
			throws InvalidCreditCardException {
		//given
		CreditCardDto creditCardDto = new CreditCardDto(getCreditCard().getCardNumber(), getCreditCard().getCardCvc(),
				getCreditCard().getCardExpiration());
		when(creditCardValidator.isValid(any())).thenReturn(true);
		//when
		PaymentInfo creditCardPaymentInfo = paymentInfoFactory.createCreditCardPaymentInfo(creditCardDto);
		//then
		Assertions.assertEquals(bank, creditCardPaymentInfo.bank());
	}
}