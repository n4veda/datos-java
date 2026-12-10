import java.util.Arrays;
import java.util.Random;

/**
 * ShellSort en Java.
 * Versión 1: secuencia original de Shell (n/2, n/4, ..., 1) - Shell, CACM 1959.
 * Versión 2: secuencia de Knuth 3h+1 (1, 4, 13, 40, ...) - Sedgewick y Wayne, Algorithms 4th ed.
 */
public class ShellSortDemo {

    // Versión 1: incrementos n/2, n/4, ..., 1
    public static void shellSortOriginal(int[] a, boolean traza) {
        int n = a.length;
        for (int gap = n / 2; gap > 0; gap /= 2) {
            // Ordenamiento por inserción con salto "gap"
            for (int i = gap; i < n; i++) {
                int temp = a[i];
                int j = i;
                while (j >= gap && a[j - gap] > temp) {
                    a[j] = a[j - gap]; // desplaza el mayor hacia la derecha
                    j -= gap;
                }
                a[j] = temp;
            }
            if (traza) System.out.println("gap = " + gap + " -> " + Arrays.toString(a));
        }
    }

    // Versión 2: incrementos de Knuth 3h+1
    public static void shellSortKnuth(int[] a, boolean traza) {
        int n = a.length;
        int h = 1;
        while (h < n / 3) h = 3 * h + 1; // 1, 4, 13, 40, 121, ...

        while (h >= 1) {
            // Ordenamiento por inserción con salto h
            for (int i = h; i < n; i++) {
                int temp = a[i];
                int j = i;
                while (j >= h && a[j - h] > temp) {
                    a[j] = a[j - h]; // desplaza el mayor hacia la derecha
                    j -= h;
                }
                a[j] = temp;
            }
            if (traza) System.out.println("h = " + h + " -> " + Arrays.toString(a));
            h /= 3;
        }
    }

    public static void main(String[] args) {
        int[] ejemplo = {35, 33, 42, 10, 14, 19, 27, 44, 26, 31};

        System.out.println("Original:");
        System.out.println(Arrays.toString(ejemplo));
        int[] copia1 = ejemplo.clone(); shellSortOriginal(copia1, true);
        System.out.println("Resultado: " + Arrays.toString(copia1));

        System.out.println("\nKnuth:");
        System.out.println(Arrays.toString(ejemplo));
        int[] copia2 = ejemplo.clone(); shellSortKnuth(copia2, true);
        System.out.println("Resultado: " + Arrays.toString(copia2));

        Random r = new Random();
        for (int prueba = 0; prueba < 1000; prueba++) {
            int[] x = new int[r.nextInt(200)];
            for (int i = 0; i < x.length; i++) x[i] = r.nextInt(2000) - 1000;
            int[] e = x.clone(); Arrays.sort(e);
            int[] a1 = x.clone(); shellSortOriginal(a1, false);
            int[] a2 = x.clone(); shellSortKnuth(a2, false);
            if (!Arrays.equals(e, a1) || !Arrays.equals(e, a2)) throw new AssertionError("fallo");
        }
        System.out.println("1000 pruebas aleatorias OK");
    }
}
