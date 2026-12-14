import java.util.Scanner;

public class Task1 {
    static int calls;

    static int sumDigits(long n, int base) {
        calls++;
        if (n == 0) {
            return 0;
        }
        return (int) (n % base) + sumDigits(n / base, base);
    }

    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            run(input);
        }
    }

    private static void run(Scanner input) {
        System.out.print("Enter n and base: ");
        long n = input.nextLong();
        int base = input.nextInt();

        if (n < 0 || base < 2) {
            System.out.println("Enter n >= 0 and base >= 2.");
            return;
        }

        calls = 0;
        System.out.println("Digit sum: " + sumDigits(n, base));
        System.out.println("Calls: " + calls);

        System.out.print("Enter your x (last four digits of your ID): ");
        long x = input.nextLong();
        if (x < 0) {
            System.out.println("x must be non-negative.");
            return;
        }

        calls = 0;
        System.out.println("Your x in base 10: " + sumDigits(x, 10));
        System.out.println("Calls: " + calls);

        calls = 0;
        System.out.println("Your x in base 2: " + sumDigits(x, 2));
        System.out.println("Calls: " + calls);
    }
}
