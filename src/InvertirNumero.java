public class InvertirNumero {
   

    public static int calcular(int n) {
        return invertir(n, 0);
    }

    private static int invertir(int n, int resultado) {
        if (n == 0) return resultado;
        return invertir(n / 10, resultado * 10 + n % 10);
    }
}

