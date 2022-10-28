package ca.ulaval.glo4003.order.domain;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class SumTest {

	@Test
	void givenSumGreaterThan_whenGreaterThan_ReturnTrue() {
		//Given
		Sum sum = new Sum(new Dollar(50.0f));
		//When
		Boolean ret = sum.greaterThan(new Dollar(15.0f));
		//Then
		Assertions.assertTrue(ret);
	}

	@Test
	void givenSumNotGreaterThan_whenGreaterThan_ReturnFalse() {
		//Given
		Sum sum = new Sum(new Dollar(15.0f));
		//When
		Boolean ret = sum.greaterThan(new Dollar(50.0f));
		//Then
		Assertions.assertFalse(ret);
	}

	@Test
	void givenSumIsZero_whenIsZero_ReturnTrue() {
		//Given
		Sum sum = new Sum(new Dollar(0.0f));
		//When
		Boolean ret = sum.isZero();
		//Then
		Assertions.assertTrue(ret);
	}

	@Test
	void givenSumIsZero_whenIsZero_ReturnFalse() {
		//Given
		Sum sum = new Sum(new Dollar(10.0f));
		//When
		Boolean ret = sum.isZero();
		//Then
		Assertions.assertFalse(ret);
	}

	@Test
	void givenDollarGreater_whenWithDraw_Return0() {
		//Given
		Sum sum = new Sum(new Dollar(25.0f));
		//When
		Dollar newDollar = sum.withdraw(new Dollar(55));
		//Then
		Assertions.assertEquals(newDollar.getCan(), 30.0f);
		Assertions.assertEquals(sum.getReminder().getCan(), 0);
	}

	@Test
	void givenDollarLess_whenWIthDraw_ReturnSum() {
		//Given
		Sum sum = new Sum(new Dollar(55.0f));
		//When
		Dollar newDollar = sum.withdraw(new Dollar(25));
		//Then
		Assertions.assertEquals(sum.getReminder().getCan(), 30.0f);
		Assertions.assertEquals(newDollar.getCan(), 0);
	}
}