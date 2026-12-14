import java.util.Scanner;

public class Task7 {
    static int calls;

    static void makeStrings(int n, String text, char last) {
        calls++;
        if (text.length() == n) {
            System.out.print(text + " ");
            return;
        }
        makeStrings(n, text + "a", 'a');
        if (last != 'b') {
            makeStrings(n, text + "b", 'b');
        }
    }

    static void showCalls(int n) {
        calls = 0;
        makeStrings(n, "", ' ');
        System.out.println();
        System.out.println("n = " + n + ": calls = " + calls);
    }

    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            run(input);
        }
    }

    private static void run(Scanner input) {
        System.out.print("Enter your x (last four digits of your ID): ");
        int x = input.nextInt();
        if (x < 0 || x > 9999) {
            System.out.println("x must be from 0 to 9999.");
            return;
        }

        int v = x % 10;
        if (v != 9) {
            System.out.println("This file solves variant 9. Your v is " + v + ".");
            return;
        }

        System.out.print("Variant 9. Enter string length n: ");
        int n = input.nextInt();
        if (n < 0 || n > 15) {
            System.out.println("Use n from 0 to 15.");
            return;
        }

        calls = 0;
        makeStrings(n, "", ' ');
        System.out.println();
        System.out.println("Calls: " + calls);

        showCalls(2);
        showCalls(3);
        showCalls(4);
        System.out.println("The number of strings, and the number of calls, "
                + "grow exponentially.");
    }
}
