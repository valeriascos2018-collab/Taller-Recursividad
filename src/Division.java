public class Division {

    public static int calcular(int dividendo, int divisor) {
        if (divisor == 0) throw new ArithmeticException("División por cero");
        if (dividendo < divisor) return 0;
        return 1 + calcular(dividendo - divisor, divisor);
    }
}

