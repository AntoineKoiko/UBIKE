package ca.ulaval.glo4003.sulvlo.docgen.domain.generator;

import ca.ulaval.glo4003.sulvlo.account.domain.AccountId;
import ca.ulaval.glo4003.sulvlo.account.domain.ContactInfo;
import ca.ulaval.glo4003.sulvlo.account.domain.Email;
import ca.ulaval.glo4003.sulvlo.account.domain.identification.Idul;
import ca.ulaval.glo4003.sulvlo.docgen.domain.ContactInfoRepository;
import ca.ulaval.glo4003.sulvlo.docgen.domain.Distributor;
import ca.ulaval.glo4003.sulvlo.docgen.domain.documents.AccActivationDocument;
import ca.ulaval.glo4003.sulvlo.term.domain.TermCode;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.api.function.Executable;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.mockito.Mockito.mock;

@ExtendWith(MockitoExtension.class)
class AccActivationGeneratorTest {

    @Test
    void givenIdulWithNoContactInfo_whenGenerateAccActivationDocument_thenExceptionIsThrown() {
       //then
        AccountId accountId = new AccountId(new Idul("ANCOU264"));

        Distributor distributor = mock(Distributor.class);
        ContactInfoRepository contactInfoRepository = mock(ContactInfoRepository.class);
        Mockito.when(contactInfoRepository.findByAccountId(accountId)).thenReturn(Optional.empty());

        AccActivationGenerator accActivationGenerator = new AccActivationGenerator(distributor, contactInfoRepository);
        //when
        Executable generateAccActivationDocument =
                () -> accActivationGenerator.generateAccActivationDocument(accountId, new TermCode("A2022"));
        //then
        Assertions.assertThrows(RuntimeException.class, generateAccActivationDocument);
    }
    
}