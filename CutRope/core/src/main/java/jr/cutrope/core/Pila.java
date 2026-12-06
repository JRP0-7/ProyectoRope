package jr.cutrope.core;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;

/**
 * Pila genérica implementada con nodos enlazados.
 * Los elementos se extraen en orden LIFO (el último en entrar es el primero en salir).
 *
 * @param <T> tipo de elementos almacenados
 */
public class Pila<T> implements Serializable{
    // Nodo que está en la cima de la pila y cantidad de elementos almacenados.
    private transient Nodo<T> actual;
    private transient int size;

    private void writeObject(ObjectOutputStream out) throws IOException {
        out.defaultWriteObject();
        out.writeInt(size);
        for (Nodo<T> n = actual; n != null; n = n.getNext()) {
            out.writeObject(n.getValor());
        }
    }

    @SuppressWarnings("unchecked")
    private void readObject(ObjectInputStream in) throws IOException, ClassNotFoundException {
        in.defaultReadObject();
        int cantidad = in.readInt();
        Object[] valores = new Object[cantidad];
        for (int i = 0; i < cantidad; i++) {
            valores[i] = in.readObject();
        }
        actual = null;
        size = 0;
        for (int i = cantidad - 1; i >= 0; i--) {
            push((T) valores[i]);
        }
    }

    /**
     * APILA: añade un elemento en la cima de la pila.
     * El elemento que estaba arriba pasa a quedar debajo del nuevo.
     */
    public void push(T valor) {
        Nodo<T> nuevo = new Nodo<>(valor);
        nuevo.setNext(actual);
        actual = nuevo;
        size++;
    }

    /**
     * DESAPILA: quita de la pila y devuelve el elemento de la cima.
     * Al actualizar la cima, el nodo extraído deja de formar parte de la pila;
     * Java libera su memoria automáticamente cuando ya no hay referencias a él.
     *
     * @return el elemento superior, o {@code null} si la pila está vacía
     */
    public T pop() {
        Nodo<T> aux = actual;
        if (actual == null) {
            return null;
        } else {
            actual = actual.getNext();
            size--;
            return aux.getValor();
        }
    }

    /**
     * CONSULTA: devuelve el elemento de la cima sin quitarlo ni modificar la pila.
     *
     * @return el elemento superior, o {@code null} si la pila está vacía
     */
    public T peek() {
        if (actual == null) {
            return null;
        } else {
            return actual.getValor();
        }
    }

    /** COMPRUEBA si la pila está vacía. */
    public boolean estaVacia() {
        if (actual == null) {
            return true;
        }
        return false;
    }

    /** MIDE: devuelve la cantidad actual de elementos, sin modificar la pila. */
    public int measure() {
        return size;
    }
}
