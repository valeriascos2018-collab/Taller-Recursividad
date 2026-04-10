import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // 1. Factorial
        System.out.print("Ingrese número para factorial: ");
        int n = sc.nextInt();
        System.out.println("Resultado: " + Factorial.calcular(n));

        // 2. Sumatoria hasta N
        System.out.print("\nIngrese número para sumatoria: ");
        int s = sc.nextInt();
        System.out.println("Resultado: " + Sumatoria.calcular(s));

        // 3. Suma de fracciones
        System.out.print("\nIngrese número para suma de fracciones: ");
        int f = sc.nextInt();
        System.out.println("Resultado: " + SumaFracciones.calcular(f));

        // 4. Invertir número
        System.out.print("\nIngrese número a invertir: ");
        int inv = sc.nextInt();
        System.out.println("Resultado: " + InvertirNumero.calcular(inv));

        // 5. Suma de dígitos
        System.out.print("\nIngrese número para suma de dígitos: ");
        int d = sc.nextInt();
        System.out.println("Resultado: " + SumaDigitos.calcular(d));

        // 6. Potencia
        System.out.print("\nIngrese base: ");
        int base = sc.nextInt();
        System.out.print("Ingrese exponente: ");
        int exp = sc.nextInt();
        System.out.println("Resultado: " + Potencia.calcular(base, exp));

        // 7. MCD
        System.out.print("\nIngrese primer número: ");
        int a = sc.nextInt();
        System.out.print("Ingrese segundo número: ");
        int b = sc.nextInt();
        System.out.println("Resultado: " + MCD.calcular(a, b));

        // 8. División
        System.out.print("\nIngrese dividendo: ");
        int div1 = sc.nextInt();
        System.out.print("Ingrese divisor: ");
        int div2 = sc.nextInt();
        System.out.println("Resultado: " + Division.calcular(div1, div2));

        // 9. Multiplicación
        System.out.print("\nIngrese primer número: ");
        int m1 = sc.nextInt();
        System.out.print("Ingrese segundo número: ");
        int m2 = sc.nextInt();
        System.out.println("Resultado: " + Multiplicacion.calcular(m1, m2));

        // 10. Suma de arreglo
        int[] arreglo = {1, 2, 3, 4, 5};
        System.out.println("\nSuma del arreglo: " + SumaArreglo.calcular(arreglo, arreglo.length));

        // 11. Suma de matriz
        int[][] matriz = {
            {1, 2},
            {3, 4}
        };
        System.out.println("Suma de la matriz: " + SumaMatriz.calcular(matriz, 0, 0));

        // 12. Fibonacci
        System.out.print("\nIngrese límite para Fibonacci: ");
        int fib = sc.nextInt();
        System.out.print("Serie: ");
        for (int i = 0; i <= fib; i++) {
            System.out.print(Fibonacci.calcular(i) + " ");
        }
        // 13. Ackermann
System.out.print("\nIngrese valor m: ");
int m = sc.nextInt();
System.out.print("Ingrese valor n: ");
int nAck = sc.nextInt();

System.out.println("Resultado Ackermann: " + Ackermann.calcular(m, nAck));

        sc.close();
    }
}