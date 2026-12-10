package arboles;

/**
 * Nodo de un árbol binario.
 * Cada nodo guarda un dato y dos referencias: hijo izquierdo e hijo derecho.
 * Tema 4.1 Árboles - Estructura de Datos (ISC, TecNM)
 */
public class Nodo {
    int dato;
    Nodo izquierdo;
    Nodo derecho;

    public Nodo(int dato) {
        this.dato = dato;
        this.izquierdo = null;
        this.derecho = null;
    }
}