package airline.payment;

import airline.enums.PaymentStatus;

/**
 * Handles payment via bank check.
 * Extends Payment – another concrete polymorphic subclass.
 */
public class CheckTransaction extends Payment {
    private String bankName;
    private String checkNumber;

    public CheckTransaction(double amount, String bankName, String checkNumber) {
        super(amount);
        this.bankName     = bankName;
        this.checkNumber  = checkNumber;
    }

    // Getters
    public String getBankName()    { return bankName; }
    public String getCheckNumber() { return checkNumber; }

    /**
     * Simulates check clearance (takes longer than card payments).
     */
    @Override
    public boolean makeTransaction() {
        System.out.println("Processing check #" + checkNumber
                + " from " + bankName + " for $" + getAmount() + "...");

        // Checks go through a clearing process – mark as SETTLING first
        setStatus(PaymentStatus.SETTLING);
        System.out.println("Check submitted for clearing. Will settle in 2-3 business days.");

        // Simulate eventual settlement
        setStatus(PaymentStatus.SETTLED);
        System.out.println("Check transaction settled. Payment ID: " + getPaymentID());
        return true;
    }

    @Override
    public String toString() {
        return "CheckTransaction{bank='" + bankName + "', check='" + checkNumber
                + "', " + super.toString() + "}";
    }
}
