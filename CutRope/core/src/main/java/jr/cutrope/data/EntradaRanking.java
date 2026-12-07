package jr.cutrope.data;

public class EntradaRanking {
    private final String usuario;
    private final int puntaje;

    public EntradaRanking(String usuario, int puntaje) {
        this.usuario = usuario;
        this.puntaje = puntaje;
    }

    public String getUsuario() {
        return usuario;
    }

    public int getPuntaje() {
        return puntaje;
    }
}
