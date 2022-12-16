package ca.ulaval.glo4003.sulvlo.pass.domain;

import ca.ulaval.glo4003.sulvlo.payment.domain.exception.NoPaymentInfoFound;
import ca.ulaval.glo4003.sulvlo.term.domain.Term;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.TimeUnit;

import static ca.ulaval.glo4003.sulvlo.account.domain.AccountValidDataHelper.getAccountId;
import static ca.ulaval.glo4003.sulvlo.term.domain.TermValidDataHelper.getTerm;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class PassWalletTest {

	@Test
	void givenPassWalletWithNoPasses_whenHasValidPass_thenNoValidPassFound() {
		//given
		PassWallet passWallet = new PassWallet(new ArrayList<>(), getAccountId());
		//when
		boolean hasValidPass = passWallet.hasValidPass();
		//then
		Assertions.assertFalse(hasValidPass);
	}

	@Test
	void givenPassWalletWithValidPass_whenHasValidPass_thenValidPassFound() {
		//given
		Pass pass = getPass(true);
		PassWallet passWallet = new PassWallet(List.of(pass), getAccountId());
		//when
		boolean hasValidPass = passWallet.hasValidPass();
		//then
		Assertions.assertTrue(hasValidPass);
	}

	private Pass getPass(boolean isValid) {
		Pass pass = mock(Pass.class);
		lenient().when(pass.isValid()).thenReturn(isValid);
		return pass;
	}

	@Test
	void givenPassWalletWithInvalidValidPass_whenHasValidPass_thenNoValidPassFound() {
		//given
		Pass pass = getPass(false);
		PassWallet passWallet = new PassWallet(List.of(pass), getAccountId());
		//when
		boolean hasValidPass = passWallet.hasValidPass();
		//then
		Assertions.assertFalse(hasValidPass);
	}

	@Test
	void givenPassWalletWithInvalidTerm_whenHasValidPassForTerm_thenNoValidPassForTerm() {
		//given
		Term term = getTerm();
		Pass pass = getPass(term, false);
		PassWallet passWallet = new PassWallet(List.of(pass), getAccountId());
		//when
		boolean hasValidPass = passWallet.hasValidPassFor(term);
		//then
		Assertions.assertFalse(hasValidPass);
	}

	private Pass getPass(Term term, boolean isValidForTerm) {
		Pass pass = getPass(isValidForTerm);
		lenient().when(pass.isValidFor(term)).thenReturn(isValidForTerm);
		return pass;
	}

	@Test
	void givenPassWalletWithTerm_whenHasValidPassForTerm_thenValidPassForTerm() {
		//given
		Term term = getTerm();
		Pass pass = getPass(term, true);
		PassWallet passWallet = new PassWallet(List.of(pass), getAccountId());
		//when
		boolean hasValidPass = passWallet.hasValidPassFor(term);
		//then
		Assertions.assertTrue(hasValidPass);
	}

	@Test
	void givenPassWalletWithValidPass_whenUseValidPass_thenValidPassIsUsed() throws
	                                                                         NoPaymentInfoFound {
		//given
		Pass pass = getPass(true);
		PassWallet passWallet = new PassWallet(List.of(pass), getAccountId());
		PassUsageDto passUsageDto = getPassUsageDto();
		//when
		passWallet.useValidPass(passUsageDto);
		//then
		verify(pass).use(passUsageDto);
	}

	private static PassUsageDto getPassUsageDto() {
		return new PassUsageDto(TimeUnit.MINUTES, 10);
	}

	@Test
	void givenPassWalletWithInvalidValidPass_whenUseValidPass_thenPassIsNotUsed()
			throws NoPaymentInfoFound {
		//given
		Pass pass = getPass(false);
		PassWallet passWallet = new PassWallet(List.of(pass), getAccountId());
		PassUsageDto passUsageDto = getPassUsageDto();
		//when
		passWallet.useValidPass(passUsageDto);
		//then
		verify(pass, Mockito.times(0)).use(passUsageDto);
	}

	@Test
	void givenPassWalletWithPassNumber_whenFindPass_thenPassNumberIsFound() {
		//given
		String passNumber = UUID.randomUUID().toString();
		Pass pass = mock(Pass.class);
		when(pass.passNumber()).thenReturn(passNumber);
		PassWallet passWallet = new PassWallet(List.of(pass), getAccountId());
		//when
		Pass foundPass = passWallet.findPass(passNumber);
		//then
		Assertions.assertEquals(pass, foundPass);
	}
}