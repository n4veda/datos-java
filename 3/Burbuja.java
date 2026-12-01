import java.util.Arrays;

interface OyenteOrdenamiento {
    void evento(String tipo, int[] arreglo, int i, int j, String nota);
}

class Estadisticas {
    public int comparaciones;
    public int intercambios;
    public int pasadas;

    @Override
    public String toString() {
        return "comparaciones=" + comparaciones
                + ", intercambios=" + intercambios
                + ", pasadas=" + pasadas;
    }
}

public class Burbuja {

    public static Estadisticas ordenar(int[] a, OyenteOrdenamiento oyente) {
        Estadisticas e = new Estadisticas();
        int n = a.length;
        for (int pasada = 0; pasada < n - 1; pasada++) {
            boolean huboIntercambio = false;
            for (int j = 0; j < n - 1 - pasada; j++) {
                e.comparaciones++;
                if (a[j] > a[j + 1]) {
                    int temp = a[j];
                    a[j] = a[j + 1];
                    a[j + 1] = temp;
                    e.intercambios++;
                    huboIntercambio = true;
                }
            }
            e.pasadas++;
            if (oyente != null) {
                oyente.evento("pasada", a, n - 1 - pasada, -1,
                        "Fin de la pasada " + (pasada + 1) + ": " + Arrays.toString(a)
                        + (huboIntercambio ? "" : " (sin intercambios: termina)"));
            }
            if (!huboIntercambio) {
                break;
            }
        }
        return e;
    }

    public static void main(String[] args) {
        int[] a = {2, 1, 3, 4, 5};
        Estadisticas e = Burbuja.ordenar(a, (tipo, arr, i, j, nota) -> System.out.println(nota));
        System.out.println(e);

        int[] ordenado = {2, 1, 3, 4, 5};
        System.out.println("Ordenado (mejor caso): " + Burbuja.ordenar(ordenado, null));

        int[] aleatorio = {64, 34, 25, 12, 22, 11, 90, 5};
        System.out.println("Aleatorio " + Arrays.toString(aleatorio) + ": " + Burbuja.ordenar(aleatorio, null));

        int[] invertido = {90, 64, 34, 25, 22, 12, 11, 5};
        System.out.println("Invertido (peor caso): " + Burbuja.ordenar(invertido, null));
    }
}