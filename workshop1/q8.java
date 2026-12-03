package workshop1;

import java.util.Scanner;

public class q8 {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int num1, num2;

        System.out.print("Enter First Integer: ");
        num1 = input.nextInt();

        System.out.print("Enter Second Integer: ");
        num2 = input.nextInt();

        int addition = num1 + num2;
        int subtraction = num1 - num2;
        int multiplication = num1 * num2;

        System.out.println("Addition = " + addition);
        System.out.println("Subtraction = " + subtraction);
        System.out.println("Multiplication = " + multiplication);

        if (num2 != 0) {
            double division = (double) num1 / num2;
            System.out.println("Division = " + division);
        } else {
            System.out.println("Division is not possible by zero.");
        }

        input.close();
    }
}


