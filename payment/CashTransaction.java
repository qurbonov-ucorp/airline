package airline.payment;

import airline.enums.PaymentStatus;

/**
 * Handles cash payment at the counter.
 * Extends Payment – third concrete polymorphic subclass.
 */
public class CashTransaction extends Payment {
    private double cashTendered;

    public CashTransaction(double amount, double cashTendered) {
        super(amount);
        if (cashTendered < amount) {
            throw new IllegalArgumentException(
                    "Cash tendered ($" + cashTendered + ") is less than amount due ($" + amount + ").");
        }
        this.cashTendered = cashTendered;
    }

    // Getters
    public double getCashTendered() { return cashTendered; }
    public double getChange()       { return cashTendered - getAmount(); }

    /**
     * Processes an immediate cash payment at the counter.
     */
    @Override
    public boolean makeTransaction() {
        System.out.println("Processing cash payment of $" + getAmount()
                + ". Cash tendered: $" + cashTendered
                + ". Change due: $" + getChange() + "...");

        setStatus(PaymentStatus.COMPLETED);
        System.out.println("Cash transaction completed. Payment ID: " + getPaymentID());
        return true;
    }

    @Override
    public String toString() {
        return "CashTransaction{tendered=$" + cashTendered
                + ", change=$" + getChange()
                + ", " + super.toString() + "}";
    }
}
