package ca.ulaval.glo4003.sulvlo.account.domain;

import ca.ulaval.glo4003.sulvlo.account.domain.identification.Idul;
import com.google.common.base.Objects;

import java.util.Optional;

public class AccountId {
	private final String uniqueId;
	private final Optional<Idul> idul;

	public AccountId(String accoundId) {
		if (Idul.isValidIdul(accoundId)) {
			try {
				idul = Optional.of(new Idul(accoundId));
			} catch (AccountException e) {
				throw new RuntimeException(e);
			}
		} else {
			this.idul = Optional.empty();
		}
		this.uniqueId = accoundId;
	}

	public AccountId(Idul idul) {
		this.idul = Optional.of(idul);
		this.uniqueId = idul.getValue();
	}

	public AccountId(String uniqueId, Optional<Idul> idul) {
		this.uniqueId = uniqueId;
		this.idul = idul;
	}

	public String getUniqueId() {
		return uniqueId;
	}

	public Optional<Idul> getIdul() {
		return idul;
	}

	@Override
	public int hashCode() {
		return Objects.hashCode(uniqueId);
	}

	@Override
	public boolean equals(Object o) {
		if (this == o) {
			return true;
		}
		if (!(o instanceof final AccountId accountId)) {
			return false;
		}
		return Objects.equal(uniqueId, accountId.uniqueId);
	}
}
