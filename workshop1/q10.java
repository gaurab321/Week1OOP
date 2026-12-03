package workshop1;

import java.util.Scanner;

public class q10 {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int quantity;
        double price, totalCost;

        System.out.print("Enter Quantity of Items: ");
        quantity = input.nextInt();

        System.out.print("Enter Price Per Item: ");
        price = input.nextDouble();

        totalCost = quantity * price;

        System.out.println("Total Cost = " + totalCost);

        input.close();
    }
}


