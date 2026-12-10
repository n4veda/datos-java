import java.util.Arrays;

/**
 * Aplicación de ShellSort: ordenar registros de alumnos por promedio.
 * Versión genérica con Comparable (secuencia de Knuth 3h+1, como Shell.java de
 * Sedgewick y Wayne, Algorithms 4.ª ed.).
 *
 * También muestra que ShellSort NO es estable.
 */
public class ShellSortAlumnos {

    static class Alumno implements Comparable<Alumno> {
        String nombre;
        double promedio;

        Alumno(String nombre, double promedio) {
            this.nombre = nombre;
            this.promedio = promedio;
        }

        @Override
        public int compareTo(Alumno otro) {
            return Double.compare(this.promedio, otro.promedio);
        }

        @Override
        public String toString() {
            return nombre + " (" + promedio + ")";
        }
    }

    public static <T extends Comparable<T>> void shellSort(T[] a) {
        int n = a.length;
        int h = 1;
        while (h < n / 3) h = 3 * h + 1; // 1, 4, 13, 40, 121, ...

        while (h >= 1) {
            // Ordenamiento por inserción con salto h
            for (int i = h; i < n; i++) {
                T temp = a[i];
                int j = i;
                while (j >= h && a[j - h].compareTo(temp) > 0) {
                    a[j] = a[j - h]; // desplaza el mayor hacia la derecha
                    j -= h;
                }
                a[j] = temp;
            }
            h /= 3;
        }
    }

    private static <T> void imprimir(T[] a) {
        System.out.println(Arrays.toString(a));
    }

    public static void main(String[] args) {
        Alumno[] grupo = {
            new Alumno("Ana", 9.2),
            new Alumno("Luis", 7.8),
            new Alumno("Maria", 9.8),
            new Alumno("Jorge", 8.5),
            new Alumno("Elena", 8.5),
            new Alumno("Pedro", 6.9)
        };

        System.out.println("Antes:");
        imprimir(grupo);

        shellSort(grupo);

        System.out.println("Despues (por promedio):");
        imprimir(grupo);

        // Jorge (8.5) estaba antes que Elena (8.5), pero al final
        // Elena aparece antes: prueba de que ShellSort NO es estable.

        System.out.println("\nMaterias ordenadas alfabeticamente:");
        String[] materias = {"Redes", "Bases de Datos", "Estructura de Datos", "Calculo", "Programacion"};
        shellSort(materias);
        imprimir(materias);
    }
}
