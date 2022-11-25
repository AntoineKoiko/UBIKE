package ca.ulaval.glo4003.user.service;

import ca.ulaval.glo4003.user.domain.*;
import ca.ulaval.glo4003.user.service.dto.UserCreationDto;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;

@ExtendWith(MockitoExtension.class)
class UserServiceTest {
	@Mock
	private UserFactory userFactory;
	@Mock
	private UserRepository userRepository;
	@InjectMocks
	private UserService userService;

	@Test
	void givenRequest_whenCreateUser_thenCreateUser() {
		//given
		UserCreationDto request = getAnyRequest();
		//when
		userService.createUser(request);
		//then
		Mockito.verify(userFactory, Mockito.times(1)).createUser(request);
	}

	private UserCreationDto getAnyRequest() {
		return new UserCreationDto("anyFistName", "anyLastName", LocalDate.now(),
				Gender.MALE, new Idul("SEBEV123"), new Email("dasd@qq.co"), "pwd", Role.CLIENT);
	}

	@Test
	void givenRequest_whenCreateUser_thenSaveUser() {
		//given
		UserCreationDto request = getAnyRequest();
		User anyUser = getAnyUser();
		Mockito.when(userFactory.createUser(request)).thenReturn(anyUser);
		//when
		userService.createUser(request);
		//then
		Mockito.verify(userRepository, Mockito.times(1)).save(anyUser);
	}

	private User getAnyUser() {
		Email email = new Email("dasd@qq.co");
		return new User(new LoginInfo(email, "pwd"),
				new Identification("anyFistName",
						"anyLastName", LocalDate.now(), Gender.MALE, new Idul("SEBEV123"),
						new ContactInfo(email, Language.EN), Role.CLIENT));
	}
}