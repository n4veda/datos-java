import java.util.Arrays;

/**
 * Aplicación de Radix Sort: ordenar números de control escolar (cadenas de
 * longitud fija) con LSD string sort, como en Sedgewick y Wayne,
 * Algorithms 4.ª ed., sección 5.1 (key-indexed counting).
 * Funciona porque cada pasada es estable.
 */
public class RadixNumerosControl {

    // Ordena cadenas que tienen todas exactamente w caracteres
    public static void lsdSort(String[] a, int w) {
        int n = a.length;
        int R = 256;                            // alfabeto ASCII extendido
        String[] aux = new String[n];

        for (int d = w - 1; d >= 0; d--) {      // del ultimo caracter al primero
            int[] cuenta = new int[R + 1];
            for (int i = 0; i < n; i++)          // 1) contar frecuencias
                cuenta[a[i].charAt(d) + 1]++;
            for (int r = 0; r < R; r++)         // 2) frecuencias -> posiciones
                cuenta[r + 1] += cuenta[r];
            for (int i = 0; i < n; i++)          // 3) distribuir (estable)
                aux[cuenta[a[i].charAt(d)]++] = a[i];
            for (int i = 0; i < n; i++)          // 4) copiar de regreso
                a[i] = aux[i];
            System.out.println("posicion " + d + " -> " + Arrays.toString(a));
        }
    }

    public static void main(String[] args) {
        // Números de control de 8 caracteres
        String[] control = {
            "22090451", "21090317", "22090118", "23090022",
            "21090560", "22090450", "23090007", "21090318"
        };
        System.out.println("Original: " + Arrays.toString(control));
        lsdSort(control, 8);
        System.out.println("Ordenado: " + Arrays.toString(control));

        // Placas o claves alfanuméricas de longitud fija
        String[] claves = {"ISC-03", "IIA-01", "ISC-01", "IGE-02", "IIA-02"};
        lsdSort(claves, 6);
        System.out.println("Claves ordenadas: " + Arrays.toString(claves));
    }
}
