package za.co.wethimkcode;

import java.util.Objects;

public class Money implements Comparable<Money>
{
    public static final Money ZERO = new Money(0);

    private long amountInCents;

    public Money(long amountInCents) {
        this.amountInCents = amountInCents;
    }

    public Money add(Money other) {
        return new Money(this.amountInCents + other.amountInCents);
    }

    public Money subtract(Money other) {
        return new Money(this.amountInCents - other.amountInCents);
    }

    @Override
    public boolean equals(Object mm) {
        if (this == mm) return true;
        if (!(mm instanceof Money)) return false;
        Money money = (Money) mm;
        return amountInCents == money.amountInCents;
    }

    @Override
    public int hashCode() {
        return Objects.hash(amountInCents);
    }


    @Override
    public int compareTo(Money money) {
        return Long.compare(this.amountInCents, money.amountInCents) ;
    }

    public String formattedAsRands() {
        long cents = Math.abs(amountInCents % 100);
        long rands = amountInCents / 100;

        //return "R" + String.valueOf(rands) + "." + String.valueOf(cents);
        return String.format("R%d.%02d", rands, cents);
    }

    @Override
    public String toString() {
        return formattedAsRands();
    }

    // TODO
}