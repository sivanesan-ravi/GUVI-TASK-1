package solutions;

import java.util.Scanner;

public class Solution3 {
    //Write down the program to reverse the given numbers using loops.
    //Input = 876
    public static void main(String[] args) {
        reverseNumbers();
    }

    //input - Reversed Number:
    //output - 678
    public static void reverseNumbers() {
    }
    public  static class Main {
        public static void main(String[] args) {
            Scanner scanner = new Scanner(System.in);
            System.out.print("Enter a number: ");
            int num = scanner.nextInt();
            scanner.close();

            int reversedNum = 0;
            while (num != 0) {
                int remainder = num % 10;
                reversedNum = reversedNum * 10 + remainder;
                num /= 10;
            }

            System.out.println("Reversed Number: " + reversedNum);
        }
    }
}
