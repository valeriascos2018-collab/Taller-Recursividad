public class Ackermann {

    public static int calcular(int m, int n) {

        if (m < 0 || n < 0) {
            throw new IllegalArgumentException("m y n deben ser >= 0");
        }

        if (m > 3) {
            throw new IllegalArgumentException("Valores muy grandes (m <= 3)");
        }

        if (m == 0) {
            return n + 1;
        }

        if (n == 0) {
            return calcular(m - 1, 1);
        }

        return calcular(m - 1, calcular(m, n - 1));
    }
}