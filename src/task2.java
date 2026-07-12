public class task2 {
    public static void main(String[] args) {
        int[] d = {7, 4, 6, 9, 17};
        System.out.println(+ sumArray(d, 4));
    }

    public static int sumArray(int[] arr, int n) {
        if (n == 0) {
            return 0;
        }
        return arr[n - 1] + sumArray(arr, n - 1);
    }
}