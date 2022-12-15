package ca.ulaval.glo4003.sulvlo.account.domain;

import ca.ulaval.glo4003.sulvlo.account.domain.identification.Idul;

import java.time.LocalDate;

public class AccountValidDataHelper {
	public static final String FIRST_NAME = "fisrtName";
	public static final String LAST_NAME = "fisrtName";
	public static final LocalDate BIRTH_DATE = LocalDate.of(1997, 12, 12);
	public static final Idul IDUL = new Idul("SEBEV");
	public static final AccountId ACCOUNT_ID = new AccountId(IDUL);
	public static final Email EMAIL = new Email("asd@asd.com");

	public static final String PASSWORD = "pwd";


}
