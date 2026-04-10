public class MCD {

    public static int calcular(int a, int b) {
        if (b == 0) return a;
        return calcular(b, a % b);
    }
}

