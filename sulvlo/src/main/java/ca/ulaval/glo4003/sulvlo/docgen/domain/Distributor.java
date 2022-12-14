package ca.ulaval.glo4003.sulvlo.docgen.domain;


import ca.ulaval.glo4003.sulvlo.account.domain.ContactInfo;

public interface Distributor {
    void distribute(Document document, ContactInfo contactInfo);
}
