public class QuickSortExample {

    public static void main(String[] args) {
        int[] datos = { 34, 7, 23, 32, 5, 62 };
        System.out.println("Arreglo original: " + java.util.Arrays.toString(datos));     

        // Llamada inicial al método Quicksort
        quickSort(datos, 0, datos.length - 1);

        System.out.println("Arreglo ordenado: " + java.util.Arrays.toString(datos));
    }

    // Método principal recursivo de Quicksort
    public static void quickSort(int[] arr, int low, int high) {
        if (low < high) {
            // pi es el indice del pivote posicionado correctamente
            int pi = partition(arr, low, high);

            // Ordenar recursivamente los subarreglos izquierdo y derecho
            quickSort(arr, low, pi - 1);
            quickSort(arr, pi + 1, high);
        }
    }

    // Método para realizar la partición (usando el último elemento como pivote)
    private static int partition(int[] arr, int low, int high) {
        int pivot = arr[high]; // Selección del pivote
        int i = (low - 1);     // Índice del elemento menor

        for (int j = low; j < high; j++) {
            // Si el elemento actual es menor o igual al pivote
            if (arr[j] <= pivot) {
                i++;
                // Intercambiar arr[i] con arr[j]
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }

        // Colocar el pivote en su posición final correcta
        int temp = arr[i + 1];
        arr[i + 1] = arr[high];
        arr[high] = temp;

        return i + 1; // Retorna el índice de la partición
    }
}