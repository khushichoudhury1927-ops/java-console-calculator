import java.util.Scanner;
public class Calculator {

    public static double add(double a, double b) {
        return a + b;
    }

    public static double subtract(double a, double b) {
        return a - b;
    }

    public static double multiply(double a, double b) {
        return a * b;
    }

    public static double divide(double a, double b) {
        if (b == 0) {
            throw new ArithmeticException("Cannot divide by zero.");
        }
        return a / b;
    }

    private static void showMenu() {
        System.out.println("\n==============================");
        System.out.println("       Console Calculator     ");
        System.out.println("==============================");
        System.out.println("  1. Addition");
        System.out.println("  2. Subtraction");
        System.out.println("  3. Multiplication");
        System.out.println("  4. Division");
        System.out.println("  5. Exit");
        System.out.println("==============================");
        System.out.print("Choose an option: ");
    }

    private static double getNumber(Scanner sc, String prompt) {
        while (true) {
            System.out.print(prompt);
            if (sc.hasNextDouble()) {
                double num = sc.nextDouble();
                sc.nextLine();
                return num;
            }
            System.out.println("That doesn't look like a number, try again.");
            sc.nextLine();
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Hi! Let's do some math.");

        while (true) {
            showMenu();

            String input = scanner.nextLine().trim();
            int choice;

            try {
                choice = Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Please pick a number from 1 to 5.");
                continue;
            }

            if (choice == 5) {
                System.out.println("Bye! See you next time.");
                break;
            }

            if (choice < 1 || choice > 4) {
                System.out.println("Invalid option. Pick something between 1 and 5.");
                continue;
            }

            double a = getNumber(scanner, "\nFirst number: ");
            double b = getNumber(scanner, "Second number: ");

            try {
                double result = switch (choice) {
                    case 1 -> add(a, b);
                    case 2 -> subtract(a, b);
                    case 3 -> multiply(a, b);
                    case 4 -> divide(a, b);
                    default -> throw new IllegalStateException("Unexpected choice.");
                };

                String[] ops = { "", "+", "-", "x", "/" };
                System.out.printf("%n  %s %s %s = %s%n", a, ops[choice], b, result);

            } catch (ArithmeticException e) {
                System.out.println("Oops! " + e.getMessage());
            }
        }

        scanner.close();
    }
}
