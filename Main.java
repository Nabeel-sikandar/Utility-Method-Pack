import java.util.Scanner;

public class Main {
    // Main method to demonstrate all utility methods
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean continueProgram = true;

        System.out.println("=== UTILITY METHOD PACK DEMONSTRATION ===\n");

        while (continueProgram) {
            System.out.println("Choose an operation:");
            System.out.println("1. Addition");
            System.out.println("2. Subtraction");
            System.out.println("3. Multiplication");
            System.out.println("4. Division");
            System.out.println("5. Maximum of Three");
            System.out.println("6. Prime Check");
            System.out.println("7. Exit");
            System.out.print("Enter your choice (1-7): ");

            int choice = scanner.nextInt();
            System.out.println();

            switch (choice) {
                case 1:
                    demonstrateAddition(scanner);
                    break;
                case 2:
                    demonstrateSubtraction(scanner);
                    break;
                case 3:
                    demonstrateMultiplication(scanner);
                    break;
                case 4:
                    demonstrateDivision(scanner);
                    break;
                case 5:
                    demonstrateMaxOfThree(scanner);
                    break;
                case 6:
                    demonstratePrimeCheck(scanner);
                    break;
                case 7:
                    continueProgram = false;
                    System.out.println("Thank you for using Utility Method Pack!");
                    break;
                default:
                    System.out.println("Invalid choice! Please enter a number between 1-7.");
            }

            if (continueProgram) {
                System.out.println("\n" + "=".repeat(50) + "\n");
            }
        }

        scanner.close();
    }

    private static void demonstrateAddition(Scanner scanner) {
        System.out.println("--- ADDITION ---");
        System.out.print("Enter first number: ");
        int a = scanner.nextInt();
        System.out.print("Enter second number: ");
        int b = scanner.nextInt();

        int result = UtilityMethods.add(a, b);
        System.out.println("Result: " + a + " + " + b + " = " + result);
    }

    private static void demonstrateSubtraction(Scanner scanner) {
        System.out.println("--- SUBTRACTION ---");
        System.out.print("Enter first number: ");
        int a = scanner.nextInt();
        System.out.print("Enter second number: ");
        int b = scanner.nextInt();

        int result = UtilityMethods.subtract(a, b);
        System.out.println("Result: " + a + " - " + b + " = " + result);
    }

    private static void demonstrateMultiplication(Scanner scanner) {
        System.out.println("--- MULTIPLICATION ---");
        System.out.print("Enter first number: ");
        int a = scanner.nextInt();
        System.out.print("Enter second number: ");
        int b = scanner.nextInt();

        long result = UtilityMethods.multiply(a, b);
        System.out.println("Result: " + a + " × " + b + " = " + result);
    }

    private static void demonstrateDivision(Scanner scanner) {
        System.out.println("--- DIVISION ---");
        System.out.print("Enter dividend: ");
        int a = scanner.nextInt();
        System.out.print("Enter divisor: ");
        int b = scanner.nextInt();

        try {
            double result = UtilityMethods.divide(a, b);
            System.out.printf("Result: %d ÷ %d = %.4f%n", a, b, result);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void demonstrateMaxOfThree(Scanner scanner) {
        System.out.println("--- MAXIMUM OF THREE ---");
        System.out.print("Enter first number: ");
        int a = scanner.nextInt();
        System.out.print("Enter second number: ");
        int b = scanner.nextInt();
        System.out.print("Enter third number: ");
        int c = scanner.nextInt();

        int result = UtilityMethods.maxOfThree(a, b, c);
        System.out.println("Maximum of " + a + ", " + b + ", and " + c + " is: " + result);
    }

    private static void demonstratePrimeCheck(Scanner scanner) {
        System.out.println("--- PRIME CHECK ---");
        System.out.print("Enter a number to check if it's prime: ");
        int n = scanner.nextInt();

        boolean result = UtilityMethods.isPrime(n);
        if (result) {
            System.out.println(n + " is a PRIME number.");
        } else {
            System.out.println(n + " is NOT a prime number.");
        }

        // Show some context for small numbers
        if (n > 1 && n <= 20) {
            System.out.print("Prime numbers up to 20: ");
            for (int i = 2; i <= 20; i++) {
                if (UtilityMethods.isPrime(i)) {
                    System.out.print(i + " ");
                }
            }
            System.out.println();
        }
    }
}