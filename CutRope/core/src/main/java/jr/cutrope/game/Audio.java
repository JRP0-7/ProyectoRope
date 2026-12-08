package jr.cutrope.game;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.audio.Sound;
import jr.cutrope.core.Acciones;
import jr.cutrope.core.Cola;

import java.util.EnumMap;

public class Audio {
    // Cola: cola de efectos de sonido, se reproducen en orden en el hilo-audio sin bloquear el juego.
    private final Cola<Efectos> sonidos = new Cola<>();
    private final EnumMap<Efectos, Sound> bancos = new EnumMap<>(Efectos.class);
    private final Acciones<Efectos> hilo;
    private float volumen = 0.5f;
    private boolean activo = true;

    public Audio() {
        for (Efectos efect : Efectos.values()) {
            bancos.put(efect, Gdx.audio.newSound(Gdx.files.internal(efect.getPath())));
        }
        hilo = new Acciones<>(sonidos, this::sonar);
        hilo.setName("hilo-audio");
        hilo.start();
    }

    public void reproducir(Efectos efecto) {
        sonidos.encolar(efecto);
    }

    private void sonar(Efectos efecto) {
        if (!activo) {
            return;
        }
        bancos.get(efecto).play(volumen);
    }

    public void liberar() {
        hilo.interrupt();
        for (Sound sonido : bancos.values()) {
            sonido.dispose();
        }
    }

    public void setVolumen(float volumen) {
        this.volumen = volumen;
    }

    public void setActivo(boolean activo) {
        this.activo = activo;
    }
}
