public class SumaFracciones {

    public static double calcular(int n) {
        if (n <= 0) throw new IllegalArgumentException("Número inválido");
        if (n == 1) return 1;
        return (1.0 / n) + calcular(n - 1);
    }
}
