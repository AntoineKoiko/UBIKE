package ca.ulaval.glo4003.sulvlo.account.infra.memory;

import ca.ulaval.glo4003.locator.domain.annotation.Autowired;
import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.sulvlo.account.domain.Account;
import ca.ulaval.glo4003.sulvlo.account.domain.Credentials;
import ca.ulaval.glo4003.sulvlo.account.domain.LoginTokenFactory;
import ca.ulaval.glo4003.sulvlo.account.domain.identification.Identification;
import ca.ulaval.glo4003.sulvlo.account.infra.CredentialsDto;
import ca.ulaval.glo4003.sulvlo.account.infra.IdentificationDto;
@Component(uniqueName = "accountMemoryAssembler")
public class AccountMemoryAssembler {
    private final LoginTokenFactory loginTokenFactory;

    public AccountMemoryAssembler(@Autowired(uniqueName = "loginTokenFactory") LoginTokenFactory loginTokenFactory) {
        this.loginTokenFactory = loginTokenFactory;
    }

    public IdentificationDto toIdentificationDto(Account account){
        Identification identification = account.getIdentification();
        return new IdentificationDto(identification.getFirstName(), identification.getLastName(),
                identification.getGender(), identification.getContactInfo(), identification.getIdul(),
                identification.getRole(),identification.getBirthDate());
    }

    public CredentialsDto toCredentialDto(Account account) {
        Credentials credentials = account.getCredentials();
        return new CredentialsDto(account.getIdentification().getIdul(), credentials.getPassword(), credentials.getEmail(), credentials.generateToken());
    }

    public Account toAccount(IdentificationDto identificationDto, CredentialsDto credentialsDto) {
        return new Account(getIdentification(identificationDto), getCredentials(credentialsDto));
    }

    private Credentials getCredentials(CredentialsDto credentialsDto) {
        return new Credentials(credentialsDto.password(), credentialsDto.email(), loginTokenFactory,  credentialsDto.token());
    }

    private Identification getIdentification(IdentificationDto dto) {
        return new Identification(dto.firstName(), dto.lastName(), dto.birthDate(), dto.gender(), dto.idul(), dto.contactInfo(), dto.role());
    }
}
