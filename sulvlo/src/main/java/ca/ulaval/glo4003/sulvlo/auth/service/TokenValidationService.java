package ca.ulaval.glo4003.sulvlo.auth.service;

import ca.ulaval.glo4003.sulvlo.account.domain.AccountRepository;
import ca.ulaval.glo4003.sulvlo.account.domain.identification.Idul;

import java.util.Optional;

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
		return Optional.ofNullable(userId)
				.map(id -> accountRepository.findByIdul(new Idul(userId))
						.map(account -> account.validateToken(tokenNumber))
						.orElse(false)
				).orElse(false);
	}

}
