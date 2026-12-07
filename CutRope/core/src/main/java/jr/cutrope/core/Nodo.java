package jr.cutrope.core;

public class Nodo<T> implements java.io.Serializable {
    private static final long serialVersionUID = 1L;

    private T valor;
    private Nodo<T> next;

    public Nodo(T valor) {
        this.valor = valor;
        this.next = null;
    }

    public T getValor(){
        return valor;
    }

    public Nodo<T> getNext(){
        return next;
    }

    public void setNext(Nodo<T> next){
        this.next=next;
    }
}
