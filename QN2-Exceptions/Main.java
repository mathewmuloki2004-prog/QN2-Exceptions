public class Main {
    public static void main(String[] args) {
        System.out.println("====================================================");
        System.out.println("QUESTION 2 - EXCEPTION HANDLING DEMONSTRATION");
        System.out.println("====================================================");
        System.out.println();

        System.out.println("=== Part (a): finally block behavior ===");
        System.out.println("Calling method that has try { return 10; } finally { ... }");
        int result = ExceptionDemo.returnValueDemo();
        System.out.println("Returned value: " + result);
        System.out.println("Explanation: The finally block always executes, even when");
        System.out.println("the try block has a return statement. The value 10 is saved");
        System.out.println("on the stack, finally runs (printing its message), then the");
        System.out.println("method returns the saved value 10.");
        System.out.println();

        System.out.println("=== Part (b): risky(0) and risky(2) ===");
        System.out.println("risky(0):");
        int val0 = ExceptionDemo.risky(0);
        System.out.println("  Prints: 'Caught: Zero encountered', 'Finally block executed for x = 0'");
        System.out.println("  Returns: " + val0);

        System.out.println("risky(2):");
        int val2 = ExceptionDemo.risky(2);
        System.out.println("  Prints: 'Finally block executed for x = 2'");
        System.out.println("  Returns: " + val2);
        System.out.println();

        System.out.println("=== Part (c): Custom Checked Exception ===");
        ExceptionDemo demo = new ExceptionDemo(5000);
        try {
            demo.withdraw(6000);
        } catch (InsufficientFundsException e) {
            System.out.println("Caught: " + e.getMessage());
        }
        System.out.println("Explanation: InsufficientFundsException extends Exception,");
        System.out.println("making it a CHECKED exception. The compiler forces the caller");
        System.out.println("to either catch or declare it. In contrast, unchecked exceptions");
        System.out.println("(RuntimeException subclasses) do not need explicit handling.");
        System.out.println();

        System.out.println("=== Part (d): try-with-resources ===");
        System.out.println("File read attempted using try-with-resources.");
        System.out.println("try (BufferedReader br = new BufferedReader(new FileReader(...)))");
        System.out.println("The resource is auto-closed when the try block exits,");
        System.out.println("even if an exception is thrown. No need for an explicit finally.");
        ExceptionDemo.tryWithResourcesExample();
        System.out.println();

        System.out.println("=== Key Concepts Demonstrated ===");
        System.out.println("- finally always executes, even after return");
        System.out.println("- Checked vs Unchecked exceptions");
        System.out.println("- Custom checked exception class");
        System.out.println("- try-with-resources for automatic resource management");
        System.out.println("====================================================");
    }
}
