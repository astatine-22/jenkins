public class HelloJenkins {

    public static void main(String[] args) {
        HelloJenkins app = new HelloJenkins();
        app.printMessage();
        app.runTests();
    }

    public void printMessage() {
        System.out.println("Hello from Jenkins!");
        System.out.println("This is a simple Java application.");
    }

    public int add(int a, int b) {
        return a + b;
    }

    public int multiply(int a, int b) {
        return a * b;
    }

    public void runTests() {
        System.out.println("\n--- Running Tests ---");

        // Test 1: Addition
        int result1 = add(5, 3);
        if (result1 == 8) {
            System.out.println("✓ Test 1 Passed: add(5, 3) = " + result1);
        } else {
            System.out.println("✗ Test 1 Failed: Expected 8, got " + result1);
        }

        // Test 2: Multiplication
        int result2 = multiply(4, 6);
        if (result2 == 24) {
            System.out.println("✓ Test 2 Passed: multiply(4, 6) = " + result2);
        } else {
            System.out.println("✗ Test 2 Failed: Expected 24, got " + result2);
        }

        System.out.println("--- Tests Complete ---\n");
    }
}
