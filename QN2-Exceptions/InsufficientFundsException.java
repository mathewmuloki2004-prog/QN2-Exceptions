public class InsufficientFundsException extends Exception {
    public InsufficientFundsException(String message) {
        super(message);
    }

    public InsufficientFundsException(String message, double shortfall) {
        super(message + " Shortfall: UGX " + String.format("%.2f", shortfall));
    }
}
