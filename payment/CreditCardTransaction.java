package airline.payment;

import airline.enums.PaymentStatus;

/**
 * Handles payment via credit card.
 * Extends Payment – demonstrates runtime polymorphism.
 */
public class CreditCardTransaction extends Payment {
    private String nameOnCard;
    private String cardNumber;      // last 4 digits stored only
    private String expiryDate;

    public CreditCardTransaction(double amount, String nameOnCard,
                                 String cardNumber, String expiryDate) {
        super(amount);
        this.nameOnCard  = nameOnCard;
        this.cardNumber  = cardNumber;
        this.expiryDate  = expiryDate;
    }

    // Getters
    public String getNameOnCard() { return nameOnCard; }
    public String getCardNumber() { return cardNumber; }
    public String getExpiryDate() { return expiryDate; }

    /**
     * Simulates a credit-card charge.
     * A real implementation would call a payment gateway API.
     */
    @Override
    public boolean makeTransaction() {
        System.out.println("Processing credit card payment of $" + getAmount()
                + " for " + nameOnCard + " (card ending " + last4() + ")...");

        // Simulate approval (always succeeds in demo)
        setStatus(PaymentStatus.COMPLETED);
        System.out.println("Credit card transaction approved. Payment ID: " + getPaymentID());
        return true;
    }

    private String last4() {
        if (cardNumber == null || cardNumber.length() < 4) return "****";
        return cardNumber.substring(cardNumber.length() - 4);
    }

    @Override
    public String toString() {
        return "CreditCardTransaction{card=****" + last4()
                + ", " + super.toString() + "}";
    }
}
