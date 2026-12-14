import java.util.Scanner;

public class Task4 {
    static int calls;

    static long sequence(long p, long q, int n) {
        calls++;
        if (n == 0) {
            return p;
        }
        if (n == 1) {
            return q;
        }
        return sequence(p, q, n - 1) + sequence(p, q, n - 2);
    }

    static void showCalls(int n) {
        calls = 0;
        sequence(0, 1, n);
        System.out.println("n = " + n + ": calls = " + calls);
    }

    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            run(input);
        }
    }

    private static void run(Scanner input) {
        System.out.print("Enter p, q and n: ");
        long p = input.nextLong();
        long q = input.nextLong();
        int n = input.nextInt();

        if (n < 0 || n > 40) {
            System.out.println("Use n from 0 to 40.");
            return;
        }

        calls = 0;
        System.out.println("G(n) = " + sequence(p, q, n));
        System.out.println("Calls: " + calls);

        calls = 0;
        System.out.println("G(20), p=0, q=1: " + sequence(0, 1, 20));
        calls = 0;
        System.out.println("G(20), p=2, q=5: " + sequence(2, 5, 20));

        showCalls(5);
        showCalls(10);
        showCalls(15);
        showCalls(20);
        System.out.println("The call count grows exponentially because "
                + "each call makes two more calls.");
    }
}
