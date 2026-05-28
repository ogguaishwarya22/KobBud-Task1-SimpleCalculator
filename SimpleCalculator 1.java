import java.util.Scanner;

public class SimpleCalculator {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        double num1, num2, result;
        int choice;

        System.out.println("===== SIMPLE CALCULATOR =====");

        while (true) {

            // Menu
            System.out.println("\nChoose Operation:");
            System.out.println("1. Addition");
            System.out.println("2. Subtraction");
            System.out.println("3. Multiplication");
            System.out.println("4. Division");
            System.out.println("5. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            // Exit option
            if (choice == 5) {
                System.out.println("Calculator Closed Successfully!");
                break;
            }

            // Input numbers
            System.out.print("Enter first number: ");
            num1 = sc.nextDouble();

            System.out.print("Enter second number: ");
            num2 = sc.nextDouble();

            // Switch case
            switch (choice) {

                case 1:
                    result = num1 + num2;
                    System.out.println("Addition = " + result);
                    break;

                case 2:
                    result = num1 - num2;
                    System.out.println("Subtraction = " + result);
                    break;

                case 3:
                    result = num1 * num2;
                    System.out.println("Multiplication = " + result);
                    break;

                case 4:
                    if (num2 != 0) {
                        result = num1 / num2;
                        System.out.println("Division = " + result);
                    } else {
                        System.out.println("Error! Cannot divide by zero.");
                    }
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }
        }

        sc.close();
    }
}