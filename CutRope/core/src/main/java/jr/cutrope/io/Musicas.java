package jr.cutrope.io;

public enum Musicas {
    MENU1("principal", "The Gold Coin Path"), MENU2("menu2"), MENU3("menu3"), MENU4("menu4"),
    GAME1("mapa", "Paperweight Logic"), GAME2("juego2"), GAME3("juego3"), GAME4("juego4"),
    NIVEL1("nivel1"), NIVEL2("nivel2"), NIVEL3("nivel3"), NIVEL4("nivel4"), NIVEL5("nivel5"),
    LOGIN("login", "The Winding Key"), CONFIG("configuracion", "Toques de Madera y Días Soleados"),
    RANKING("ranking", "High Score Waltz"), PARTIDAS("partidas", "The Velvet Workshop");
    
    private final String archivo;
    private final String titulo;

    Musicas(String archivo) {
        this(archivo, archivo);
    }

    Musicas(String archivo, String titulo) {
        this.archivo = archivo;
        this.titulo = titulo;
    }

    public static Musicas[] elegibles() {
        return new Musicas[]{MENU1, LOGIN, GAME1, CONFIG, RANKING, PARTIDAS};
    }

    public Musicas elegibleO(Musicas porDefecto) {
        for (Musicas pista : elegibles()) {
            if (pista == this) {
                return this;
            }
        }
        return porDefecto;
    }

    @Override
    public String toString() {
        return titulo;
    }

    public String getPath() {
        return "musica/" + archivo + ".wav";
    }

    // Audio por nivel: cada nivel tiene su propia pista (NIVEL1..NIVEL5), distinta de las del menu.
    public static Musicas delNivel(int numero) {
        return valueOf("NIVEL" + numero);
    }
}
