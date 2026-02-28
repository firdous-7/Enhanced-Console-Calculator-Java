import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        Calculator calculator = new Calculator();
        Converter converter = new Converter();

        while (true) {
            System.out.println("\n===== Enhanced Console Calculator =====");
            System.out.println("1. Addition");
            System.out.println("2. Subtraction");
            System.out.println("3. Multiplication");
            System.out.println("4. Division");
            System.out.println("5. Square Root");
            System.out.println("6. Power");
            System.out.println("7. Temperature Conversion");
            System.out.println("8. Currency Conversion");
            System.out.println("0. Exit");
            System.out.print("Choose option: ");

            try {
                int choice = scanner.nextInt();

                if (choice == 0) {
                    System.out.println("Exiting...");
                    break;
                }

                switch (choice) {

                    case 1:
                        System.out.print("Enter two numbers: ");
                        System.out.println("Result: " + calculator.add(scanner.nextDouble(), scanner.nextDouble()));
                        break;

                    case 2:
                        System.out.print("Enter two numbers: ");
                        System.out.println("Result: " + calculator.subtract(scanner.nextDouble(), scanner.nextDouble()));
                        break;

                    case 3:
                        System.out.print("Enter two numbers: ");
                        System.out.println("Result: " + calculator.multiply(scanner.nextDouble(), scanner.nextDouble()));
                        break;

                    case 4:
                        System.out.print("Enter two numbers: ");
                        System.out.println("Result: " + calculator.divide(scanner.nextDouble(), scanner.nextDouble()));
                        break;

                    case 5:
                        System.out.print("Enter number: ");
                        System.out.println("Result: " + calculator.squareRoot(scanner.nextDouble()));
                        break;

                    case 6:
                        System.out.print("Enter base and exponent: ");
                        System.out.println("Result: " + calculator.power(scanner.nextDouble(), scanner.nextDouble()));
                        break;

                    case 7:
                        System.out.println("1. Celsius to Fahrenheit");
                        System.out.println("2. Fahrenheit to Celsius");
                        int tempChoice = scanner.nextInt();
                        System.out.print("Enter value: ");
                        double temp = scanner.nextDouble();

                        if (tempChoice == 1)
                            System.out.println("Result: " + converter.celsiusToFahrenheit(temp));
                        else
                            System.out.println("Result: " + converter.fahrenheitToCelsius(temp));
                        break;

                    case 8:
                        System.out.println("1. INR to USD");
                        System.out.println("2. USD to INR");
                        int currencyChoice = scanner.nextInt();
                        System.out.print("Enter amount: ");
                        double amount = scanner.nextDouble();

                        if (currencyChoice == 1)
                            System.out.println("Result: " + converter.inrToUsd(amount));
                        else
                            System.out.println("Result: " + converter.usdToInr(amount));
                        break;

                    default:
                        System.out.println("Invalid choice.");
                }

            } catch (InputMismatchException e) {
                System.out.println("Invalid input! Please enter numbers only.");
                scanner.next();
            } catch (ArithmeticException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }

        scanner.close();
    }
}
