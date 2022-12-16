package ca.ulaval.glo4003.sulvlo.account.domain;

import ca.ulaval.glo4003.sulvlo.account.domain.identification.Identification;
import ca.ulaval.glo4003.sulvlo.auth.domain.Token;

public class Account {
	private final Identification identification;
	private final Credentials credentials;

	private final AccountId accountId;

	public Account(Identification identification, Credentials credentials, AccountId accountId) {
		this.identification = identification;
		this.credentials = credentials;
		this.accountId = accountId;
	}

	public Token generateToken(AccountLoginDto accountLoginDto) throws AccountException {
		if (!credentials.compare(accountLoginDto)) {
			throw new AccountException("Invalid credentials");
		}
		return credentials.generateToken();
	}

	public void validateDuplicate(Account otherAccount) throws AccountException {
		if (identification.compare(otherAccount.identification)) {
			throw new AccountException("Duplicate account found !");
		}
	}

	public boolean validateToken(String tokenNumber) {
		return credentials.isValidToken(tokenNumber);
	}

	public Identification getIdentification() {
		return identification;
	}

	public Credentials getCredentials() {
		return credentials;
	}

	public AccountId getAccountId() {
		return accountId;
	}
}
