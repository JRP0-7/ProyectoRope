package jr.cutrope.game;

import com.badlogic.gdx.graphics.glutils.ShapeRenderer;

// Abstracto/abstracta (abstraccion): clase base abstracta de juego: iniciar, actualizar, dibujar, verificarVictoria. GameZone hereda de ella.
public abstract class GameBase {
    public abstract void iniciar();

    public abstract void actualizar(float delta);

    public abstract void dibujar(ShapeRenderer pincel);

    public abstract boolean verificarVictoria();
}
