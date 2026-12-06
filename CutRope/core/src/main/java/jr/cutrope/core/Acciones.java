package jr.cutrope.core;

import java.util.function.Consumer;

public class Acciones<T> extends Thread {
    private final Cola<T> eventos;
    private final Consumer<T> accion;

    public Acciones(Cola<T> eventos, Consumer<T> accion) {
        this.eventos = eventos;
        this.accion = accion;
        setDaemon(true);
        setName("hilo-eventos");
    }

    @Override
    public void run() {
        try {
            while (!isInterrupted()) {
                accion.accept(eventos.esperar());
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
