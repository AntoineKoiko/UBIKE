package ca.ulaval.glo4003.bike.domain.pass;

import ca.ulaval.glo4003.bike.domain.trip.Trip;
import ca.ulaval.glo4003.order.domain.BillingType;
import ca.ulaval.glo4003.order.domain.Dollar;
import ca.ulaval.glo4003.order.domain.Invoice;
import ca.ulaval.glo4003.order.domain.Sum;
import ca.ulaval.glo4003.term.domain.Term;
import ca.ulaval.glo4003.user.domain.Identification;
import ca.ulaval.glo4003.user.domain.LoginInfo;
import ca.ulaval.glo4003.user.domain.User;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;

@ExtendWith(MockitoExtension.class)
class ClientPassTest {
	private final BillingType anyBillingType = BillingType.AFTER_EACH_USE;
	private final Integer anyMinutesDuration = 10;
	private final Frequency anyFrequency = Frequency.UNLIMITED;
	private final User anyUser = new User(Mockito.mock(LoginInfo.class), Mockito.mock(Identification.class));
	@Mock
	private Term anyTerm;
	@Mock
	private InvoiceFactory anyInvoiceFactory;
	private List<Invoice> anyInvoices;
	private ClientPass clientPass;

	@BeforeEach
	void setUp() {
		anyInvoices = new ArrayList<>();
		clientPass = new ClientPass(anyUser, anyTerm, anyMinutesDuration, anyFrequency, anyBillingType, anyInvoices,
				anyInvoiceFactory);
	}

	@Test
	void givenNotActiveTerm_whenCanBeUsed_thenCannotBeUsed() {
		//given
		Mockito.when(anyTerm.isActive()).thenReturn(false);
		//when
		boolean canBeUsed = clientPass.canBeUsed();
		//then
		Assertions.assertFalse(canBeUsed);
	}


	@Test
	void givenActiveTerm_whenCanBeUsed_thenCanBeUsed() {
		//given
		Mockito.when(anyTerm.isActive()).thenReturn(true);
		//when
		boolean canBeUsed = clientPass.canBeUsed();
		//then
		Assertions.assertTrue(canBeUsed);
	}

	@Test
	void givenActiveTermAndAnyInvoiceMustBePayed_whenCanBeUsed_thenCannotBeUsed() {
		//given
		Mockito.lenient().when(anyTerm.isActive()).thenReturn(true);
		anyInvoices.add(createMustBePayedInvoice(new Dollar(1)));
		//when
		boolean canBeUsed = clientPass.canBeUsed();
		//then
		Assertions.assertFalse(canBeUsed);
	}

	private Invoice createMustBePayedInvoice(Dollar dueAmount) {
		return new Invoice(LocalDate.now(), new Sum(dueAmount));
	}

	@Test
	void givenSameAmountToPay_whenPay_thenNothingLeftInSum() {
		//given
		int amount = 20;
		Sum sum = new Sum(new Dollar(amount));
		anyInvoices.add(createMustBePayedInvoice(new Dollar(amount)));
		//when
		clientPass.pay(sum);
		//then
		Assertions.assertTrue(sum.isZero());
	}

	@Test
	void givenInvoices_whenComputePrice_thenSumPrices() {
		//given
		int amount = 20;
		anyInvoices.add(createMustBePayedInvoice(new Dollar(amount)));
		//when
		Dollar computePrice = clientPass.computePrice();
		//then
		Assertions.assertEquals(amount, computePrice.getCan());
	}

	@Test
	void givenInvoiceMustNotBePayed_whenComputeMinimumPrice_then0() {
		//given
		anyInvoices.add(createMustNotBePayedInvoice());
		//when
		Dollar computePrice = clientPass.computeMinimumPrice();
		//then
		Assertions.assertEquals(0, computePrice.getCan());
	}

	private Invoice createMustNotBePayedInvoice() {
		return new Invoice(LocalDate.now(), new Sum(new Dollar(0)));
	}

	@Test
	void givenTrip_whenUse_thenComputePriceInInvoice() {
		//given
		Trip trip = Mockito.mock(Trip.class);
		long tripSeconds = 60 * 17 + 39;
		Mockito.when(trip.computeInteractionTime(ChronoUnit.SECONDS)).thenReturn(tripSeconds);
		//when
		clientPass.use(trip);
		//then
		ArgumentCaptor<Dollar> dollarArgumentCaptor = ArgumentCaptor.forClass(Dollar.class);
		Mockito.verify(anyInvoiceFactory, Mockito.times(1))
				.createInvoice(Mockito.eq(anyBillingType), dollarArgumentCaptor.capture());
		Assertions.assertEquals(0.05 * 8, ((double) Math.round(dollarArgumentCaptor.getValue().getCan() * 100)) / 100);
	}


}