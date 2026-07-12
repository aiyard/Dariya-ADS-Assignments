import java.util.Scanner;

public class task4 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("N :");
        if (scanner.hasNextInt()) {
            int N = scanner.nextInt();
            printReverse(scanner, N);
        }
        scanner.close();
    }

    public static void printReverse(Scanner scanner, int N) {
        if (N == 0) {
            return;
        }
        int current = scanner.nextInt();
        printReverse(scanner, N - 1);
        System.out.print(current + " ");
    }
}
