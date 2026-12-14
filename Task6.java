import java.util.Scanner;

public class Task6 {
    static int calls;
    static int moves;
    static int tableCalls;

    static void hanoi(int n, char from, char to, char spare) {
        calls++;
        if (n == 0) {
            return;
        }
        hanoi(n - 1, from, spare, to);
        System.out.println("disk " + n + ": " + from + " -> " + to);
        moves++;
        hanoi(n - 1, spare, to, from);
    }

    static int countMoves(int n) {
        calls++;
        if (n == 0) {
            return 0;
        }
        return 2 * countMoves(n - 1) + 1;
    }

    static void printCounts(int n) {
        tableCalls++;
        if (n > 6) {
            System.out.println("Table calls: " + tableCalls);
            return;
        }
        calls = 0;
        System.out.println("n = " + n + ": moves = " + countMoves(n)
                + ", calls = " + calls);
        printCounts(n + 1);
    }

    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            run(input);
        }
    }

    private static void run(Scanner input) {
        System.out.print("Enter number of disks (1-15): ");
        int n = input.nextInt();
        if (n < 1 || n > 15) {
            System.out.println("Enter a number from 1 to 15.");
            return;
        }

        calls = 0;
        moves = 0;
        hanoi(n, 'A', 'C', 'B');
        System.out.println("Moves: " + moves);
        System.out.println("Hanoi calls: " + calls);
        tableCalls = 0;
        printCounts(1);
        System.out.println("Formula: 2^n - 1");
        System.out.println("Disk 3 moves 128 times when n = 10.");
    }
}
