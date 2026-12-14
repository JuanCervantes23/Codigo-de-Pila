package pila;

/**
 *
 * @author Juan Francisco
 */
class Nodo<T> {
    T dato;
    Nodo<T> siguiente;

    Nodo(T dato) {
        this.dato = dato;
    }
}
