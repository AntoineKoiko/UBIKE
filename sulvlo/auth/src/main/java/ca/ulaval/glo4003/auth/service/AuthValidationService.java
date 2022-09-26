package ca.ulaval.glo4003.auth.service;

public interface AuthValidationService {
	boolean validateToken(String token, String userId);
}
