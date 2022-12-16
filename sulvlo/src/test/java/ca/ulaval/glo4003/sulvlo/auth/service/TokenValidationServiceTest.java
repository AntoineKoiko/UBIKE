package ca.ulaval.glo4003.sulvlo.auth.service;

import ca.ulaval.glo4003.sulvlo.account.domain.Account;
import ca.ulaval.glo4003.sulvlo.account.domain.AccountException;
import ca.ulaval.glo4003.sulvlo.account.domain.AccountId;
import ca.ulaval.glo4003.sulvlo.account.domain.AccountRepository;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static ca.ulaval.glo4003.sulvlo.account.domain.AccountValidDataHelper.getAccountId;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class TokenValidationServiceTest {
	@Mock
	private AccountRepository accountRepository;
	private TokenValidationService tokenValidationService;

	@BeforeEach
	void setUp() {
		TokenValidationService.createInstance(accountRepository);
		tokenValidationService = TokenValidationService.getInstance();
	}

	@Test
	void givenUserIdNotInAccountRepository_whenValidateToken_thenTokenIsNotValid() {
		String tokenNumber = "tokenNumber";
		String userId = "userId";
		//given
		//when
		boolean validateToken = tokenValidationService.validateToken(tokenNumber, userId);
		//then
		Assertions.assertFalse(validateToken);
	}

	@Test
	void givenUserIdInAccountRepositoryWithValidTokenNumber_whenValidateToken_thenTokenIsValid()
			throws AccountException {
		String tokenNumber = "tokenNumber";
		AccountId accountId = getAccountId();
		Account account = mock(Account.class);
		when(accountRepository.findByAccountId(accountId)).thenReturn(Optional.of(account));
		when(account.validateToken(tokenNumber)).thenReturn(true);
		//given
		//when
		boolean validateToken = tokenValidationService.validateToken(tokenNumber, accountId.getUniqueId());
		//then
		Assertions.assertTrue(validateToken);
	}

	@Test
	void givenUserIdInAccountRepositoryWithNotValidTokenNumber_whenValidateToken_thenTokenIsValid()
			throws AccountException {
		String tokenNumber = "tokenNumber";
		AccountId accountId = getAccountId();
		Account account = mock(Account.class);
		when(accountRepository.findByAccountId(accountId)).thenReturn(Optional.of(account));
		when(account.validateToken(tokenNumber)).thenReturn(false);
		//given
		//when
		boolean validateToken = tokenValidationService.validateToken(tokenNumber, accountId.getUniqueId());
		//then
		Assertions.assertFalse(validateToken);
	}
}