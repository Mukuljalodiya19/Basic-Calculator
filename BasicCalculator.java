package InternshipProject;

import java.util.Scanner;

public class BasicCalculator {
    public static void main(String[] args) {
        Scanner kb = new Scanner(System.in);
        int a, b;
        int choice;
        do {
            System.out.println("enter 2 int");
            a = kb.nextInt();
            b = kb.nextInt();
            System.out.println("enter an operation");
            System.out.println("1.Add\n2.Sub\n3.Multiply\n4.Divide\n5.Quit");
            choice = kb.nextInt();
            switch (choice) {

                case 1:
                    System.out.println("numbers are " + a + ", " + b);
                    add(a, b);
                    break;

                case 2:
                    System.out.println("numbers are " + a + ", " + b);
                    subtract(a, b);
                    break;

                case 3:
                    System.out.println("numbers are " + a + ", " + b);
                    multiply(a, b);
                    break;

                case 4:
                    System.out.println("numbers are " + a + ", " + b);
                    div(a, b);
                    break;

                case 5:
                    System.out.println("thank you");
                    break;

                default:
                    System.out.println("Wrong choice");
            }
        }

        while (choice != 5);
    }

    public static void add(int a, int b) {
        int c = a + b;
        System.out.println("Sum is = " + c);
    }

    public static void subtract(int a, int b) {
        int c = a - b;
        System.out.println("Subtraction is = " + c);
    }

    public static void multiply(int a, int b) {
        int c = a * b;
        System.out.println("product is = " + c);
    }

    public static void div(int a, int b) {
        try {
            int c = a / b;
            System.out.println("division is = " + c);
        } catch (ArithmeticException e) {
            System.out.println("Error: Cannot divide by zero.");
        }

    }
}





