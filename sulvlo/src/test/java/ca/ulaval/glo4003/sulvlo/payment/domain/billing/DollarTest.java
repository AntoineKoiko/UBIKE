package ca.ulaval.glo4003.sulvlo.payment.domain.billing;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class DollarTest {
	@Test
	void given2Dollars_whenMinus_thenAmountsAreSubtracted() {
		//Given
		Dollar dollar = new Dollar(30.5f);
		//When
		Dollar result = dollar.minus(new Dollar(15f));
		//Then
		Assertions.assertEquals(15.5f, result.getCan());
	}

	@Test
	void givenNon0Dollar_whenIsZero_ReturnDollarIsNotZero() {
		//Given
		Dollar dollar = new Dollar(15f);
		//When
		boolean ret = dollar.isZero();
		//Then
		Assertions.assertFalse(ret);
	}

	@Test
	void givenZeroDollar_whenIsZero_ReturnDollarIsZero() {
		//Given
		Dollar dollar = new Dollar(0f);
		//When
		boolean ret = dollar.isZero();
		//Then
		Assertions.assertTrue(ret);
	}

	@Test
	void given2Dollar_whenPlus_thenDollarAreAdded() {
		//Given
		Dollar dollar = new Dollar(30.5f);
		//When
		Dollar result = dollar.plus(new Dollar(15f));
		//Then
		Assertions.assertEquals(45.5f, result.getCan());
	}

	@Test
	void givenSmallerAndBiggerDollar_whenGreaterThan_ReturnBiggerIsBiggerThanSmaller() {
		//Given
		Dollar biggerDollar = new Dollar(35.5f);
		Dollar smallerDollar = new Dollar(15f);
		//When
		boolean ret = biggerDollar.greaterThan(smallerDollar);
		//Then
		Assertions.assertTrue(ret);
	}
}