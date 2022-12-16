package ca.ulaval.glo4003.sulvlo.docgen.domain.generator;

import ca.ulaval.glo4003.sulvlo.account.domain.AccountException;
import ca.ulaval.glo4003.sulvlo.account.domain.AccountId;
import ca.ulaval.glo4003.sulvlo.account.domain.ContactInfo;
import ca.ulaval.glo4003.sulvlo.account.domain.Email;
import ca.ulaval.glo4003.sulvlo.docgen.domain.ContactInfoRepository;
import ca.ulaval.glo4003.sulvlo.docgen.domain.Distributor;
import ca.ulaval.glo4003.sulvlo.docgen.domain.documents.AccActivationDocument;
import ca.ulaval.glo4003.sulvlo.payment.domain.billing.Dollar;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.function.Executable;
import org.mockito.ArgumentCaptor;
import org.mockito.Mockito;

import java.util.Optional;

import static ca.ulaval.glo4003.sulvlo.account.domain.AccountValidDataHelper.getAccountId;
import static org.mockito.Mockito.mock;

class ReceiptGeneratorTest {

	@Test
	void givenIdulWithNoContactInfo_whenGenerateReceiptDocument_thenExceptionIsThrown() {
		//then
		AccountId accountId = getAccountId();

		Distributor distributor = mock(Distributor.class);
		ContactInfoRepository contactInfoRepository = mock(ContactInfoRepository.class);
		Mockito.when(contactInfoRepository.findByAccountId(accountId)).thenReturn(Optional.empty());

		ReceiptGenerator receiptGenerator = new ReceiptGenerator(distributor, contactInfoRepository);
		//when
		Executable generateAccActivationDocument =
				() -> receiptGenerator.generateReceiptDocument(accountId, new Dollar(42.0f));
		//then
		Assertions.assertThrows(RuntimeException.class, generateAccActivationDocument);
	}

	@Test
	void givenIdulWithContactInfo_whenGenerateReceiptDocument_thenDistributeDocument() throws AccountException {
		//then
		AccountId accountId = getAccountId();
		ContactInfo contactInfo = new ContactInfo(new Email("antoine.couacault.1@ulaval.ca"));

		Distributor distributor = mock(Distributor.class);
		ContactInfoRepository contactInfoRepository = mock(ContactInfoRepository.class);
		Mockito.when(contactInfoRepository.findByAccountId(accountId)).thenReturn(Optional.of(contactInfo));

		ReceiptGenerator receiptGenerator = new ReceiptGenerator(distributor, contactInfoRepository);
		//when
		receiptGenerator.generateReceiptDocument(accountId, new Dollar(42.0f));
		//then
		ArgumentCaptor<AccActivationDocument> documentCaptor = ArgumentCaptor.forClass(AccActivationDocument.class);
		ArgumentCaptor<ContactInfo> contactInfoCaptor = ArgumentCaptor.forClass(ContactInfo.class);
		Mockito.verify(distributor)
				.distribute(documentCaptor.capture(), contactInfoCaptor.capture());
	}
}