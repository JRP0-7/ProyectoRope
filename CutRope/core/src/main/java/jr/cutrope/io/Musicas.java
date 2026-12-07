package jr.cutrope.io;

public enum Musicas {
    MENU1("menu1"), MENU2("menu2"), MENU3("menu3"), MENU4("menu4"),
    GAME1("juego1"), GAME2("juego2"), GAME3("juego3"), GAME4("juego4"),
    NIVEL1("nivel1"), NIVEL2("nivel2"), NIVEL3("nivel3"), NIVEL4("nivel4"), NIVEL5("nivel5");
    
    private final String archivo;

    Musicas(String archivo) {
        this.archivo = archivo;
    }

    public String getPath() {
        return "musica/" + archivo + ".wav";
    }

    public static Musicas delNivel(int numero) {
        return valueOf("NIVEL" + numero);
    }
}
