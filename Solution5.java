package solutions;

import java.util.Scanner;

public class Solution5 {
        //Write a java program that takes the purchase amount as input and calculates the final payable amount after applying the discount.
        //1. If the purchase amount is less than 500, no discount is applied.
        //2. If the purchase amount is be
        // -tween 500 and 1000, 10% discount is applied.
        //3. If the purchase amount is greater than 1000 a 20% discount is applied.
        public static void main(String[] args) {
            purchaseAmount();
    }

    //input - Entering the Amount
    //output - 1000
    public static void purchaseAmount() {
    }
    public static class Main {
        public static void main(String[] args) {
            Scanner scanner = new Scanner(System.in);
            System.out.println("Enter the purchase amount:");
            double purchaseAmount = scanner.nextDouble();

            double discount = 0;
            if (purchaseAmount >= 500 && purchaseAmount <= 1000) {
                discount = 0.10; // 10% discount
            } else if (purchaseAmount > 1000) {
                discount = 0.20; // 20% discount
            }

            double discountAmount = purchaseAmount * discount;
            double finalAmount = purchaseAmount - discountAmount;

            System.out.println("Purchase Amount: " + purchaseAmount);
            System.out.println("Discount: " + (discount * 100) + "%");
            System.out.println("Discount Amount: " + discountAmount);
            System.out.println("Final Payable Amount: " + finalAmount);
        }
    }
}