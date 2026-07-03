import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class ExceptionDemo {

    private double balance;

    public ExceptionDemo(double balance) {
        this.balance = balance;
    }

    public void withdraw(double amount) throws InsufficientFundsException {
        if (amount > balance) {
            double shortfall = amount - balance;
            throw new InsufficientFundsException(
                "Cannot withdraw UGX " + String.format("%.2f", amount) +
                " because balance is only UGX " + String.format("%.2f", balance),
                shortfall
            );
        }
        balance -= amount;
        System.out.println("Withdrawal successful. New balance: UGX " + String.format("%.2f", balance));
    }

    public static int risky(int x) {
        try {
            if (x == 0) {
                throw new RuntimeException("Zero encountered");
            }
            if (x == 2) {
                return 42;
            }
            System.out.println("Inside try, x = " + x);
            return 10 / x;
        } catch (RuntimeException e) {
            System.out.println("Caught: " + e.getMessage());
            return -1;
        } finally {
            System.out.println("Finally block executed for x = " + x);
        }
    }

    public static void leakyExample() {
        BufferedReader reader = null;
        try {
            reader = new BufferedReader(new FileReader("test.txt"));
            String line = reader.readLine();
            System.out.println("Read: " + line);
        } catch (IOException e) {
            System.out.println("IO Error: " + e.getMessage());
        } finally {
            if (reader != null) {
                try {
                    reader.close();
                } catch (IOException e) {
                    System.out.println("Error closing: " + e.getMessage());
                }
            }
        }
    }

    public static void tryWithResourcesExample() {
        try (BufferedReader reader = new BufferedReader(new FileReader("test.txt"))) {
            String line = reader.readLine();
            System.out.println("Read: " + line);
        } catch (IOException e) {
            System.out.println("IO Error: " + e.getMessage());
        }
    }

    public static int returnValueDemo() {
        try {
            return 10;
        } finally {
            System.out.println("Finally runs even after return");
        }
    }

    public static void main(String[] args) {
        System.out.println("=== Part (a): Return value with finally ===");
        int val = returnValueDemo();
        System.out.println("Value returned: " + val);
        System.out.println("Explanation: 'finally' always executes, even after return. ");
        System.out.println("The returned value is 10 because the try block returns 10, ");
        System.out.println("then finally runs, then the method returns 10.");

        System.out.println();
        System.out.println("=== Part (b): risky(0) and risky(2) ===");
        System.out.println("Calling risky(0):");
        int r0 = risky(0);
        System.out.println("risky(0) returned: " + r0);

        System.out.println();
        System.out.println("Calling risky(2):");
        int r2 = risky(2);
        System.out.println("risky(2) returned: " + r2);

        System.out.println();
        System.out.println("=== Part (c): Custom Checked Exception ===");
        ExceptionDemo account = new ExceptionDemo(5000);
        try {
            account.withdraw(6000);
        } catch (InsufficientFundsException e) {
            System.out.println("Checked Exception caught: " + e.getMessage());
        }

        System.out.println();
        System.out.println("--- Checked vs Unchecked ---");
        System.out.println("Checked Exception: Checked at compile time, must be declared or caught.");
        System.out.println("Unchecked Exception: RuntimeException subclasses, not checked at compile.");
        System.out.println("InsufficientFundsException is checked (extends Exception).");

        System.out.println();
        System.out.println("=== Part (d): try-with-resources ===");
        System.out.println("Old style (leaky): uses finally block to close");
        System.out.println("New style (try-with-resources): auto-closes resources");
        System.out.println("Syntax: try (Resource r = new Resource()) { ... }");
        System.out.println("Resource must implement AutoCloseable.");
        tryWithResourcesExample();
    }
}
