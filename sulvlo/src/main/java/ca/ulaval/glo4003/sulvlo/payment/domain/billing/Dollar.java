package ca.ulaval.glo4003.sulvlo.payment.domain.billing;

import com.google.common.base.Objects;

public class Dollar {
    private final float can;

    public Dollar(float can) {
        this.can = can;
    }

    public Dollar minus(Dollar dollar) {
        return new Dollar(getCan() - dollar.getCan());
    }

    public float getCan() {
        return can;
    }

    public boolean isZero() {
        return can == 0.00;
    }

    public Dollar plus(Dollar oldDollar) {
        return new Dollar(this.can + oldDollar.getCan());
    }

    public boolean greaterThan(Dollar otherDollar) {
        return this.can > otherDollar.getCan();
    }

    public String toStringCanDollar() {
        return can + " $";
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(can);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        final Dollar dollar = (Dollar) o;
        return Float.compare(dollar.can, can) == 0;
    }
}
