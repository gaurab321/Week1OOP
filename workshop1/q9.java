package workshop1;

import java.util.Scanner;

public class q9 {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        double radius, area;

        System.out.print("Enter the Radius of Circle: ");
        radius = input.nextDouble();

        area = Math.PI * radius * radius;

        System.out.println("Area of Circle = " + area);

        input.close();
    }
}

