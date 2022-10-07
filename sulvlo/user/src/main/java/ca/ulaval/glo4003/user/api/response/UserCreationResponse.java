package ca.ulaval.glo4003.user.api.response;

import ca.ulaval.glo4003.cipher.domain.annotation.CipherString;

public class UserCreationResponse {

	private String lastName;
	private String firstName;
	private String birthDate;
	private Integer age;
	private String gender;
	private String iDUL;
	@CipherString
	private String email;

	public String getLastName() {
		return lastName;
	}

	public void setLastName(String lastName) {
		this.lastName = lastName;
	}

	public String getFirstName() {
		return firstName;
	}

	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

	public String getBirthDate() {
		return birthDate;
	}

	public void setBirthDate(String birthDate) {
		this.birthDate = birthDate;
	}

	public Integer getAge() {
		return age;
	}

	public void setAge(Integer age) {
		this.age = age;
	}

	public String getGender() {
		return gender;
	}

	public void setGender(String gender) {
		this.gender = gender;
	}

	public String getiDUL() {
		return iDUL;
	}

	public void setiDUL(String iDUL) {
		this.iDUL = iDUL;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}
}