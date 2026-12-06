package jr.cutrope.core;

/**
 * Nodo de una estructura enlazada que almacena un valor y referencia al siguiente nodo.
 *
 * @param <T> tipo del valor almacenado
 */
public class Nodo<T> implements java.io.Serializable {
    private static final long serialVersionUID = 1L;

    private T valor;
    private Nodo<T> next;

    /** Crea un nodo con el valor indicado y sin sucesor. */
    public Nodo(T valor) {
        this.valor = valor;
        this.next = null;
    }

    /** Devuelve el valor almacenado en el nodo. */
    public T getValor(){
        return valor;
    }

    /** Devuelve el nodo sucesor, o {@code null} si no hay ninguno. */
    public Nodo<T> getNext(){
        return next;
    }

    /** Establece el nodo sucesor. */
    public void setNext(Nodo<T> next){
        this.next=next;
    }
}
