public class SumaArreglo {

    public static int calcular(int[] arreglo, int n) {
        if (n == 0) return 0;
        return arreglo[n - 1] + calcular(arreglo, n - 1);
    }
}