package jr.cutrope.game;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.audio.Music;
import jr.cutrope.io.Musicas;

// Audio (musica): musica con cambio suave (fade) entre pistas; respeta volumen y silencio de las preferencias.
public class Musica {
    private static final float FUNDIDO = 1.5f;
    private static final float VOLUMEN_LOGIN = 0.15f;
    private Music actual;
    private Music saliente;
    private Musicas pista;
    private float avance = 1f;
    private float volumen = 0.5f;
    private float multiplicadorSaliente = 1f;
    private boolean silencio;

    public void cambiar(Musicas nueva) {
        if (nueva == pista) {
            return;
        }
        if (saliente != null) {
            saliente.dispose();
        }
        saliente = actual;
        multiplicadorSaliente = multiplicadorVolumen(pista);
        pista = nueva;
        actual = Gdx.audio.newMusic(Gdx.files.internal(nueva.getPath()));
        actual.setLooping(true);
        actual.setVolume(0f);
        actual.play();
        avance = 0f;
    }

    public void actualizar(float delta) {
        if(avance<1){
            avance += delta / FUNDIDO;
            if(avance >= 1){
                avance = 1;
            }
            aplicarVolumen();
            if (saliente != null) {
                if (avance >= 1) {
                    saliente.stop();
                    saliente.dispose();
                    saliente = null;
                }
            }
        }
    }

    private void aplicarVolumen(){
        float base = silencio ? 0f : volumen;
        if(actual!=null){
            actual.setVolume(base * multiplicadorVolumen(pista) * avance);
        }
        if(saliente!=null){
            saliente.setVolume(base * multiplicadorSaliente * (1 - avance));
        }
    }

    private float multiplicadorVolumen(Musicas musica) {
        return musica == Musicas.LOGIN ? VOLUMEN_LOGIN : 1f;
    }

    public void setVolumen(float volumen) {
        this.volumen = volumen;
        aplicarVolumen();
    }

    public void setSilencio(boolean silencio) {
        this.silencio = silencio;
        aplicarVolumen();
    }

    public void liberar() {
        if (actual != null) {
            actual.dispose();
        }
        if (saliente != null) {
            saliente.dispose();
        }
    }
}
