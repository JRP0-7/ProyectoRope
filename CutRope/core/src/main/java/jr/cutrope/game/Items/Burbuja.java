package jr.cutrope.game.Items;

import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.math.Vector2;
import jr.cutrope.game.Niveles.Nivel;

public class Burbuja extends GameItems{
    private boolean atrapado;
    private boolean exploto;

    public Burbuja(Vector2 posicion) {
        super(posicion, 0.3f);
    }

    @Override
    public void observar(Vector2 caramelo) {
        if(atrapado){
            posicion.set(caramelo);
        }
    }

    @Override
    public void alTocar(Nivel nivel) {
        if(!atrapado){
            atrapar();
            nivel.flotar();
        }
    }

    @Override
    public void darClick(Vector2 punto, Nivel nivel) {
        if(atrapado && !exploto && posicion.dst(punto) < 0.5f){
            exploto = true;
            nivel.reventar();
        }
    }

    @Override
    public boolean tocar(Vector2 punto) {
        return !exploto && super.tocar(punto);
    }

    private void atrapar(){
        this.atrapado = true;
    }

    @Override
    public void dibujar(ShapeRenderer pincel) {
        if(exploto){
            return;
        }
        float x = posicion.x * PPM;
        float y = posicion.y * PPM;
        pincel.setColor(0.08f, 0.05f, 0.08f, 1f);
        pincel.circle(x, y, 34f);
        pincel.setColor(1f, 1f, 1f, 1f);
        pincel.circle(x, y, 31f);
        pincel.setColor(0.55f, 0.8f, 1f, 1f);
        pincel.circle(x, y, 27f);
        pincel.setColor(0.85f, 0.95f, 1f, 1f);
        pincel.circle(x - 9f, y + 10f, 7f);
    }
}
