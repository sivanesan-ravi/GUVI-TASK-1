package solutions;

public class Solution4 {
    //Write a java program to Find the smallest number among three numbers.
    public static void main(String[] args) {
        smallestNumber();
    }

    //input - The smallest number is
    //output - 5
    public static void smallestNumber() {
    }

    public static class Main {
        public static void main(String[] args) {
            int num1 = 10;
            int num2 = 20;
            int num3 = 5;

            int smallest = Math.min(Math.min(num1, num2), num3);
            System.out.println("The smallest number is: " + smallest);
        }
    }
}