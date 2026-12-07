package jr.cutrope.game.Items;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.math.Vector2;
import jr.cutrope.game.Niveles.Nivel;
import jr.cutrope.io.Imagenes;

public class Bicho extends GameItems{
    private static final String RUTA = "imagenes/personaje.png";
    private static final String RUTA_COME = "imagenes/personaje_come.png";
    private static final float ALTO_IMAGEN = 140f;
    private boolean listoComer;
    public Bicho(Vector2 posicion) {
        super(posicion, 0.7f);
    }

    public boolean isListoComer() {
        return listoComer;
    }

    public void setListoComer(boolean listoComer) {
        this.listoComer = listoComer;
    }

    @Override
    public void alTocar(Nivel nivel) {
    }

    @Override
    public boolean esMeta() {
        return true;
    }

    @Override
    public void observar(Vector2 caramelo) {
        listoComer = posicion.dst(caramelo) < 1.6f;
    }

    @Override
    public void dibujarImagen(SpriteBatch lote) {
        Texture textura = listoComer ? Imagenes.obtener(RUTA_COME) : null;
        if (textura == null) {
            textura = Imagenes.obtener(RUTA);
        }
        if (textura == null) {
            return;
        }
        float ancho = ALTO_IMAGEN * textura.getWidth() / textura.getHeight();
        lote.draw(textura, posicion.x * PPM - ancho / 2, posicion.y * PPM - ALTO_IMAGEN / 2, ancho, ALTO_IMAGEN);
    }

    @Override
    public void dibujar(ShapeRenderer pincel) {
        if (Imagenes.obtener(RUTA) != null) {
            return;
        }
        float x = posicion.x * PPM;
        float y = posicion.y * PPM;
        pincel.setColor(0.48f, 0.79f, 0.26f, 1f);
        pincel.circle(x, y, 45f);
        pincel.setColor(1f, 1f, 1f, 1f);
        pincel.circle(x - 15, y + 14, 12f);
        pincel.circle(x + 15, y + 14, 12f);
        pincel.setColor(0.1f, 0.1f, 0.1f, 1f);
        pincel.circle(x - 13, y + 15, 5f);
        pincel.circle(x + 17, y + 15, 5f);
        pincel.setColor(0.48f, 0.16f, 0.16f, 1f);
        pincel.ellipse(x - 16, y - 24, 32f, listoComer ? 22f : 10f);
    }

}
