package ca.ulaval.glo4003.cipher.api.request;

public class CipherRequest {
	private String key;
	private String valueToCipher;

	public String getKey() {
		return key;
	}

	public void setKey(String key) {
		this.key = key;
	}

	public String getValueToCipher() {
		return valueToCipher;
	}

	public void setValueToCipher(String valueToCipher) {
		this.valueToCipher = valueToCipher;
	}
}
