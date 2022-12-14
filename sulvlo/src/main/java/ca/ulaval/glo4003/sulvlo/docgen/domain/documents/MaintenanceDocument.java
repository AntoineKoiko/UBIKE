package ca.ulaval.glo4003.sulvlo.docgen.domain.documents;

import ca.ulaval.glo4003.sulvlo.account.domain.identification.Idul;
import ca.ulaval.glo4003.sulvlo.docgen.domain.Document;

public class MaintenanceDocument implements Document {
    private final Idul idul;
    private final String stationName;

    public MaintenanceDocument(Idul idul, String stationName) {
        this.idul = idul;
        this.stationName = stationName;
    }

    @Override
    public String toPrintable() {
        return "--MAINTENANCE NOTIFICATION--" + "\n" +
                "For: " + idul.getValue() + "\n" +
                "See station: " + stationName;
    }
}
