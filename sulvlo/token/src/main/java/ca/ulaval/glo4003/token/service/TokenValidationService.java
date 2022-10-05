package ca.ulaval.glo4003.token.service;

public interface TokenValidationService {
	boolean validateToken(String tokenNumber, String holderNumber);
}
