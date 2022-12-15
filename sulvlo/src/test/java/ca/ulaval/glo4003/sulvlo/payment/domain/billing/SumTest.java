package ca.ulaval.glo4003.sulvlo.payment.domain.billing;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class SumTest {

	@Test
	void givenWithdrawOfInnerSum_whenWithdraw_thenSumIsZero() {
		//given
		Dollar innerSum = new Dollar(20);
		Sum sum = new Sum(innerSum);
		//when
		sum.withdraw(innerSum);
		//then
		Assertions.assertTrue(sum.isZero());
	}

	@Test
	void givenWithdrawOfLessThanInnerSum_whenWithdraw_thenReminderIsDifference() {
		//given
		Dollar innerSum = new Dollar(20);
		Dollar lessThanInnerSum = new Dollar(15);
		Sum sum = new Sum(innerSum);
		//when
		sum.withdraw(lessThanInnerSum);
		//then
		Assertions.assertEquals(new Dollar(5), sum.getReminder());
	}

	@Test
	void givenWithdrawOfMoreThanInnerSum_whenWithdraw_thenReminderIsZero() {
		//given
		Dollar innerSum = new Dollar(20);
		Dollar moreThanInnerSum = new Dollar(25);
		Sum sum = new Sum(innerSum);
		//when
		sum.withdraw(moreThanInnerSum);
		//then
		Assertions.assertTrue(sum.isZero());
	}
}