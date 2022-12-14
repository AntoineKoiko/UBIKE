package ca.ulaval.glo4003.sulvlo.payment.infra;

import ca.ulaval.glo4003.sulvlo.account.domain.identification.Idul;

import java.util.List;

public interface InvoiceDtoDao {
    List<InvoiceInfraDto> findByIdul(Idul idul);

    void update(InvoiceInfraDto invoiceInfraDto);
}
