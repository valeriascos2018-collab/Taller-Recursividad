public class Factorial {

    public static int calcular(int n) {
        if (n < 0) throw new IllegalArgumentException("Número inválido");
        if (n == 0) return 1;
        return n * calcular(n - 1);
    }
}
    
 
