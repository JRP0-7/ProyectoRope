package jr.cutrope.core;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;

// Pila: pila propia con nodos enlazados, serializacion en archivo binario. writeObject/readObject iterativos para guardarla en binario sin StackOverflow.
public class Pila<T> implements Serializable{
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

    public void push(T valor) {
        Nodo<T> nuevo = new Nodo<>(valor);
        nuevo.setNext(actual);
        actual = nuevo;
        size++;
    }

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

    public T peek() {
        if (actual == null) {
            return null;
        } else {
            return actual.getValor();
        }
    }

    public boolean estaVacia() {
        if (actual == null) {
            return true;
        }
        return false;
    }

    public int measure() {
        return size;
    }
}
