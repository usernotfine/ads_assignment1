import java.util.Scanner;

public class Task3 {
    static int slowCalls;
    static int fastCalls;

    static int normalize(int a, int m) {
        return (int) (((long) (a % m) + m) % m);
    }

    static int slowPower(int a, int n, int m) {
        slowCalls++;
        if (n == 0) {
            return 1 % m;
        }
        return (int) ((long) normalize(a, m) * slowPower(a, n - 1, m) % m);
    }

    static int fastPower(int a, int n, int m) {
        fastCalls++;
        if (n == 0) {
            return 1 % m;
        }
        int half = fastPower(a, n / 2, m);
        int answer = (int) ((long) half * half % m);
        if (n % 2 == 1) {
            answer = (int) ((long) answer * normalize(a, m) % m);
        }
        return answer;
    }

    static void compareCalls(int n) {
        slowCalls = 0;
        slowPower(3, n, 1000);
        fastCalls = 0;
        fastPower(3, n, 1000);
        System.out.println("n = " + n + ": slow calls = " + slowCalls
                + ", fast calls = " + fastCalls);
    }

    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            run(input);
        }
    }

    private static void run(Scanner input) {
        System.out.print("Enter a, n and m: ");
        int a = input.nextInt();
        int n = input.nextInt();
        int m = input.nextInt();

        if (n < 0 || m <= 0) {
            System.out.println("n must be >= 0 and m must be positive.");
            return;
        }
        if (n > 1000) {
            System.out.println("Use n <= 1000 for the slow recursive method.");
            return;
        }

        slowCalls = 0;
        System.out.println("Slow result: " + slowPower(a, n, m));
        System.out.println("Slow calls: " + slowCalls);
        fastCalls = 0;
        System.out.println("Fast result: " + fastPower(a, n, m));
        System.out.println("Fast calls: " + fastCalls);

        System.out.print("Enter your x (last four digits of your ID): ");
        int x = input.nextInt();
        if (x < 0 || x > 9999) {
            System.out.println("x must be from 0 to 9999.");
            return;
        }
        fastCalls = 0;
        System.out.println("3^" + x + " mod 1000 = "
                + fastPower(3, x, 1000));
        System.out.println("Fast calls: " + fastCalls);

        compareCalls(10);
        compareCalls(100);
        compareCalls(1000);
        System.out.println("For n = 1,000,000 the slow method would need "
                + "1,000,001 calls and can cause StackOverflowError.");
    }
}
