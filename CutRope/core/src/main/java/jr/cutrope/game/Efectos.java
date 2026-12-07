package jr.cutrope.game;

public enum Efectos {
    CORTE("corte"), ESTRELLA("estrella"), BURBUJA("burbuja"),
    REVENTAR("reventar"), FALLO("fallo"), VICTORIA("victoria"), CLIC("clic");

    private final String archivo;

    Efectos(String archivo) {
        this.archivo = archivo;
    }

    public String getPath() {
        return "sonidos/" + archivo + ".wav";
    }
}
