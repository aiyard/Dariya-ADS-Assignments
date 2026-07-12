import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Task 1
        System.out.println("n = 6: " + sumSquares(6));

        // Task 2
        int[] d = {7, 4, 6, 9, 17};
        System.out.println(+ sumArray(d , 3));

        // Task 3
        System.out.println(" b= 2, n= 5: " + sumPowers(2, 5));

        // Task 4
        System.out.println("N :");
        if (scanner.hasNextInt()) {
            int N = scanner.nextInt();
            printReverse(scanner, N);
        }

        scanner.close();
    }

    // Task 1
    public static int sumSquares(int n) {
        if (n == 0) {
            return 0;
        }
        return (n * n) + sumSquares(n - 1);
    }

    // Task 2
    public static int sumArray(int[] arr, int n) {
        if (n == 0) {
            return 0;
        }
        return arr[n - 1] + sumArray(arr, n - 1);
    }

    // Task 3
    public static int sumPowers(int b, int n) {
        if (n == 0) {
            return 1;
        }
        return power(b, n) + sumPowers(b, n - 1);
    }

    public static int power(int b, int p) {
        if (p == 0) {
            return 1;
        }
        return b * power(b, p - 1);
    }

    // Task 4
    public static void printReverse(Scanner scanner, int N) {
        if (N == 0) {
            return;
        }
        int current = scanner.nextInt();
        printReverse(scanner, N - 1);
        System.out.print(current + " ");
    }
}