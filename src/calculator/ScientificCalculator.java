
package calculator;

import java.util.Scanner;

public class ScientificCalculator {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int choice;
        double a, result;

        do {
            System.out.println("\n===== SCIENTIFIC CALCULATOR =====");
            System.out.println("1. Addition");
            System.out.println("2. Subtraction");
            System.out.println("3. Multiplication");
            System.out.println("4. Division");
            System.out.println("5. Square Root");
            System.out.println("6. Power");
            System.out.println("7. Sine");
            System.out.println("8. Cosine");
            System.out.println("9. Tangent");
            System.out.println("10. Logarithm");
            System.out.println("11. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter two numbers: ");
                    a = sc.nextDouble();
                    double b = sc.nextDouble();
                    result = a + b;
                    System.out.println("Result = " + result);
                    break;

                case 2:
                    System.out.print("Enter two numbers: ");
                    a = sc.nextDouble();
                    b = sc.nextDouble();
                    result = a - b;
                    System.out.println("Result = " + result);
                    break;

                case 3:
                    System.out.print("Enter two numbers: ");
                    a = sc.nextDouble();
                    b = sc.nextDouble();
                    result = a * b;
                    System.out.println("Result = " + result);
                    break;

                case 4:
                    System.out.print("Enter two numbers: ");
                    a = sc.nextDouble();
                    b = sc.nextDouble();

                    if (b == 0) {
                        System.out.println("Cannot divide by zero!");
                    } else {
                        result = a / b;
                        System.out.println("Result = " + result);
                    }
                    break;

                case 5:
                    System.out.print("Enter a number: ");
                    a = sc.nextDouble();

                    if (a < 0) {
                        System.out.println("Invalid input!");
                    } else {
                        System.out.println("Square Root = " + Math.sqrt(a));
                    }
                    break;

                case 6:
                    System.out.print("Enter base and exponent: ");
                    a = sc.nextDouble();
                    b = sc.nextDouble();
                    System.out.println("Power = " + Math.pow(a, b));
                    break;

                case 7:
                    System.out.print("Enter angle in degrees: ");
                    a = sc.nextDouble();
                    System.out.println("Sine = " + Math.sin(Math.toRadians(a)));
                    break;

                case 8:
                    System.out.print("Enter angle in degrees: ");
                    a = sc.nextDouble();
                    System.out.println("Cosine = " + Math.cos(Math.toRadians(a)));
                    break;

                case 9:
                    System.out.print("Enter angle in degrees: ");
                    a = sc.nextDouble();
                    System.out.println("Tangent = " + Math.tan(Math.toRadians(a)));
                    break;

                case 10:
                    System.out.print("Enter a positive number: ");
                    a = sc.nextDouble();

                    if (a <= 0) {
                        System.out.println("Invalid input!");
                    } else {
                        System.out.println("Logarithm = " + Math.log(a));
                    }
                    break;

                case 11:
                    System.out.println("Thank you!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 11);

        sc.close();
    }
}
