package jr.cutrope.core;

/**
 * Cola generica implementada con nodos enlazados.
 * Los elementos se extraen en el mismo orden en el que fueron añadidos.
 *
 * @param <T> tipo de los elementos almacenados
 */
public class Cola<T> {
    private Nodo<T> frente;
    private Nodo<T> fin;
    private int size;

    /** Añade un elemento al final de la cola. */
    public synchronized void encolar(T valor) {
        Nodo<T> nuevo = new Nodo<>(valor);

        if (fin == null) {
            frente = nuevo;
        } else {
            fin.setNext(nuevo);
        }

        fin = nuevo;
        size++;
        notifyAll();
    }

    /**
     * Quita y devuelve el elemento que está al frente.
     *
     * @return el elemento frontal, o {@code null} si la cola está vacía
     */
    public synchronized T desencolar() {
        if (frente == null) {
            return null;
        }

        T valor = frente.getValor();
        frente = frente.getNext();
        size--;
        if (frente == null) {
            fin = null;
        }

        return valor;
    }

    /**
     * Consulta el elemento que está al frente sin quitarlo.
     *
     * @return el elemento frontal, o {@code null} si la cola está vacía
     */
    public synchronized T verFrente() {
        if (frente == null) {
            return null;
        }

        return frente.getValor();
    }

    /**
     * Espera hasta que haya un elemento disponible y después lo devuelve.
     *
     * @throws InterruptedException si el hilo actual es interrumpido mientras espera
     */
    public synchronized T esperar() throws InterruptedException {
        while (frente == null) {
            wait();
        }

        return desencolar();
    }

    /** Comprueba si la cola no contiene elementos. */
    public synchronized boolean estaVacia() {
        return frente == null;
    }

    /** Devuelve la cantidad actual de elementos almacenados. */
    public synchronized int measure() {
        return size;
    }
}
