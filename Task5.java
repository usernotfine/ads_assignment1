import java.util.Scanner;

public class Task5 {
    static int calls;

    static int sumDigits(int n) {
        calls++;
        if (n == 0) {
            return 0;
        }
        return n % 10 + sumDigits(n / 10);
    }

    static void mystery(int n) {
        calls++;
        if (n <= 0) {
            return;
        }
        System.out.print(n + " ");
        mystery(n - 2);
        System.out.print(n + " ");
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

        calls = 0;
        System.out.println("Digit sum of x: " + sumDigits(x));
        System.out.println("Digit-sum calls: " + calls);

        int v = x % 10;
        calls = 0;
        System.out.print("mystery(v + 3): ");
        mystery(v + 3);
        System.out.println();
        System.out.println("Mystery calls: " + calls);
    }
}
