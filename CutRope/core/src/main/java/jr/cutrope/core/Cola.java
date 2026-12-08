package jr.cutrope.core;

// Cola: cola propia con nodos enlazados, sincronizada (synchronized + wait/notifyAll) para usarla entre hilos.
public class Cola<T> {
    private Nodo<T> frente;
    private Nodo<T> fin;
    private int size;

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

    public synchronized T verFrente() {
        if (frente == null) {
            return null;
        }

        return frente.getValor();
    }

    // Sincronizacion (hilos): el hilo consumidor duerme con wait() hasta que encolar() hace notifyAll().
    public synchronized T esperar() throws InterruptedException {
        while (frente == null) {
            wait();
        }

        return desencolar();
    }

    public synchronized boolean estaVacia() {
        return frente == null;
    }

    public synchronized int measure() {
        return size;
    }
}
