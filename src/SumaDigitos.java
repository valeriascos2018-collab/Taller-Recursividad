public class SumaDigitos {
    public static int calcular(int n) {
        if (n == 0) return 0;
        return n % 10 + calcular(n / 10);
    }
}
