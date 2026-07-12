public class task3 {
    public static void main(String[] args) {
        System.out.println(" b = 2, n = 5: " + sumPowers(2, 5));
    }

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
}
