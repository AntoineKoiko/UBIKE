package ca.ulaval.glo4003.cipher.domain.exception;

public class ValueNotCipheredException extends RuntimeException {
	public ValueNotCipheredException(String valueName) {
		super(String.format("Could not cipher %s be sure it is ciphered", valueName));
	}
}
