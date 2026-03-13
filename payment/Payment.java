package airline.payment;

import airline.enums.PaymentStatus;

/**
 * Abstract base class for all payment types.
 * Polymorphism: each subclass implements makeTransaction() differently.
 */
public abstract class Payment {
    private int           paymentID;
    private double        amount;
    private PaymentStatus status;

    private static int idCounter = 1000;

    public Payment(double amount) {
        this.paymentID = ++idCounter;
        this.amount    = amount;
        this.status    = PaymentStatus.PENDING;
    }

    // Getters
    public int           getPaymentID() { return paymentID; }
    public double        getAmount()    { return amount; }
    public PaymentStatus getStatus()    { return status; }

    // Setters
    protected void setStatus(PaymentStatus status) { this.status = status; }

    /**
     * Processes the transaction. Each payment type handles this differently.
     * This is the key polymorphic method.
     *
     * @return true if payment succeeded
     */
    public abstract boolean makeTransaction();

    /**
     * Issues a refund for this payment.
     *
     * @return true if refund was successful
     */
    public boolean refund() {
        if (status == PaymentStatus.SETTLED || status == PaymentStatus.COMPLETED) {
            status = PaymentStatus.REFUNDED;
            System.out.println("Refund of $" + amount + " issued for payment #" + paymentID);
            return true;
        }
        System.out.println("Cannot refund payment in state: " + status);
        return false;
    }

    @Override
    public String toString() {
        return getClass().getSimpleName()
                + "{id=" + paymentID + ", amount=$" + amount + ", status=" + status + "}";
    }
}
