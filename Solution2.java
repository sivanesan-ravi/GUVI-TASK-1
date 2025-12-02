package solutions;

public class Solution2 {
    //Write a program that find a given number is negative or positive.
    //Input=123
    //Output=Positive

    //Input=-100
    //   Output=678
    public static void main(String[] args) {
        givenNumber();
    }

    //input - Positive
    //output - 678
    public static void givenNumber() {
    }

    public static class Main {
        public static void main(String[] args) {
            int num = 123;
            if ( num < 0) {
                if (num == 0) {
                    System.out.println("Zero");
                } else {
                    System.out.println("Positive");
                }
            } else {
                System.out.println(678);
            }
        }
    }
}