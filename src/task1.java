class task1 {
    public static void main(String[] args) {
        System.out.println(" n = 6: " + sumSquares(6));
    }

    public static int sumSquares(int n) {
        if (n == 0) {
            return 0;
        }
        return (n * n) + sumSquares(n - 1);
    }
}
