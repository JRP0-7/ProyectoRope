package jr.cutrope.game;

public enum Evento {
    ESTRELLA(Efectos.ESTRELLA), VICTORIA(Efectos.VICTORIA), FALLO(Efectos.FALLO), BURBUJA_ATRAPA(Efectos.BURBUJA), BURBUJA_REVENTADA(Efectos.REVENTAR), CORTAR(Efectos.CORTE);

    private final Efectos efecto;

    Evento(Efectos efecto) {
        this.efecto = efecto;
    }

    public Efectos getEfecto() {
        return efecto;
    }
}
