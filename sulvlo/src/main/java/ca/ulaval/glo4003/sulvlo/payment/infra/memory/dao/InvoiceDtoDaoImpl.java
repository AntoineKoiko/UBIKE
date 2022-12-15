package ca.ulaval.glo4003.sulvlo.payment.infra.memory.dao;

import ca.ulaval.glo4003.locator.domain.annotation.Autowired;
import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.sulvlo.account.domain.identification.Idul;
import ca.ulaval.glo4003.sulvlo.payment.infra.InvoiceDtoDao;
import ca.ulaval.glo4003.sulvlo.payment.infra.InvoiceInfraDto;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Component(uniqueName = "invoiceDtoDao")
public class InvoiceDtoDaoImpl implements InvoiceDtoDao {
	private final List<InvoiceInfraDto> invoiceInfraDtos;

	public InvoiceDtoDaoImpl(@Autowired(uniqueName = "invoiceInfraDtos") List<InvoiceInfraDto> invoiceInfraDtos) {
		this.invoiceInfraDtos = invoiceInfraDtos;
	}

	@Override
	public List<InvoiceInfraDto> findByIdul(Idul idul) {
		return invoiceInfraDtos.stream()
				.filter(invoiceInfraDto -> invoiceInfraDto.idul().equals(idul)).collect(Collectors.toList());
	}

	@Override
	public void update(InvoiceInfraDto invoiceInfraDto) {
		findByInvoiceNumber(invoiceInfraDto.invoiceNumber()).ifPresent(invoiceInfraDtos::remove);
		invoiceInfraDtos.add(invoiceInfraDto);
	}

	private Optional<InvoiceInfraDto> findByInvoiceNumber(String invoiceNumber) {
		return invoiceInfraDtos.stream()
				.filter(invoiceInfraDto -> invoiceInfraDto.invoiceNumber().equals(invoiceNumber))
				.findFirst();
	}
}
