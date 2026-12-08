import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;

/**
 * Grafo no dirigido y no ponderado representado con LISTAS DE ADYACENCIA.
 * Cada vértice guarda la lista de sus vecinos.
 * Tema 4.2 Grafos - Estructura de Datos (ISC, TecNM)
 */
public class Grafo {

    // LinkedHashMap conserva el orden en que se agregan los vértices
    private final Map<String, List<String>> adyacencia =
            new LinkedHashMap<>();

    // ----------------------------------------------------------
    // INSERTAR vértices y aristas
    // ----------------------------------------------------------
    public void agregarVertice(String v) {
        adyacencia.putIfAbsent(v, new ArrayList<>());
    }

    public void agregarArista(String a, String b) {
        agregarVertice(a);
        agregarVertice(b);
        if (!existeArista(a, b)) {
            adyacencia.get(a).add(b);  // no dirigido:
            adyacencia.get(b).add(a);  // se guarda en ambos sentidos
        }
    }

    // ----------------------------------------------------------
    // CONSULTAS
    // ----------------------------------------------------------
    public boolean existeArista(String a, String b) {
        List<String> vecinos = adyacencia.get(a);
        return vecinos != null && vecinos.contains(b);
    }

    public List<String> vecinos(String v) {
        return adyacencia.getOrDefault(v, new ArrayList<>());
    }

    // Grado = número de aristas que inciden en el vértice
    public int grado(String v) {
        return vecinos(v).size();
    }

    public int numVertices() {
        return adyacencia.size();
    }

    public int numAristas() {
        int suma = 0;
        for (List<String> vecinos : adyacencia.values()) {
            suma += vecinos.size();
        }
        return suma / 2;  // cada arista se contó dos veces
    }

    // ----------------------------------------------------------
    // ELIMINAR aristas y vértices
    // ----------------------------------------------------------
    public void eliminarArista(String a, String b) {
        if (adyacencia.containsKey(a)) adyacencia.get(a).remove(b);
        if (adyacencia.containsKey(b)) adyacencia.get(b).remove(a);
    }

    public void eliminarVertice(String v) {
        for (String w : vecinos(v)) {
            adyacencia.get(w).remove(v);  // quitarlo de sus vecinos
        }
        adyacencia.remove(v);
    }

    // ----------------------------------------------------------
    // RECORRIDO EN ANCHURA (BFS): usa una COLA
    // ----------------------------------------------------------
    public List<String> bfs(String inicio) {
        List<String> orden = new ArrayList<>();
        Set<String> visitados = new HashSet<>();
        Queue<String> cola = new LinkedList<>();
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

    // ----------------------------------------------------------
    // RECORRIDO EN PROFUNDIDAD (DFS): usa RECURSIÓN (pila implícita)
    // ----------------------------------------------------------
    public List<String> dfs(String inicio) {
        List<String> orden = new ArrayList<>();
        dfs(inicio, new HashSet<>(), orden);
        return orden;
    }

    private void dfs(String v, Set<String> visitados, List<String> orden) {
        visitados.add(v);
        orden.add(v);
        for (String w : vecinos(v)) {
            if (!visitados.contains(w)) {
                dfs(w, visitados, orden);
            }
        }
    }

    // ----------------------------------------------------------
    // APLICACIÓN: camino con menos aristas usando BFS
    // ----------------------------------------------------------
    public List<String> caminoMasCorto(String origen, String destino) {
        Map<String, String> padre = new HashMap<>();
        Queue<String> cola = new LinkedList<>();
        padre.put(origen, null);
        cola.add(origen);
        while (!cola.isEmpty()) {
            String v = cola.poll();
            if (v.equals(destino)) break;
            for (String w : vecinos(v)) {
                if (!padre.containsKey(w)) {
                    padre.put(w, v);  // a w se llegó desde v
                    cola.add(w);
                }
            }
        }
        LinkedList<String> camino = new LinkedList<>();
        if (!padre.containsKey(destino)) return camino;  // no hay camino
        for (String v = destino; v != null; v = padre.get(v)) {
            camino.addFirst(v);  // de atrás hacia adelante
        }
        return camino;
    }

    // ----------------------------------------------------------
    // Imprime las listas de adyacencia
    // ----------------------------------------------------------
    public void imprimir() {
        for (Map.Entry<String, List<String>> e : adyacencia.entrySet()) {
            System.out.println(e.getKey() + " -> " + e.getValue());
        }
    }
             }
