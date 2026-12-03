package workshop1;

import java.util.Scanner;

public class q7 {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        double principal, rate, time, interest;

        System.out.print("Enter Principal Amount: ");
        principal = input.nextDouble();

        System.out.print("Enter Rate of Interest: ");
        rate = input.nextDouble();

        System.out.print("Enter Time Period (in years): ");
        time = input.nextDouble();

        interest = (principal * rate * time) / 100;

        System.out.println("Simple Interest = " + interest);

        input.close();
    }
}




