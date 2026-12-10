package grafos;
public class Main {

    public static void main(String[] args) {

        // GRAFO CON LISTAS DE ADYACENCIA
        System.out.println("=== GRAFO CON LISTAS ===");

        Grafo grafo = new Grafo();

        grafo.agregarArista("A", "B");
        grafo.agregarArista("A", "C");
        grafo.agregarArista("B", "D");
        grafo.agregarArista("B", "E");
        grafo.agregarArista("C", "F");
        grafo.agregarArista("E", "F");

        System.out.println("\nListas de adyacencia:");
        grafo.imprimir();

        System.out.println("\nRecorrido BFS:");
        System.out.println(grafo.bfs("A"));

        System.out.println("\nRecorrido DFS:");
        System.out.println(grafo.dfs("A"));

        System.out.println("\nCamino mas corto de A a F:");
        System.out.println(grafo.caminoMasCorto("A", "F"));


        // GRAFO CON MATRIZ DE ADYACENCIA
        System.out.println("\n=== GRAFO CON MATRIZ ===");

        GrafoMatriz gm = new GrafoMatriz();

        gm.agregarVertice("A");
        gm.agregarVertice("B");
        gm.agregarVertice("C");
        gm.agregarVertice("D");
        gm.agregarVertice("E");
        gm.agregarVertice("F");

        gm.agregarArista("A", "B");
        gm.agregarArista("A", "C");
        gm.agregarArista("B", "D");
        gm.agregarArista("B", "E");
        gm.agregarArista("C", "F");
        gm.agregarArista("E", "F");

        System.out.println("\nMatriz de adyacencia:");
        gm.imprimir();

        System.out.println("\nRecorrido BFS:");
        System.out.println(gm.bfs("A"));

        System.out.println("\nRecorrido DFS:");
        System.out.println(gm.dfs("A"));
    }
}
