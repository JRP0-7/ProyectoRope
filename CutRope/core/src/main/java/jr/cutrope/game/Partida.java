package jr.cutrope.game;

import jr.cutrope.io.Texto;
import jr.cutrope.error.NivelInexistenteException;

import java.io.Serializable;
import java.util.Date;

public class Partida implements Serializable {
    private static final long serialVersionUID = 1L;
    private int espacio;
    private Date fecha;
    private int nivelAlcanzado, vidas;
    private long tiempoJugado;
    private EstadoLevel[] estado = new EstadoLevel[5];
    private int[] estrellas = new int[5],  puntaje =  new int[5];

    public Partida(int espacio){
        this.espacio = espacio;
        fecha = new Date();

        for (int i = 0; i < estado.length; i++) {
            estado[i] = EstadoLevel.BLOQUEADO;
        }
        vidas=3;
        estado[0] = EstadoLevel.DISPONIBLE;
        nivelAlcanzado = 1;
    }

    public int getEspacio() {
        return espacio;
    }

    public Date getFecha() {
        return fecha;
    }

    public int getNivelAlcanzado() {
        return nivelAlcanzado;
    }

    public EstadoLevel[] getEstado() {
        return estado;
    }

    public int[] getEstrellas() {
        return estrellas;
    }

    public int getVidas() {
        return vidas;
    }

    public int[] getPuntaje() {
        return puntaje;
    }

    public long getTiempoJugado() {
        return tiempoJugado;
    }

    public int getTotalPoints(){
        int puntos=0;
        for(int i = 0; i < puntaje.length; i++){
            puntos+=puntaje[i];
        }
        return puntos;
    }

    public void beatLevel(int nivel, int puntaje, int estrellas){
        if(nivel>5 || nivel <1){
            throw new NivelInexistenteException(Texto.NIVEL_NO_EXISTE.get());
        }

        this.nivelAlcanzado = Math.max(this.nivelAlcanzado, nivel<5 ? nivel+1: nivel);
        this.estado[nivel-1] = EstadoLevel.COMPLETADO;
        if(nivel < 5 && estado[nivel]==EstadoLevel.BLOQUEADO){
            estado[nivel]=EstadoLevel.DISPONIBLE;
        }
        this.estrellas[nivel - 1] = Math.max(this.estrellas[nivel - 1], estrellas);
        this.puntaje[nivel-1] = Math.max(this.puntaje[nivel-1], puntaje);
    }

    public void sumarTiempoJuego(long tiempo){
        this.tiempoJugado += tiempo;
    }

    public void actualizarDate(){
        this.fecha = new Date();
    }
}
