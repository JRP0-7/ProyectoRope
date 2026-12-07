package jr.cutrope.data;

import java.io.Serializable;
import java.util.Date;

public class Jugada implements Serializable {
    private static final long serialVersionUID = 1L;
    private final Date fecha;
    private final int nivel;
    private final boolean gano;
    private final int puntaje;
    private final int estrellas;
    private final int segundos;

    public Jugada(int nivel, boolean gano, int puntaje, int estrellas, int segundos) {
        this.fecha = new Date();
        this.nivel = nivel;
        this.gano = gano;
        this.puntaje = puntaje;
        this.estrellas = estrellas;
        this.segundos = segundos;
    }

    public Date getFecha() {
        return fecha;
    }

    public int getNivel() {
        return nivel;
    }

    public boolean isGano() {
        return gano;
    }

    public int getPuntaje() {
        return puntaje;
    }

    public int getEstrellas() {
        return estrellas;
    }

    public int getSegundos() {
        return segundos;
    }
}
