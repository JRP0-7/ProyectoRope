package jr.cutrope.game.Items;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.Body;
import jr.cutrope.game.Niveles.Nivel;
import jr.cutrope.io.Imagenes;

public class Caramelo extends GameItems{
    private static final String RUTA = "imagenes/caramelo.png";
    private static final float LADO_IMAGEN = 44f;
    private final Body cuerpo;

    public Caramelo(Body cuerpo) {
        super(cuerpo.getPosition(), 0.15f);
        this.cuerpo = cuerpo;
    }

    public Vector2 getPosicion() {
        return cuerpo.getPosition();
    }

    @Override
    public void alTocar(Nivel nivel) {
    }

    @Override
    public void dibujarImagen(SpriteBatch lote) {
        Texture textura = Imagenes.obtener(RUTA);
        if (textura == null) {
            return;
        }
        Vector2 p = getPosicion();
        float x = p.x * PPM;
        float y = p.y * PPM;
        float lado = LADO_IMAGEN;
        lote.draw(textura, x - lado / 2, y - lado / 2, lado / 2, lado / 2, lado, lado, 1f, 1f,
            cuerpo.getAngle() * MathUtils.radiansToDegrees, 0, 0, textura.getWidth(), textura.getHeight(), false, false);
    }

    @Override
    public void dibujar(ShapeRenderer pincel) {
        if (Imagenes.obtener(RUTA) != null) {
            return;
        }
        Vector2 p = getPosicion();
        float x = p.x * PPM;
        float y = p.y * PPM;
        pincel.setColor(0.91f, 0.27f, 0.23f, 1f);
        pincel.triangle(x - 28, y + 11, x - 12, y, x - 28, y - 11);
        pincel.triangle(x + 28, y + 11, x + 12, y, x + 28, y - 11);
        pincel.setColor(1f, 0.42f, 0.37f, 1f);
        pincel.circle(x, y, 15f);
        pincel.setColor(1f, 1f, 1f, 1f);
        pincel.rectLine(x - 7, y + 8, x + 3, y, 2f);
        pincel.rectLine(x + 3, y, x - 7, y - 8, 2f);
    }
}
