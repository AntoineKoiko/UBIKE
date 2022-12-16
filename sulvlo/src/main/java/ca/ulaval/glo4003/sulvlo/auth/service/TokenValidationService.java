package ca.ulaval.glo4003.sulvlo.auth.service;

import ca.ulaval.glo4003.sulvlo.account.domain.AccountException;
import ca.ulaval.glo4003.sulvlo.account.domain.AccountId;
import ca.ulaval.glo4003.sulvlo.account.domain.AccountRepository;

public class TokenValidationService {

	private static TokenValidationService tokenValidationService;
	private final AccountRepository accountRepository;

	private TokenValidationService(AccountRepository accountRepository) {
		this.accountRepository = accountRepository;
	}

	public static void createInstance(AccountRepository accountRepository) {
		tokenValidationService = new TokenValidationService(accountRepository);
	}

	public static TokenValidationService getInstance() {
		return tokenValidationService;
	}

	public boolean validateToken(String tokenNumber, String userId) {
		if (userId != null) {
			try {
				return accountRepository.findByAccountId(new AccountId(userId))
						.map(account -> account.validateToken(tokenNumber))
						.orElse(false);
			} catch (AccountException e) {
				throw new RuntimeException(e);
			}
		}
		return false;
	}

}
