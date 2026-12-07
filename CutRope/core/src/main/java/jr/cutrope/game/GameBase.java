package jr.cutrope.game;

import com.badlogic.gdx.graphics.glutils.ShapeRenderer;

public abstract class GameBase {
    public abstract void iniciar();

    public abstract void actualizar(float delta);

    public abstract void dibujar(ShapeRenderer pincel);

    public abstract boolean verificarVictoria();
}
