package ca.ulaval.glo4003.sulvlo.auth.service;

public interface TokenValidationService {

	boolean validateToken(String token, String userId);
}
