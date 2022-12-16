package ca.ulaval.glo4003.sulvlo.pass.domain;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.api.function.Executable;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.UUID;
import java.util.concurrent.TimeUnit;

import static ca.ulaval.glo4003.sulvlo.term.domain.TermValidDataHelper.getTerm;

@ExtendWith(MockitoExtension.class)
class WhitePassTest {
	private final String anyPassNumber = UUID.randomUUID().toString();

	@Test
	void givenAnyWhitePass_whenIsValid_thenIsAlwaysValid() {
		//given
		WhitePass whitePass = new WhitePass(anyPassNumber);
		//when
		boolean validForTerm = whitePass.isValid();
		//then
		Assertions.assertTrue(validForTerm);
	}

	@Test
	void givenAnyTerm_whenIsValid_thenIsAlwaysValid() {
		//given
		WhitePass whitePass = new WhitePass(anyPassNumber);
		//when
		boolean validForTerm = whitePass.isValidFor(getTerm());
		//then
		Assertions.assertTrue(validForTerm);
	}

	@Test
	void givenAnyWhitePass_whenUse_thenCanBeUsed() {
		//given
		WhitePass whitePass = new WhitePass(anyPassNumber);
		PassUsageDto passUsageDto = new PassUsageDto(TimeUnit.MINUTES, 10);
		//when
		Executable use = () -> whitePass.use(passUsageDto);
		//then
		Assertions.assertDoesNotThrow(use);
	}
}