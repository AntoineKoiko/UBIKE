package ca.ulaval.glo4003.cipher.api.request;

public class DeCipherRequest {
	private String key;
	private String valueToDeCipher;

	public String getKey() {
		return key;
	}

	public void setKey(String key) {
		this.key = key;
	}

	public String getValueToDeCipher() {
		return valueToDeCipher;
	}

	public void setValueToDeCipher(String valueToDeCipher) {
		this.valueToDeCipher = valueToDeCipher;
	}
}
