package jr.cutrope.game.Items;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.math.Vector2;
import jr.cutrope.game.Niveles.Nivel;

// Herencia (jerarquia): elementos del juego, clase abstracta: Estrella, Burbuja, Caramelo, Bicho, Resortera y Pinchos (PinchoMovil hereda de Pinchos).
public abstract class GameItems {
    public static final float PPM = 100f;

    protected final Vector2 posicion;
    private final float radio;

    public GameItems(Vector2 posicion, float radio) {
        this.posicion = new Vector2(posicion);
        this.radio = radio;
    }

    public Vector2 getPosicion(){
        return posicion;
    }

    public boolean tocar(Vector2 punto){
        return getPosicion().dst(punto) <= radio;
    }

    public abstract void alTocar(Nivel nivel);
    public void observar(Vector2 caramelo){
    }

    public void actualizar(float delta){
    }

    public void darClick(Vector2 punto, Nivel nivel){
    }

    public boolean esMeta() {
        return false;
    }

    public abstract void dibujar(ShapeRenderer pincel);

    public void dibujarImagen(SpriteBatch lote) {
    }
}
