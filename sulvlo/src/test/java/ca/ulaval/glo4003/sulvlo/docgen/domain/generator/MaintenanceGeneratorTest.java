package ca.ulaval.glo4003.sulvlo.docgen.domain.generator;

import ca.ulaval.glo4003.sulvlo.account.domain.AccountId;
import ca.ulaval.glo4003.sulvlo.account.domain.ContactInfo;
import ca.ulaval.glo4003.sulvlo.account.domain.Email;
import ca.ulaval.glo4003.sulvlo.account.domain.identification.Idul;
import ca.ulaval.glo4003.sulvlo.docgen.domain.ContactInfoRepository;
import ca.ulaval.glo4003.sulvlo.docgen.domain.Distributor;
import ca.ulaval.glo4003.sulvlo.docgen.domain.documents.AccActivationDocument;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.function.Executable;
import org.mockito.ArgumentCaptor;
import org.mockito.Mockito;

import java.util.Optional;

import static org.mockito.Mockito.mock;

class MaintenanceGeneratorTest {

    @Test
    void givenIdulWithNoContactInfo_whenGenerateMaintenanceDocument_thenExceptionIsThrown() {
        //then
        AccountId accountId = new AccountId(new Idul("ANCOU264"));

        Distributor distributor = mock(Distributor.class);
        ContactInfoRepository contactInfoRepository = mock(ContactInfoRepository.class);
        Mockito.when(contactInfoRepository.findByAccountId(accountId)).thenReturn(Optional.empty());

        MaintenanceGenerator maintenanceGenerator = new MaintenanceGenerator(distributor, contactInfoRepository);
        //when
        Executable generateAccActivationDocument =
                () -> maintenanceGenerator.generateMaintenanceDocument(accountId, "PEPS");
        //then
        Assertions.assertThrows(RuntimeException.class, generateAccActivationDocument);
    }

    @Test
    void givenIdulWithContactInfo_whenGenerateMaintenanceDocument_thenDistributeDocument() {
        //then
        AccountId accountId = new AccountId(new Idul("ANCOU264"));
        ContactInfo contactInfo = new ContactInfo(new Email("antoine.couacault.1@ulaval.ca"));

        Distributor distributor = mock(Distributor.class);
        ContactInfoRepository contactInfoRepository = mock(ContactInfoRepository.class);
        Mockito.when(contactInfoRepository.findByAccountId(accountId)).thenReturn(Optional.of(contactInfo));

        MaintenanceGenerator maintenanceGenerator = new MaintenanceGenerator(distributor, contactInfoRepository);
        //when
        maintenanceGenerator.generateMaintenanceDocument(accountId, "PEPS");
        //then
        ArgumentCaptor<AccActivationDocument> documentCaptor = ArgumentCaptor.forClass(AccActivationDocument.class);
        ArgumentCaptor<ContactInfo> contactInfoCaptor = ArgumentCaptor.forClass(ContactInfo.class);
        Mockito.verify(distributor)
                .distribute(documentCaptor.capture(), contactInfoCaptor.capture());
    }
}