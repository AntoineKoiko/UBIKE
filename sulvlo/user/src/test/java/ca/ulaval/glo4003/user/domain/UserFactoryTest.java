package ca.ulaval.glo4003.user.domain;

import ca.ulaval.glo4003.user.service.dto.UserCreationDto;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;

@ExtendWith(MockitoExtension.class)
class UserFactoryTest {
	private final String anyFirstName = "name";
	private final String anyLastName = "lastName";
	private final Gender anyGender = Gender.FEMALE;
	private final String anyPwd = "pwd";
	@Mock
	private UserRepository userRepository;
	@InjectMocks
	private UserFactory userFactory;

	private static User mockAnyUser() {
		return new User(Mockito.mock(LoginInfo.class), Mockito.mock(
				Identification.class));
	}

	@Test
	void givenUserCreationDto_whenCreateUser_thenUserIsCreatedWithSameName() {
		//Given
		UserCreationDto validCreationDto =
				new UserCreationDto(anyFirstName, anyLastName, LocalDate.of(1997, 06, 06), anyGender, new Idul("SEBEV"),
						new Email("sebbvc@gmail.com"), anyPwd, Role.CLIENT);
		//When
		User user = userFactory.createUser(validCreationDto);
		//Then
		Assertions.assertEquals(anyFirstName, user.identification().getFirstName());
	}
}