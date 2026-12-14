import java.util.Scanner;

public class Task2 {
    static int calls;

    static void readArray(Scanner input, int[] numbers, int index) {
        calls++;
        if (index == numbers.length) {
            return;
        }
        numbers[index] = input.nextInt();
        readArray(input, numbers, index + 1);
    }

    static int maximum(int[] numbers, int index) {
        calls++;
        if (index == numbers.length - 1) {
            return numbers[index];
        }
        return Math.max(numbers[index], maximum(numbers, index + 1));
    }

    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            run(input);
        }
    }

    private static void run(Scanner input) {
        System.out.print("Enter array length: ");
        int length = input.nextInt();
        if (length <= 0 || length > 1000) {
            System.out.println("Array length must be from 1 to 1000.");
            return;
        }

        int[] numbers = new int[length];
        System.out.println("Enter the numbers:");
        calls = 0;
        readArray(input, numbers, 0);
        System.out.println("Input calls: " + calls);

        calls = 0;
        System.out.println("Maximum: " + maximum(numbers, 0));
        System.out.println("Maximum calls: " + calls);
    }
}
