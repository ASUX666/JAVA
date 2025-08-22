import java.util.Scanner;

public class Calculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double result = 0;
        boolean running = true;

        System.out.println("Simple Java Calculator");
        System.out.println("Available operations: +, -, *, /, %, ^, sqrt, sin, cos, tan, log, exit");

        while (running) {
            System.out.print("\nEnter operation: ");
            String op = sc.next();

            if (op.equalsIgnoreCase("exit")) {
                running = false;
                System.out.println("Calculator exited.");
                break;
            }

            double a = 0, b = 0;
            switch (op) {
                case "+":
                    System.out.print("Enter first number: ");
                    a = sc.nextDouble();
                    System.out.print("Enter second number: ");
                    b = sc.nextDouble();
                    result = a + b;
                    break;
                case "-":
                    System.out.print("Enter first number: ");
                    a = sc.nextDouble();
                    System.out.print("Enter second number: ");
                    b = sc.nextDouble();
                    result = a - b;
                    break;
                case "*":
                    System.out.print("Enter first number: ");
                    a = sc.nextDouble();
                    System.out.print("Enter second number: ");
                    b = sc.nextDouble();
                    result = a * b;
                    break;
                case "/":
                    System.out.print("Enter numerator: ");
                    a = sc.nextDouble();
                    System.out.print("Enter denominator: ");
                    b = sc.nextDouble();
                    if (b == 0) {
                        System.out.println("Error: Division by zero.");
                        continue;
                    }
                    result = a / b;
                    break;
                case "%":
                    System.out.print("Enter first number: ");
                    a = sc.nextDouble();
                    System.out.print("Enter second number: ");
                    b = sc.nextDouble();
                    result = a % b;
                    break;
                case "^":
                    System.out.print("Enter base: ");
                    a = sc.nextDouble();
                    System.out.print("Enter exponent: ");
                    b = sc.nextDouble();
                    result = Math.pow(a, b);
                    break;
                case "sqrt":
                    System.out.print("Enter number: ");
                    a = sc.nextDouble();
                    if (a < 0) {
                        System.out.println("Error: Negative input for square root.");
                        continue;
                    }
                    result = Math.sqrt(a);
                    break;
                case "sin":
                    System.out.print("Enter angle in degrees: ");
                    a = sc.nextDouble();
                    result = Math.sin(Math.toRadians(a));
                    break;
                case "cos":
                    System.out.print("Enter angle in degrees: ");
                    a = sc.nextDouble();
                    result = Math.cos(Math.toRadians(a));
                    break;
                case "tan":
                    System.out.print("Enter angle in degrees: ");
                    a = sc.nextDouble();
                    result = Math.tan(Math.toRadians(a));
                    break;
                case "log":
                    System.out.print("Enter number: ");
                    a = sc.nextDouble();
                    if (a <= 0) {
                        System.out.println("Error: Logarithm of non-positive number.");
                        continue;
                    }
                    result = Math.log10(a);
                    break;
                default:
                    System.out.println("Unknown operation.");
                    continue;
            }
            System.out.println("Result: " + result);
        }
        sc.close();
    }
}