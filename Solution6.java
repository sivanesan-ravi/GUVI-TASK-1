package solutions;

public class Solution6 {
    //Write a java program to print bellowed pattern->i and j and k->5
    //55555
    //54444
    //54333
    //54322
    //54321
    public static void main(String[] args) {
        printPattern();
    }

    //input -
    //output - 5
    //         55555
    //         54444
    //         54333
    //         54321
    public static void printPattern() {
    }

    public static class NumberPattern {
        public static void main(String[] args) {
            int n = 5;
            // size of the pattern
            // Print the first line (just "5")
            System.out.println(n);

            // Print the remaining rows
            for (int i = 1; i < n; i++) {
                // decreasing part: 5 … (n‑i+1)+
                for (int j = n; j >= n - i + 1; j--) {
                    System.out.print(j);
                }
                // constant part: (n‑i) repeated (n‑i) times
                int constant = n - i;
                for (int k = 0; k < constant; k++) {
                    System.out.print(constant);
                }
                System.out.println();      // move to next line
            }
        }
    }
}