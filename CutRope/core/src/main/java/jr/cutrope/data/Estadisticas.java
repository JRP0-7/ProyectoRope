package jr.cutrope.data;

import jr.cutrope.core.Pila;

import java.io.Serializable;
import java.util.ArrayList;

public class Estadisticas implements Serializable {
    private static final long serialVersionUID = 1L;
    public static final int NIVELES = 5;

    private int partidasJugadas;
    private int nivelesCompletados;
    private long tiempoTotal;
    private final int[] mejorPuntaje = new int[NIVELES];
    private final long[] tiempoGanado = new long[NIVELES];
    private final int[] vecesGanado = new int[NIVELES];
    // Pila: historial de partidas del jugador (la mas reciente arriba).
    private final Pila<Jugada> historial = new Pila<>();

    public void nuevaPartida() {
        partidasJugadas++;
    }

    public void sumarTiempo(int segundos) {
        tiempoTotal += segundos;
    }

    public void registrar(Jugada jugada) {
        historial.push(jugada);
        tiempoTotal += jugada.getSegundos();
        if (jugada.isGano()) {
            int i = jugada.getNivel() - 1;
            nivelesCompletados++;
            vecesGanado[i]++;
            tiempoGanado[i] += jugada.getSegundos();
            mejorPuntaje[i] = Math.max(mejorPuntaje[i], jugada.getPuntaje());
        }
    }

    public int getPartidasJugadas() {
        return partidasJugadas;
    }

    public int getNivelesCompletados() {
        return nivelesCompletados;
    }

    public long getTiempoTotal() {
        return tiempoTotal;
    }

    public int getMejorPuntaje(int nivel) {
        return mejorPuntaje[nivel - 1];
    }

    public int getPuntajeGeneral() {
        int suma = 0;
        for (int p : mejorPuntaje) {
            suma += p;
        }
        return suma;
    }

    public long getPromedio(int nivel) {
        int i = nivel - 1;
        return vecesGanado[i] == 0 ? 0 : tiempoGanado[i] / vecesGanado[i];
    }

    public ArrayList<Jugada> getHistorial() {
        ArrayList<Jugada> lista = new ArrayList<>();
        Pila<Jugada> aux = new Pila<>();
        while (!historial.estaVacia()) {
            Jugada j = historial.pop();
            lista.add(j);
            aux.push(j);
        }
        while (!aux.estaVacia()) {
            historial.push(aux.pop());
        }
        return lista;
    }
}
