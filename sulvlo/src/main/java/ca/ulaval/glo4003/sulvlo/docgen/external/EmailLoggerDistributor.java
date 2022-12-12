package ca.ulaval.glo4003.sulvlo.docgen.external;

import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.sulvlo.account.domain.ContactInfo;
import ca.ulaval.glo4003.sulvlo.docgen.domain.Distributor;
import ca.ulaval.glo4003.sulvlo.docgen.domain.Document;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Component(uniqueName = "distributor")
public class EmailLoggerDistributor implements Distributor {
    private static final Logger LOGGER = LoggerFactory.getLogger(EmailLoggerDistributor.class);

    @Override
    public void distribute(Document document, ContactInfo contactInfo) {
        LOGGER.info("SENDING EMAIL TO:" +
                contactInfo.getEmail().toString() +
                "\n" +
                document.toPrintable());
    }
}
