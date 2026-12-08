package jr.cutrope.core;

// Hilo (thread) y sincronizacion: hilo del temporizador del nivel. pausar/reanudar con wait/notifyAll; metodos synchronized protegen el tiempo.
public class Cronometro extends Thread {
    private long tiempo;
    private boolean corriendo;

    public Cronometro(){
        setDaemon(true);
        setName("TimerThread");
    }

    @Override
    public void run() {
        try {
            while (!isInterrupted()) {
                synchronized (this) {
                    while (!corriendo) {
                        wait();
                    }
                }
                Thread.sleep(100);
                synchronized (this) {
                    if (corriendo) {
                        tiempo += 100;
                    }
                }
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    public synchronized void reanudar() {
        corriendo = true;
        notifyAll();
    }

    public synchronized void pausar() {
        corriendo = false;
    }

    public synchronized void reiniciar() {
        tiempo = 0;
    }

    public synchronized int getSegundos() {
        return (int) (tiempo / 1000);
    }
}
