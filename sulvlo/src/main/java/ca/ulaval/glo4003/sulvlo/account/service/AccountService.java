package ca.ulaval.glo4003.sulvlo.account.service;


import ca.ulaval.glo4003.sulvlo.account.domain.*;
import ca.ulaval.glo4003.sulvlo.auth.domain.Token;
import jakarta.ws.rs.NotFoundException;

import java.security.InvalidParameterException;


public class AccountService {

	private final AccountRepository accountRepository;
	private final AccountFactory accountFactory;

	public AccountService(AccountRepository accountRepository,
	                      AccountFactory accountFactory) {
		this.accountRepository = accountRepository;
		this.accountFactory = accountFactory;
	}

	public String createAccount(AccountCreationDto accountCreationDto) throws AccountException {
		Account account = accountFactory.createAccount(accountCreationDto);
		accountRepository.save(account);
		return account.getAccountId().getUniqueId();
	}

	public String login(AccountLoginDto accountLoginDto, AccountId accountId) throws AccountException {
		Account account = accountRepository.findByAccountId(accountId)
				.orElseThrow(() -> new InvalidParameterException("Could not find account using idul"));
		Token token = account.generateToken(accountLoginDto);
		accountRepository.update(account);
		return token.tokenNumber();
	}

	public AccountDetailsDto fetchDetails(AccountId accountId) throws AccountException {
		return accountRepository.findByAccountId(accountId)
				.map(Account::getIdentification)
				.map(identification -> new AccountDetailsDto(identification.getLastName(),
						identification.getFirstName(),
						identification.getBirthDate(), identification.computeAge(), identification.getGender()))
				.orElseThrow(() -> new NotFoundException("Could not find user"));
	}
}
