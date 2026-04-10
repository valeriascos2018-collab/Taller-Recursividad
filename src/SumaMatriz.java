public class SumaMatriz {

    public static int calcular(int[][] matriz, int fila, int columna) {
        if (fila == matriz.length) return 0;

        if (columna == matriz[fila].length) {
            return calcular(matriz, fila + 1, 0);
        }

        return matriz[fila][columna] +
               calcular(matriz, fila, columna + 1);
    }
}