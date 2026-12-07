package jr.cutrope.game;

import com.badlogic.gdx.InputAdapter;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.utils.viewport.Viewport;
import jr.cutrope.game.Items.GameItems;
import jr.cutrope.game.Niveles.Nivel;


public class Corte extends InputAdapter {
    private final Viewport vista;
    private final GameZone zona;
    private Vector2 toqueAnterior;
    private boolean activa;
    private final Nivel nivel;

    public Corte(Viewport vista, GameZone zona, Nivel nivel) {
        this.vista = vista;
        this.zona = zona;
        this.nivel=nivel;
    }

    public void setActiva(boolean activa) {
        this.activa = activa;
    }

    public void soltar() {
        toqueAnterior = null;
    }

    @Override
    public boolean touchDown(int x, int y, int pointer, int button) {
        toqueAnterior = aMundo(x, y);
        if(activa){
            zona.pulsar(toqueAnterior, nivel);
        }
        return true;
    }

    @Override
    public boolean touchDragged(int x, int y, int pointer) {
        if (activa && toqueAnterior != null) {
            Vector2 actual = aMundo(x, y);
            if(zona.cortar(toqueAnterior, actual)){
                nivel.cortarCuerda();
            }
            toqueAnterior = actual;
        }
        return true;
    }

    @Override
    public boolean touchUp(int x, int y, int pointer, int button) {toqueAnterior = null;
        return true;
    }

    private Vector2 aMundo(int x, int y) {
        return vista.unproject(new Vector2(x, y)).scl(1 / GameItems.PPM);
    }
}
