package ca.ulaval.glo4003.sulvlo.payment.infra;

import java.util.List;

public interface InvoiceDtoDao {
	List<InvoiceInfraDto> findByAccountUniqueId(String accountUniqueId);

	void update(InvoiceInfraDto invoiceInfraDto);
}
