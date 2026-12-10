package grafos;
import java.util.*;

public class Grafo {

    private Map<String, List<String>> adyacencia;

    public Grafo() {
        adyacencia = new LinkedHashMap<>();
    }

    public void agregarVertice(String vertice) {
        if (!adyacencia.containsKey(vertice)) {
            adyacencia.put(vertice, new ArrayList<>());
        }
    }

    public void agregarArista(String origen, String destino) {
        agregarVertice(origen);
        agregarVertice(destino);

        adyacencia.get(origen).add(destino);
        adyacencia.get(destino).add(origen);
    }

    public List<String> vecinos(String vertice) {
        if (!adyacencia.containsKey(vertice)) {
            return new ArrayList<>();
        }

        return adyacencia.get(vertice);
    }

    // RECORRIDO BFS
    public List<String> bfs(String inicio) {
        List<String> orden = new ArrayList<>();
        Set<String> visitados = new HashSet<>();
        Queue<String> cola = new LinkedList<>();

        if (!adyacencia.containsKey(inicio)) {
            return orden;
        }

        visitados.add(inicio);
        cola.add(inicio);

        while (!cola.isEmpty()) {
            String v = cola.poll();
            orden.add(v);

            for (String w : vecinos(v)) {
                if (!visitados.contains(w)) {
                    visitados.add(w);
                    cola.add(w);
                }
            }
        }

        return orden;
    }

    // RECORRIDO DFS
    public List<String> dfs(String inicio) {
        List<String> orden = new ArrayList<>();
        dfs(inicio, new HashSet<>(), orden);
        return orden;
    }

    private void dfs(String v, Set<String> visitados,
                     List<String> orden) {

        if (!adyacencia.containsKey(v)) {
            return;
        }

        visitados.add(v);
        orden.add(v);

        for (String w : vecinos(v)) {
            if (!visitados.contains(w)) {
                dfs(w, visitados, orden);
            }
        }
    }

    // CAMINO CON MENOS ARISTAS USANDO BFS
    public List<String> caminoMasCorto(String origen,
                                       String destino) {

        Map<String, String> padre = new HashMap<>();
        Queue<String> cola = new LinkedList<>();

        if (!adyacencia.containsKey(origen) ||
            !adyacencia.containsKey(destino)) {
            return new LinkedList<>();
        }

        padre.put(origen, null);
        cola.add(origen);

        while (!cola.isEmpty()) {
            String v = cola.poll();

            if (v.equals(destino)) break;

            for (String w : vecinos(v)) {
                if (!padre.containsKey(w)) {
                    padre.put(w, v);
                    cola.add(w);
                }
            }
        }

        LinkedList<String> camino = new LinkedList<>();

        if (!padre.containsKey(destino)) {
            return camino;
        }

        for (String v = destino; v != null; v = padre.get(v)) {
            camino.addFirst(v);
        }

        return camino;
    }

    // IMPRIME LAS LISTAS DE ADYACENCIA
    public void imprimir() {
        for (Map.Entry<String, List<String>> e :
             adyacencia.entrySet()) {

            System.out.println(
                e.getKey() + " -> " + e.getValue()
            );
        }
    }
}
