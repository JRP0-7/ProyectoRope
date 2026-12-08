package jr.cutrope.data;

import java.io.Serializable;

import jr.cutrope.io.Idiomas;
import jr.cutrope.io.Musicas;

public class Preferencias implements Serializable {
    private static final long serialVersionUID = 1L;
    
    private int volMusica;
    private int volEfectos;
    private Musicas musicMenu;
    private Musicas musicGame;
    private boolean musica;
    private boolean efectos;
    private boolean mute;
    private Idiomas idioma;

    public Preferencias() {
        this.volMusica = 50;
        this.volEfectos = 50;
        this.musica = true;
        this.musicMenu = Musicas.MENU1;
        this.musicGame = Musicas.GAME1;
        this.mute = false;
        this.efectos = true;
        this.idioma = Idiomas.ES;
    }

    public int getVolMusica() {
        return volMusica;
    }

    public int getVolEfectos() {
        return volEfectos;
    }

    public Musicas getMusicMenu() {
        return musicMenu.elegibleO(Musicas.MENU1);
    }

    public Musicas getMusicGame() {
        return musicGame.elegibleO(Musicas.GAME1);
    }

    public boolean isMusica() {
        return musica;
    }

    public boolean isEfectos() {
        return efectos;
    }

    public boolean isMute() {
        return mute;
    }

    public Idiomas getIdioma() {
        return idioma;
    }

    public void setVolMusica(int nVolumen) {
        this.volMusica = nVolumen;
    }

    public void setVolEfectos(int nEfectos) {
        this.volEfectos = nEfectos;
    }

    public void setMusicMenu(Musicas musicMenu) {
        this.musicMenu = musicMenu;
    }

    public void setMusicGame(Musicas musicGame) {
        this.musicGame = musicGame;
    }

    public void setMusica(boolean musica) {
        this.musica = musica;
    }

    public void setEfectos(boolean efectos) {
        this.efectos = efectos;
    }

    public void setMute(boolean mute) {
        this.mute = mute;
    }

    public void setIdioma(Idiomas idioma) {
        this.idioma = idioma;
    }

    
    
}
