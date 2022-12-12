package ca.ulaval.glo4003.sulvlo.docgen.domain.generator;

import ca.ulaval.glo4003.locator.domain.annotation.Autowired;
import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.sulvlo.account.domain.ContactInfo;
import ca.ulaval.glo4003.sulvlo.account.domain.identification.Idul;
import ca.ulaval.glo4003.sulvlo.docgen.domain.ContactInfoRepository;
import ca.ulaval.glo4003.sulvlo.docgen.domain.Distributor;
import ca.ulaval.glo4003.sulvlo.docgen.domain.documents.BikeActivationDocument;

@Component(uniqueName = "bikeActivationGenerator")
public class BikeActivationGenerator {
    private final Distributor distributor;
    private final ContactInfoRepository contactInfoRepository;

    public BikeActivationGenerator(@Autowired(uniqueName = "distributor") Distributor distributor,
                                   @Autowired(uniqueName = "contactInfoRepository") ContactInfoRepository contactInfoRepository) {
        this.distributor = distributor;
        this.contactInfoRepository = contactInfoRepository;
    }

    public void generateBikeActivationDocument(Idul idul, String tokenNumber) {
        ContactInfo contactInfo = contactInfoRepository.findByIdul(idul)
                .orElseThrow(() -> new RuntimeException("Could not find contact info for Idul"));
        distributor.distribute(new BikeActivationDocument(idul, tokenNumber), contactInfo);
    }
}
