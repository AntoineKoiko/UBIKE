package ca.ulaval.glo4003.sulvlo.docgen.domain.documents;

import ca.ulaval.glo4003.sulvlo.account.domain.AccountException;
import ca.ulaval.glo4003.sulvlo.account.domain.identification.Idul;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class MaintenanceDocumentTest {

	@Test
	void givenValidIdulAndValidStationName_whenGetToPrintableFormat_thenGetStringWithIdulAndStationNameCorrespondingToMaintenance()
			throws AccountException {
		//given
		Idul idul = new Idul("ANCOU264");
		String stationName = "Le PEPS";
		MaintenanceDocument maintenanceDocument = new MaintenanceDocument(idul, stationName);
		//when
		String printableFormat = maintenanceDocument.toPrintable();
		//tehn
		String expectedPrintable = "--MAINTENANCE NOTIFICATION--" + "\n" +
				"For: " + idul.getValue() + "\n" +
				"See station: " + stationName;
		Assertions.assertEquals(expectedPrintable, printableFormat);
	}
}