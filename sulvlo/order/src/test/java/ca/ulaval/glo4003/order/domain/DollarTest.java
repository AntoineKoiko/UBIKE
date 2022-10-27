package ca.ulaval.glo4003.order.domain;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class DollarTest {

	@Test
	void givenDollar_whenConvertToString_StringIsCorrect() {
		//Given
		Dollar dollar = new Dollar(30.5f);
		String dollarStr = "";
		//When
		dollarStr = dollar.toStringCanDollar();
		//Then
		Assertions.assertEquals(dollarStr, "30.5 $");
	}

	@Test
	void givenDollar_whenMinus_OperationIsRight() {
		//Given
		Dollar dollar = new Dollar(30.5f);
		Dollar result;
		//When
		result = dollar.minus(new Dollar(15f));
		//Then
		Assertions.assertEquals(result.getCan(), 15.5f);
	}

	@Test
	void givenDollar_whenMinusBigger_ResultIsNegative() {
		//Given
		Dollar dollar = new Dollar(15f);
		Dollar result;
		//When
		result = dollar.minus(new Dollar(30f));
		//Then
		Assertions.assertEquals(result.getCan(), -15f);
	}

	@Test
	void givenNon0Dollar_whenIsZero_ReturnFalse() {
		//Given
		Dollar dollar = new Dollar(15f);
		Boolean ret;
		//When
		ret = dollar.isZero();
		//Then
		Assertions.assertFalse(ret);
	}

	@Test
	void givenZeroDollar_whenIsZero_ReturnTrue() {
		//Given
		Dollar dollar = new Dollar(0f);
		Boolean ret;
		//When
		ret = dollar.isZero();
		//Then
		Assertions.assertTrue(ret);
	}

	@Test
	void givenDollar_whenPlus_OperationIsRight() {
		//Given
		Dollar dollar = new Dollar(30.5f);
		Dollar result;
		//When
		result = dollar.plus(new Dollar(15f));
		//Then
		Assertions.assertEquals(result.getCan(), 45.5f);
	}

	@Test
	void givenDollar_whenGreaterThan_ReturnTrue() {
		//Given
		Dollar dollar = new Dollar(35.5f);
		Boolean ret;
		//When
		ret = dollar.greaterThan(new Dollar(15f));
		//Then
		Assertions.assertTrue(ret);
	}

	@Test
	void givenDollar_whenNotGreaterThan_ReturnFalse() {
		//Given
		Dollar dollar = new Dollar(5.5f);
		Boolean ret;
		//When
		ret = dollar.greaterThan(new Dollar(15f));
		//Then
		Assertions.assertFalse(ret);
	}
}