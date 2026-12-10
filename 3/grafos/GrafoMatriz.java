package grafos;
import java.util.*;

public class GrafoMatriz {

    private List<String> vertices;
    private int[][] matriz;

    public GrafoMatriz() {
        vertices = new ArrayList<>();
        matriz = new int[0][0];
    }

    // AGREGA UN VERTICE
    public void agregarVertice(String vertice) {

        if (vertices.contains(vertice)) {
            return;
        }

        vertices.add(vertice);

        int n = vertices.size();
        int[][] nuevaMatriz = new int[n][n];

        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - 1; j++) {
                nuevaMatriz[i][j] = matriz[i][j];
            }
        }

        matriz = nuevaMatriz;
    }

    // BUSCA LA POSICION DEL VERTICE
    private int indice(String vertice) {
        return vertices.indexOf(vertice);
    }

    // AGREGA UNA ARISTA
    public void agregarArista(String origen, String destino) {

        int i = indice(origen);
        int j = indice(destino);

        if (i == -1 || j == -1) {
            System.out.println("Vertice no encontrado");
            return;
        }

        matriz[i][j] = 1;
        matriz[j][i] = 1;
    }

    // ELIMINA UNA ARISTA
    public void eliminarArista(String origen, String destino) {

        int i = indice(origen);
        int j = indice(destino);

        if (i == -1 || j == -1) {
            return;
        }

        matriz[i][j] = 0;
        matriz[j][i] = 0;
    }

    // RECORRIDO BFS
    public List<String> bfs(String inicio) {

        List<String> orden = new ArrayList<>();
        int inicioIndex = indice(inicio);

        if (inicioIndex == -1) {
            return orden;
        }

        boolean[] visitados = new boolean[vertices.size()];
        Queue<Integer> cola = new LinkedList<>();

        visitados[inicioIndex] = true;
        cola.add(inicioIndex);

        while (!cola.isEmpty()) {

            int v = cola.poll();
            orden.add(vertices.get(v));

            for (int i = 0; i < vertices.size(); i++) {

                if (matriz[v][i] == 1 && !visitados[i]) {

                    visitados[i] = true;
                    cola.add(i);
                }
            }
        }

        return orden;
    }

    // RECORRIDO DFS
    public List<String> dfs(String inicio) {

        List<String> orden = new ArrayList<>();
        int inicioIndex = indice(inicio);

        if (inicioIndex == -1) {
            return orden;
        }

        boolean[] visitados = new boolean[vertices.size()];

        dfsRecursivo(inicioIndex, visitados, orden);

        return orden;
    }

    private void dfsRecursivo(int v, boolean[] visitados,
                              List<String> orden) {

        visitados[v] = true;
        orden.add(vertices.get(v));

        for (int i = 0; i < vertices.size(); i++) {

            if (matriz[v][i] == 1 && !visitados[i]) {

                dfsRecursivo(i, visitados, orden);
            }
        }
    }

    // IMPRIME LA MATRIZ
    public void imprimir() {

        System.out.print("   ");

        for (String v : vertices) {
            System.out.print(v + " ");
        }

        System.out.println();

        for (int i = 0; i < vertices.size(); i++) {

            System.out.print(vertices.get(i) + "  ");

            for (int j = 0; j < vertices.size(); j++) {

                System.out.print(matriz[i][j] + " ");
            }

            System.out.println();
        }
    }
}
