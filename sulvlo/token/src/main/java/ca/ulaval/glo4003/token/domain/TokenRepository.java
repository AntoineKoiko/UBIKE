package ca.ulaval.glo4003.token.domain;

public interface TokenRepository<E extends Token> {
	void save(E token);

	E findByTokenNumberWithHolderNumber(String tokenNumber, String holderNumber);
}
