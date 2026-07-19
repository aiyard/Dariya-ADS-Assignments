import java.util.Deque;
import java.util.LinkedList;
import java.util.Scanner;

public class Task3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        Deque<Integer> shelf = new LinkedList<>();

        for (int i = 0; i < n; i++) {
            int command = sc.nextInt();

            if (command == 1) {
                int disk = sc.nextInt();
                shelf.addFirst(disk);
            } else if (command == 2) {
                int disk = sc.nextInt();
                shelf.addLast(disk);
            } else if (command == 3) {
                System.out.println(shelf.removeFirst());
            } else if (command == 4) {
                System.out.println(shelf.removeLast());
            }
        }
    }
}