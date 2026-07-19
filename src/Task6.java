import java.util.Arrays;
import java.util.Scanner;

public class Task6 {


    public static void buildMinHeap(int[] arr) {
        int n = arr.length;


        for (int i = (n / 2) - 1; i >= 0; i--) {
            heapify(arr, n, i);
        }
    }


    private static void heapify(int[] arr, int n, int i) {
        int smallest = i;          // Инициализируем наименьший элемент как корень
        int leftChild = 2 * i + 1;  // Левый дочерний элемент
        int rightChild = 2 * i + 2; // Правый дочерний элемент


        if (leftChild < n && arr[leftChild] < arr[smallest]) {
            smallest = leftChild;
        }


        if (rightChild < n && arr[rightChild] < arr[smallest]) {
            smallest = rightChild;
        }

        if (smallest != i) {

            int swap = arr[i];
            arr[i] = arr[smallest];
            arr[smallest] = swap;


            heapify(arr, n, smallest);
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Введите элементы массива через пробел:");
        if (scanner.hasNextLine()) {
            String line = scanner.nextLine();
            String[] tokens = line.trim().split("\\s+");

            int[] arr = new int[tokens.length];
            for (int i = 0; i < tokens.length; i++) {
                arr[i] = Integer.parseInt(tokens[i]);
            }

            System.out.println("Исходный массив: " + Arrays.toString(arr));

            // Строим кучу
            buildMinHeap(arr);

            System.out.println("Массив после Heapify (Min-Heap): " + Arrays.toString(arr));
        }

        scanner.close();
    }
}
