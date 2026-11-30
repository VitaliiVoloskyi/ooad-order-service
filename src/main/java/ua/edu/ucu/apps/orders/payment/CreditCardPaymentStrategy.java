package ua.edu.ucu.apps.orders.payment;

/** Pays by a 16-digit card number (spaces allowed) that passes the Luhn check; counts what was charged. */
public class CreditCardPaymentStrategy implements Payment {
    private final String cardNumber;
    private double charged;

    public CreditCardPaymentStrategy(String cardNumber) {
        this.cardNumber = cardNumber == null ? null : cardNumber.replace(" ", "");
    }

    @Override
    public boolean pay(double amount) {
        if (amount <= 0 || !isValid(cardNumber)) {
            return false;
        }
        charged += amount;
        return true;
    }

    public double getCharged() {
        return charged;
    }

    static boolean isValid(String digits) {
        if (digits == null || !digits.matches("\\d{16}")) {
            return false;
        }
        int sum = 0;
        for (int i = 0; i < digits.length(); i++) {
            int d = digits.charAt(digits.length() - 1 - i) - '0';
            if (i % 2 == 1) {
                d *= 2;
                if (d > 9) {
                    d -= 9;
                }
            }
            sum += d;
        }
        return sum % 10 == 0;
    }
}
