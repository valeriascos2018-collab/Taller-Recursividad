public class Potencia {
    
    public static int calcular(int base, int exponente) {
        if (exponente < 0) throw new IllegalArgumentException("Exponente inválido");
        if (exponente == 0) return 1;
        return base * calcular(base, exponente - 1);
    }
}
